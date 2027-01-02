package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;

import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.UpdateLog;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * 18436: نقل وحدة UpdateParts كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر. UpdateParts في smali غلاف رفيع يرث
 * UpdatePartsSource وبيحتفظ بـINSTANCE وclinit بنفس التوقيع؛
 * PartPlan وUpdateLog باقيتين smali زي ما هما.
 */
public class UpdatePartsSource {
    private static final int ATTEMPTS = 3;
    public static final String TAG = "RiderUpdate";

    protected UpdatePartsSource() {
    }

    private File assemble(Context context, List parts, File dir,
            File finalFile, long totalSize, String finalSha,
            Function5 onProgress) throws Exception {
        File tmp = new File(dir, "update.apk.tmp");
        tmp.delete();
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        long written = 0L;
        try (FileOutputStream out = new FileOutputStream(tmp)) {
            int index = 0;
            for (Object item : parts) {
                index++;
                PartPlan.Part part = (PartPlan.Part) item;
                File partFile = partFile(dir, index);
                try (FileInputStream in = new FileInputStream(partFile)) {
                    byte[] buffer = new byte[0x10000];
                    int read;
                    while ((read = in.read(buffer)) > 0) {
                        out.write(buffer, 0, read);
                        digest.update(buffer, 0, read);
                        written += read;
                        if (written % 0x500000L < 0x10000L) {
                            onProgress.invoke(index, parts.size(),
                                (int) (100L * written
                                    / Math.max(1L, totalSize)),
                                written, totalSize);
                        }
                    }
                }
            }
        }
        byte[] digestBytes = digest.digest();
        Intrinsics.checkNotNullExpressionValue(digestBytes, "digest(...)");
        String sha = hex(digestBytes);
        if (written == totalSize
                && (finalSha.length() <= 0
                    || sha.equalsIgnoreCase(finalSha))) {
            finalFile.delete();
            if (!tmp.renameTo(finalFile)) {
                tmp.delete();
                return null;
            }
            String line = "update-assemble-ok bytes=" + written
                + " sha=" + sha
                + " path=" + finalFile.getAbsolutePath()
                + " exists=" + finalFile.isFile()
                + " length=" + finalFile.length();
            Log.i(TAG, line);
            UpdateLog.INSTANCE.write(context, line);
            int index = 0;
            for (Object item : parts) {
                index++;
                partFile(dir, index).delete();
            }
            return finalFile;
        }
        Log.i(TAG, "update-assemble-failed bytes=" + written
            + " expected=" + totalSize
            + " sha=" + sha
            + " expectedSha=" + finalSha);
        UpdateLog.INSTANCE.write(context,
            "update-assemble-failed bytes=" + written
                + " expected=" + totalSize
                + " sha=" + sha);
        tmp.delete();
        return null;
    }

    private long fetch(String url, File target) {
        try (Response response = new OkHttpClient.Builder().build()
                .newCall(new Request.Builder().url(url).build())
                .execute()) {
            if (!response.isSuccessful()) {
                Log.i(TAG, "update-part-http code=" + response.code()
                    + " url=" + url);
                return 0L;
            }
            ResponseBody body = response.body();
            InputStream in = body == null ? null : body.byteStream();
            if (in == null) return 0L;
            long total = 0L;
            try (InputStream input = in;
                    FileOutputStream out =
                        new FileOutputStream(target)) {
                byte[] buffer = new byte[0x10000];
                int read;
                while ((read = input.read(buffer)) > 0) {
                    out.write(buffer, 0, read);
                    total += read;
                }
            }
            return total;
        } catch (Exception e) {
            Log.i(TAG, "update-part-error "
                + e.getClass().getSimpleName() + ": " + e.getMessage());
            return 0L;
        }
    }

