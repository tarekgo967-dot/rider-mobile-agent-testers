package dev.togo.rider.offlinemap;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.UpdateJob;
import dev.togo.rider.offlinemap.UpdateLog;
import dev.togo.rider.offlinemap.UpdateRelease;
import dev.togo.rider.source18419.*;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class UpdatePatch {

    private static final String MAGIC = "TGP1";
    private static final int MAX_ENTRIES = 200000;
    private static final long MAX_PATCH_BYTES = 67108864L;
    private static final String TAG = "RiderUpdate";

    public UpdatePatch() {
    }

    public final String attempt(Context context, UpdatePatch.Plan plan,
            UpdateRelease target, File apk, File baseApk,
            OkHttpClient client, Function1 onStage) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(apk, "apk");
        Intrinsics.checkNotNullParameter(baseApk, "baseApk");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(onStage, "onStage");
        long started = System.currentTimeMillis();
        Log.i(TAG, "update-patch-start from=" + plan.getFrom()
            + " to=" + target.getVersionCode()
            + " size=" + plan.getSize()
            + " url=" + plan.getUrl()
            + " base=" + baseApk.getName()
            + " baseBytes=" + baseApk.length());
        UpdateLog.INSTANCE.write(context,
            "update-patch-start from=" + plan.getFrom()
                + " to=" + target.getVersionCode()
                + " size=" + plan.getSize());
        if (!baseApk.isFile() || baseApk.length() <= 0L) {
            return fail(context, "base-missing",
                "path=" + baseApk.getAbsolutePath());
        }
        if (plan.getSize() > MAX_PATCH_BYTES) {
            return fail(context, "patch-too-large",
                "size=" + plan.getSize());
        }
        File patchFile = UpdateJob.INSTANCE.updateFile("patch.bin");
        if (patchFile.isFile() && !patchFile.delete()) {
            return fail(context, "patch-file-locked",
                "bytes=" + patchFile.length());
        }
        String downloadError = "";
        for (int n = 1; n <= 3; n++) {
            downloadError = download(plan, patchFile, client);
            if (downloadError.length() == 0) break;
            Log.i(TAG, "update-patch-download-retry n=" + n
                + " reason=" + downloadError);
            if (n < 3) {
                try {
                    Thread.sleep(1500L * n);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
        if (downloadError.length() > 0) {
            return fail(context, "patch-download", downloadError);
        }
        if (plan.getSize() > 0L
                && patchFile.length() != plan.getSize()) {
            return fail(context, "patch-size",
                "have=" + patchFile.length()
                    + " want=" + plan.getSize());
        }
        if (plan.getSha256().length() > 0) {
            String actual = sha256(patchFile);
            if (!StringsKt.equals(actual, plan.getSha256(), true)) {
                return fail(context, "patch-sha",
                    "have=" + StringsKt.take(actual, 12)
                        + " want="
                        + StringsKt.take(plan.getSha256(), 12));
            }
            Log.i(TAG, "update-patch-verify ok sha="
                + StringsKt.take(actual, 12)
                + " bytes=" + patchFile.length());
        }
        onStage.invoke("بنراجع الملف…");
        byte[] patch;
        try {
            patch = FilesKt.readBytes(patchFile);
        } catch (Exception e) {
            return fail(context, "patch-read",
                e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        File patched = UpdateJob.INSTANCE
            .updateFile("update.apk.patched");
        if (patched.isFile() && !patched.delete()) {
            return fail(context, "partial-locked",
                "bytes=" + patched.length());
        }
        long rebuildStarted = System.currentTimeMillis();
        String rebuildError = rebuild(baseApk, patch,
            target.getSha256(), patched);
        if (rebuildError != null) {
            patched.delete();
            return fail(context,
                StringsKt.substringBefore$default(rebuildError, ':',
                    null, 2, null),
                StringsKt.substringAfter(rebuildError, ':', ""));
        }
        Log.i(TAG, "update-patch-rebuilt bytes=" + patched.length()
            + " ms=" + (System.currentTimeMillis() - rebuildStarted)
            + " totalMs="
            + (System.currentTimeMillis() - started));
        if (target.getSize() > 0L
                && patched.length() != target.getSize()) {
            patched.delete();
            return fail(context, "result-size",
                "have=" + patched.length()
                    + " want=" + target.getSize());
        }
        String resultSha = sha256(patched);
        if (!StringsKt.equals(resultSha, target.getSha256(), true)) {
            patched.delete();
            return fail(context, "result-sha",
                "have=" + StringsKt.take(resultSha, 12)
                    + " want="
                    + StringsKt.take(target.getSha256(), 12));
        }
        Log.i(TAG, "update-patch-verify-result ok sha="
            + StringsKt.take(resultSha, 12)
            + " bytes=" + patched.length()
            + " matched=true saved="
            + RangesKt.coerceAtLeast(
                target.getSize() - patchFile.length(), 0L));
        UpdateLog.INSTANCE.write(context,
            "update-patch-verify-result ok sha="
                + StringsKt.take(resultSha, 12)
                + " bytes=" + patched.length()
                + " saved="
                + RangesKt.coerceAtLeast(
                    target.getSize() - patchFile.length(), 0L));
        if (apk.isFile() && !apk.delete()) {
            return fail(context, "store-locked",
                "bytes=" + apk.length());
        }
        if (!patched.renameTo(apk)) {
            return fail(context, "store-rename",
                "path=" + patched.getAbsolutePath());
        }
        patchFile.delete();
        return null;
    }

    private String download(UpdatePatch.Plan plan, File patchFile,
            OkHttpClient client) {
        long started = System.currentTimeMillis();
        if (patchFile.isFile() && !patchFile.delete()) {
            return "file-locked:" + patchFile.length();
        }
        try {
            Request request = new Request.Builder()
                .url(plan.getUrl()).build();
            try (Response response = client.newCall(request)
                    .execute()) {
                if (!response.isSuccessful()) {
                    return "http:" + response.code();
                }
                ResponseBody body = response.body();
                if (body == null) return "empty:" + response.code();
                Log.i(TAG, "update-patch-response code="
                    + response.code()
                    + " contentLength=" + body.contentLength());
                long written = 0L;
                try (InputStream input = body.byteStream();
                        BufferedOutputStream output =
                            new BufferedOutputStream(
                                new FileOutputStream(patchFile),
                                65536)) {
                    byte[] buffer = new byte[65536];
                    int read = input.read(buffer);
                    while (read > 0) {
                        written += read;
                        if (written > MAX_PATCH_BYTES) {
                            return "too-large:" + written;
                        }
                        output.write(buffer, 0, read);
                        read = input.read(buffer);
                    }
                }
                Log.i(TAG, "update-patch-download bytes=" + written
                    + " ms="
                    + (System.currentTimeMillis() - started));
                if (plan.getSize() > 0L && written != plan.getSize()) {
                    return "short:" + written;
                }
                return "";
            }
        } catch (Exception e) {
            return e.getClass().getSimpleName() + ": "
                + e.getMessage();
        }
    }

    private String fail(Context context, String reason,
            String detail) {
        Log.i(TAG, "update-patch-fallback reason=" + reason
            + " " + detail);
        UpdateLog.INSTANCE.write(context,
            "update-patch-fallback reason=" + reason + " " + detail);
        return detail.length() == 0 ? reason
            : reason + " " + detail;
    }

    private String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (FileInputStream input = new FileInputStream(file)) {
            byte[] buffer = new byte[65536];
            int read = input.read(buffer);
            while (read > 0) {
                digest.update(buffer, 0, read);
                read = input.read(buffer);
            }
        }
        byte[] bytes = digest.digest();
        Intrinsics.checkNotNullExpressionValue(bytes, "digest(...)");
        return hex(bytes);
    }

    private static String hex(byte[] bytes) {
        StringBuilder out = new StringBuilder();
        for (byte value : bytes) {
            out.append(String.format("%02x",
                new Object[] { Byte.valueOf(value) }));
        }
        return out.toString();
    }

    public final String rebuild(File baseApk, byte[] patch,
            String expectedSha256, File out) throws Exception {
        Intrinsics.checkNotNullParameter(baseApk, "baseApk");
        Intrinsics.checkNotNullParameter(patch, "patch");
        Intrinsics.checkNotNullParameter(expectedSha256,
            "expectedSha256");
        Intrinsics.checkNotNullParameter(out, "out");
        if (patch.length < 84) return "patch-too-small";
        ByteBuffer buffer = ByteBuffer.wrap(patch)
            .order(ByteOrder.LITTLE_ENDIAN);
        byte[] magic = new byte[4];
        buffer.get(magic);
        if (!Intrinsics.areEqual(
                new String(magic, Charsets.US_ASCII), MAGIC)) {
            return "patch-magic";
        }
        long targetSize = buffer.getLong();
        byte[] baseSha = new byte[32];
        buffer.get(baseSha);
        byte[] targetSha = new byte[32];
        buffer.get(targetSha);
        int gapLength = buffer.getInt();
        if (gapLength < 0 || gapLength > buffer.remaining()) {
            return "patch-gap";
        }
        byte[] gap = new byte[gapLength];
        buffer.get(gap);
        int tailLength = buffer.getInt();
        if (tailLength < 0 || tailLength > buffer.remaining()) {
            return "patch-tail";
        }
        byte[] tail = new byte[tailLength];
        buffer.get(tail);
        int entries = buffer.getInt();
        if (entries <= 0 || entries > MAX_ENTRIES) {
            return "patch-entries";
        }
        Log.i(TAG, "update-patch-header entries=" + entries
            + " targetSize=" + targetSize
            + " base=" + StringsKt.take(hex(baseSha), 12)
            + " target=" + StringsKt.take(hex(targetSha), 12));
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] chunk = new byte[65536];
        long written = 0L;
        try (RandomAccessFile base =
                    new RandomAccessFile(baseApk, "r");
                BufferedOutputStream output =
                    new BufferedOutputStream(
                        new FileOutputStream(out), 65536)) {
            for (int i = 0; i < entries; i++) {
                if (buffer.remaining() < 3) {
                    return "patch-truncated:" + i;
                }
                byte kind = buffer.get();
                int headerLength = buffer.getShort() & 0xffff;
                if (headerLength > buffer.remaining()) {
                    return "patch-header:" + i;
                }
                byte[] header = new byte[headerLength];
                buffer.get(header);
                output.write(header);
                digest.update(header);
                written += headerLength;
                if (kind == 0) {
                    if (buffer.remaining() < 16) {
                        return "patch-truncated:" + i;
                    }
                    long offset = buffer.getLong();
                    long length = buffer.getLong();
                    if (offset < 0L || length < 0L
                            || offset + length > base.length()) {
                        return "patch-base-range:" + i;
                    }
                    base.seek(offset);
                    long remaining = length;
                    while (remaining > 0L) {
                        int count = (int) Math.min(remaining, 65536L);
                        int read = base.read(chunk, 0, count);
                        if (read <= 0) {
                            return "patch-base-short:" + i;
                        }
                        output.write(chunk, 0, read);
                        digest.update(chunk, 0, read);
                        written += read;
                        remaining -= read;
                    }
                } else if (kind == 1) {
                    if (buffer.remaining() < 8) {
                        return "patch-truncated:" + i;
                    }
                    long length = buffer.getLong();
                    if (length < 0L
                            || length > buffer.remaining()) {
                        return "patch-data:" + i;
                    }
                    long remaining = length;
                    while (remaining > 0L) {
                        int count = (int) Math.min(remaining, 65536L);
                        buffer.get(chunk, 0, count);
                        output.write(chunk, 0, count);
                        digest.update(chunk, 0, count);
                        written += count;
                        remaining -= count;
                    }
                } else {
                    return "patch-kind:" + i;
                }
            }
            output.write(gap);
            digest.update(gap);
            written += gapLength;
            output.write(tail);
            digest.update(tail);
            written += tailLength;
        } catch (Exception e) {
            return "patch-apply:" + e.getClass().getSimpleName();
        }
        byte[] digestBytes = digest.digest();
        Intrinsics.checkNotNullExpressionValue(digestBytes,
            "digest(...)");
        String actual = hex(digestBytes);
        if (targetSize > 0L && written != targetSize) {
            return "result-size:" + written;
        }
        if (!StringsKt.equals(actual, expectedSha256, true)) {
            return "result-sha:" + actual;
        }
        return null;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.UpdatePatch بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.UpdatePatch INSTANCE = new dev.togo.rider.offlinemap.UpdatePatch();
    public static final class Plan {

        protected final int from;
        protected final String url;
        protected final String sha256;
        protected final long size;

        public Plan(int from, String url, String sha256, long size) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.from = from;
            this.url = url;
            this.sha256 = sha256;
            this.size = size;
        }

        public final int getFrom() { return from; }
        public final int component1() { return from; }
        public final String getUrl() { return url; }
        public final String component2() { return url; }
        public final String getSha256() { return sha256; }
        public final String component3() { return sha256; }
        public final long getSize() { return size; }
        public final long component4() { return size; }
        public final UpdatePatch.Plan copy(int from, String url, String sha256, long size) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new UpdatePatch.Plan(from, url, sha256, size);
        }

        public static UpdatePatch.Plan copy$default(UpdatePatch.Plan self, int from, String url, String sha256, long size,
                int mask, Object marker) {
            if ((mask & 1) != 0) from = self.from;
            if ((mask & 2) != 0) url = self.url;
            if ((mask & 4) != 0) sha256 = self.sha256;
            if ((mask & 8) != 0) size = self.size;
            return self.copy(from, url, sha256, size);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof UpdatePatch.Plan)) return false;
            UpdatePatch.Plan o = (UpdatePatch.Plan) other;
            if (from != o.from) return false;
            if (!Intrinsics.areEqual(url, o.url)) return false;
            if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
            if (size != o.size) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = from;
            result = result * 31 + url.hashCode();
            result = result * 31 + sha256.hashCode();
            result = result * 31 + Long.hashCode(size);
            return result;
        }

        @Override public String toString() {
            return "Plan(from=" + from
                + ", url=" + url
                + ", sha256=" + sha256
                + ", size=" + size
                + ")";
        }
    }
}