    public final File download(Context context, String base, List parts,
            long totalSize, String finalSha, File dir, File finalFile,
            Function5 onProgress, Function1 onPartFailed)
            throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(finalSha, "finalSha");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(finalFile, "finalFile");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onPartFailed, "onPartFailed");
        dir.mkdirs();
        Map done = new HashMap();
        int index = 0;
        for (Object item : parts) {
            index++;
            PartPlan.Part part = (PartPlan.Part) item;
            File partFile = partFile(dir, index);
            long existing = partFile.isFile() ? partFile.length() : -1L;
            if (PartPlan.INSTANCE.action(part, existing)
                    == PartPlan.Action.KEEP) {
                done.put(part.getName(), part.getSize());
                String line = logLine(index, "ok", part.getSize(), "kept");
                Log.i(TAG, line);
                UpdateLog.INSTANCE.write(context, line);
                onProgress.invoke(index, parts.size(),
                    index * 100 / parts.size(), sumValues(done), totalSize);
                continue;
            }
            boolean succeeded = false;
            int attempt = 0;
            while (attempt < ATTEMPTS && !succeeded) {
                attempt++;
                String fetchLine = logLine(index, "fetch", part.getSize(),
                    "attempt=" + attempt);
                Log.i(TAG, fetchLine);
                UpdateLog.INSTANCE.write(context, fetchLine);
                onProgress.invoke(index, parts.size(),
                    index * 100 / parts.size(), sumValues(done), totalSize);
                File temp = new File(dir,
                    PartPlan.INSTANCE.tempName(part));
                long fetched = fetch(base + "/" + part.getName(), temp);
                String sha = fetched > 0L ? sha256(temp) : "";
                if (fetched == part.getSize()
                        && sha.equalsIgnoreCase(part.getSha256())) {
                    if (temp.renameTo(partFile)) {
                        done.put(part.getName(), part.getSize());
                        String line = logLine(index, "ok", fetched, sha);
                        Log.i(TAG, line);
                        UpdateLog.INSTANCE.write(context, line);
                        succeeded = true;
                    } else {
                        temp.delete();
                        Log.i(TAG, logLine(index, "failed", fetched,
                            "rename"));
                    }
                } else {
                    temp.delete();
                    Log.i(TAG, logLine(index, "failed", fetched,
                        sha.length() == 0 ? "-" : "sha:" + sha));
                    UpdateLog.INSTANCE.write(context,
                        logLine(index, "failed", fetched, "sha"));
                }
            }
            if (!succeeded) {
                onPartFailed.invoke(index);
                return null;
            }
        }
        if (!PartPlan.INSTANCE.complete(parts, done)) return null;
        return assemble(context, parts, dir, finalFile, totalSize,
            finalSha, onProgress);
    }

    public final String logLine(int index, String state, long size,
            String sha) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sha, "sha");
        return "update-part index=" + index
            + " state=" + state
            + " size=" + size
            + " sha=" + sha;
    }

    public final File partFile(File dir, int index) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String name = String.format("part%02d.bin", index);
        Intrinsics.checkNotNullExpressionValue(name, "format(...)");
        return new File(dir, name);
    }

    public final String sha256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (FileInputStream in = new FileInputStream(file)) {
            byte[] buffer = new byte[0x10000];
            int read;
            while ((read = in.read(buffer)) > 0) {
                digest.update(buffer, 0, read);
            }
        }
        byte[] digestBytes = digest.digest();
        Intrinsics.checkNotNullExpressionValue(digestBytes, "digest(...)");
        return hex(digestBytes);
    }

    private static String hex(byte[] bytes) {
        StringBuilder out = new StringBuilder();
        for (byte b : bytes) {
            String piece = String.format("%02x", b);
            Intrinsics.checkNotNullExpressionValue(piece, "format(...)");
            out.append(piece);
        }
        return out.toString();
    }

    private static long sumValues(Map done) {
        long sum = 0L;
        for (Object value : done.values()) {
            sum += ((Long) value).longValue();
        }
        return sum;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.UpdateParts بنفس الترتيب
    public static dev.togo.rider.offlinemap.UpdateParts clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.UpdateParts();
    }
}
