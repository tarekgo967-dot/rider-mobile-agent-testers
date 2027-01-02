package dev.togo.rider.source18419;

import android.util.Log;

import dev.togo.rider.offlinemap.MapDownload;
import dev.togo.rider.offlinemap.PartPlan;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * 18438: نقل وحدة MapDownload كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: download بقفل GATE وفحص already-on-disk و
 * manifest-incomplete، وdownloadOnce بجولتين وround2 بيرمي الأجزاء
 * اللي بصمتها غلط، وfetchAll بـKEEP و3 محاولات وtempName+attempt
 * وفحص الحجم والبصمة وstore، وfetch بـmap-part-http/map-part-error،
 * وstore بـrename ثم نسخ وtarget-locked/copy-failed، وassemble
 * بـmissing و.new وبصمة SHA-256 وتقدم كل 5MB وmismatch/ok/failed،
 * وpartFile وsha256 وshaOrEmpty. MapDownload في smali غلاف رفيع يرث
 * MapDownloadSource وبيحتفظ بـINSTANCE وclinit؛ Result وPartPlan
 * باقية smali زي ما هي.
 */
public class MapDownloadSource {
    private static final int ATTEMPTS = 3;
    private static final int CHUNK = 65536;
    protected static final ReentrantLock GATE = new ReentrantLock();
    private static final int ROUNDS = 2;
    public static final String TAG = "RiderMap";

    protected MapDownloadSource() {
    }

    public final MapDownload.Result download(String partsBase, List parts,
            long total, String finalSha, File partsDir, File target,
            OkHttpClient client, Function3 onProgress, Function1 onLog) {
        Intrinsics.checkNotNullParameter(partsBase, "partsBase");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(finalSha, "finalSha");
        Intrinsics.checkNotNullParameter(partsDir, "partsDir");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        if (parts.isEmpty() || total <= 0L || StringsKt.isBlank(finalSha)) {
            return new MapDownload.Result(false, 0L, "", 0, 0, 0,
                "manifest-incomplete");
        }
        GATE.lock();
        try {
            String existing = shaOrEmpty(target);
            if (existing.length() > 0
                    && StringsKt.equals(existing, finalSha, true)) {
                onLog.invoke("map-download-shared state=already-on-disk bytes="
                    + target.length() + " sha="
                    + StringsKt.take(existing, 12));
                onProgress.invoke(Integer.valueOf(parts.size()),
                    Integer.valueOf(parts.size()), Integer.valueOf(100));
                return new MapDownload.Result(true, target.length(),
                    existing, 0, 0, 0, "already");
            }
            return downloadOnce(partsBase, parts, total, finalSha, partsDir,
                target, client, onProgress, onLog);
        } finally {
            GATE.unlock();
        }
    }

    public static MapDownload.Result download$default(MapDownload self,
            String partsBase, List parts, long total, String finalSha,
            File partsDir, File target, OkHttpClient client,
            Function3 onProgress, Function1 onLog, int mask, Object marker) {
        if ((mask & 0x40) != 0) {
            client = new OkHttpClient();
        }
        if ((mask & 0x80) != 0) {
            onProgress = new Function3() {
                @Override public Object invoke(Object a, Object b, Object c) {
                    return Unit.INSTANCE;
                }
            };
        }
        if ((mask & 0x100) != 0) {
            onLog = new Function1() {
                @Override public Object invoke(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Unit.INSTANCE;
                }
            };
        }
        return self.download(partsBase, parts, total, finalSha, partsDir,
            target, client, onProgress, onLog);
    }

    protected final MapDownload.Result downloadOnce(String partsBase,
            List parts, long total, String finalSha, File partsDir,
            File target, OkHttpClient client, Function3 onProgress,
            Function1 onLog) {
        partsDir.mkdirs();
        int fetched = 0;
        int kept = 0;
        int round = 0;
        while (round < ROUNDS) {
            round++;
            if (round > 1) {
                int dropped = 0;
                int index = 0;
                for (Object item : parts) {
                    index++;
                    PartPlan.Part part = (PartPlan.Part) item;
                    File file = partFile(partsDir, index);
                    if (file.isFile() && !StringsKt.equals(
                            shaOrEmpty(file), part.getSha256(), true)) {
                        file.delete();
                        dropped++;
                    }
                }
                onLog.invoke("map-download-round2 "
                    + "reason=assemble-mismatch dropped=" + dropped);
            }
            Triple triple = fetchAll(partsBase, parts, partsDir, client,
                onProgress, onLog);
            fetched = ((Number) triple.getFirst()).intValue();
            kept = ((Number) triple.getSecond()).intValue();
            if (((Boolean) triple.getThird()).booleanValue()) {
                Pair pair = assemble(parts, partsDir, target, total,
                    finalSha, onProgress, onLog);
                if (pair != null) {
                    int index = 0;
                    for (Object item : parts) {
                        index++;
                        partFile(partsDir, index).delete();
                    }
                    return new MapDownload.Result(true,
                        ((Number) pair.getFirst()).longValue(),
                        (String) pair.getSecond(), fetched, kept, round, "");
                }
            }
        }
        return new MapDownload.Result(false, 0L, "", fetched, kept, round,
            "verify-failed");
    }

    protected final Triple fetchAll(String partsBase, List parts, File dir,
            OkHttpClient client, Function3 onProgress, Function1 onLog) {
        int fetched = 0;
        int kept = 0;
        boolean allOk = true;
        int index = 0;
        for (Object item : parts) {
            index++;
            PartPlan.Part part = (PartPlan.Part) item;
            File file = partFile(dir, index);
            long existing = file.isFile() ? file.length() : -1L;
            if (PartPlan.INSTANCE.action(part, existing)
                    == PartPlan.Action.KEEP) {
                kept++;
                onLog.invoke("map-part index=" + index
                    + " state=kept size=" + part.getSize());
                onProgress.invoke(Integer.valueOf(index),
                    Integer.valueOf(parts.size()),
                    Integer.valueOf(index * 100 / parts.size()));
                continue;
            }
            boolean done = false;
            int attempt = 0;
            while (attempt < ATTEMPTS && !done) {
                attempt++;
                File tmp = new File(dir,
                    PartPlan.INSTANCE.tempName(part) + attempt);
                long got = fetch(client, partsBase + part.getName(), tmp,
                    onLog);
                File present = (got > 0L && tmp.isFile()
                    && tmp.length() == got) ? tmp : null;
                if (got > 0L && present == null) {
                    onLog.invoke("map-part index=" + index
                        + " state=missing-file got=" + got
                        + " attempt=" + attempt);
                }
                String sha = present != null ? shaOrEmpty(present) : "";
                if (present != null && got == part.getSize()
                        && StringsKt.equals(sha, part.getSha256(), true)) {
                    if (store(present, file)) {
                        fetched++;
                        onLog.invoke("map-part index=" + index
                            + " state=ok size=" + got + " sha="
                            + StringsKt.take(sha, 12)
                            + " attempt=" + attempt);
                        done = true;
                    } else {
                        present.delete();
                        onLog.invoke("map-part index=" + index
                            + " state=failed reason=rename");
                    }
                } else {
                    if (present != null) {
                        present.delete();
                    }
                    onLog.invoke("map-part index=" + index
                        + " state=failed got=" + got + " expected="
                        + part.getSize() + " attempt=" + attempt);
                }
            }
            onProgress.invoke(Integer.valueOf(index),
                Integer.valueOf(parts.size()),
                Integer.valueOf(index * 100 / parts.size()));
            if (!done) {
                allOk = false;
            }
        }
        Map done = new LinkedHashMap();
        int i = 0;
        for (Object item : parts) {
            i++;
            PartPlan.Part part = (PartPlan.Part) item;
            File file = partFile(dir, i);
            long length = file.isFile() ? file.length() : -1L;
            done.put(part.getName(), Long.valueOf(length));
        }
        return new Triple(Integer.valueOf(fetched), Integer.valueOf(kept),
            Boolean.valueOf(allOk
                && PartPlan.INSTANCE.complete(parts, done)));
    }

    protected final long fetch(OkHttpClient client, String url, File file,
            Function1 onLog) {
        try {
            try (Response response = client.newCall(
                    new Request.Builder().url(url).build()).execute()) {
                if (!response.isSuccessful()) {
                    onLog.invoke("map-part-http code=" + response.code()
                        + " url=" + url);
                    return 0L;
                }
                ResponseBody body = response.body();
                if (body == null) {
                    return 0L;
                }
                InputStream in = body.byteStream();
                if (in == null) {
                    return 0L;
                }
                try (InputStream input = in;
                        FileOutputStream out = new FileOutputStream(file)) {
                    byte[] buffer = new byte[CHUNK];
                    long total = 0L;
                    int n;
                    while ((n = input.read(buffer)) > 0) {
                        out.write(buffer, 0, n);
                        total += n;
                    }
                    out.flush();
                    out.getFD().sync();
                    return total;
                }
            }
        } catch (Exception e) {
            onLog.invoke("map-part-error " + e.getClass().getSimpleName()
                + ": " + e.getMessage());
            return 0L;
        }
    }

    protected final boolean store(File tmp, File target) {
        if (target.exists() && !target.delete()) {
            Log.w(TAG, "map-store target-locked " + target.getName());
        }
        if (tmp.renameTo(target) && target.isFile()
                && target.length() > 0L) {
            return true;
        }
        try {
            try (FileInputStream in = new FileInputStream(tmp);
                    FileOutputStream out = new FileOutputStream(target)) {
                byte[] buffer = new byte[CHUNK];
                int n;
                while ((n = in.read(buffer)) > 0) {
                    out.write(buffer, 0, n);
                }
                out.flush();
                out.getFD().sync();
            }
            tmp.delete();
            return target.isFile() && target.length() > 0L;
        } catch (Exception e) {
            Long space = null;
            File parent = target.getParentFile();
            if (parent != null) {
                space = Long.valueOf(parent.getUsableSpace());
            }
            Log.w(TAG, "map-store copy-failed "
                + e.getClass().getSimpleName() + " space=" + space);
            return false;
        }
    }

    protected final Pair assemble(List parts, File dir, File target,
            long total, String finalSha, Function3 onProgress,
            Function1 onLog) {
        List missing = new ArrayList();
        for (int i = 1; i <= parts.size(); i++) {
            if (!partFile(dir, i).isFile()) {
                missing.add(Integer.valueOf(i));
            }
        }
        if (!missing.isEmpty()) {
            StringBuilder joined = new StringBuilder();
            for (Object item : missing) {
                if (joined.length() > 0) {
                    joined.append(",");
                }
                joined.append(item);
            }
            onLog.invoke("map-assemble-blocked missing=" + joined);
            return null;
        }
        if (target.getParentFile() != null) {
            target.getParentFile().mkdirs();
        }
        File tmp = new File(target.getParentFile(), target.getName() + ".new");
        tmp.delete();
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            long written = 0L;
            try (FileOutputStream out = new FileOutputStream(tmp)) {
                int index = 0;
                for (Object item : parts) {
                    index++;
                    try (FileInputStream in = new FileInputStream(
                            partFile(dir, index))) {
                        byte[] buffer = new byte[CHUNK];
                        int n;
                        while ((n = in.read(buffer)) > 0) {
                            out.write(buffer, 0, n);
                            digest.update(buffer, 0, n);
                            written += n;
                            if (written % 5242880L < 65536L) {
                                onProgress.invoke(Integer.valueOf(index),
                                    Integer.valueOf(parts.size()),
                                    Integer.valueOf((int) (100L * written
                                        / Math.max(1L, total))));
                            }
                        }
                    }
                }
                out.flush();
                out.getFD().sync();
            }
            byte[] hash = digest.digest();
            Intrinsics.checkNotNullExpressionValue(hash, "digest(...)");
            String sha = hex(hash);
            if (written == total
                    && StringsKt.equals(sha, finalSha, true)) {
                if (!tmp.renameTo(target)) {
                    target.delete();
                    if (!tmp.renameTo(target)) {
                        tmp.delete();
                        return null;
                    }
                }
                onLog.invoke("map-assemble-ok bytes=" + written + " sha="
                    + StringsKt.take(sha, 12) + " path="
                    + target.getAbsolutePath());
                return TuplesKt.to(Long.valueOf(written), sha);
            }
            onLog.invoke("map-assemble-mismatch bytes=" + written
                + " expected=" + total + " sha="
                + StringsKt.take(sha, 12) + " expectedSha="
                + StringsKt.take(finalSha, 12));
            tmp.delete();
            return null;
        } catch (Exception e) {
            onLog.invoke("map-assemble-failed "
                + e.getClass().getSimpleName() + ": " + e.getMessage());
            tmp.delete();
            return null;
        }
    }

    public final File partFile(File dir, int index) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String name = String.format("part%02d.bin",
            new Object[] { Integer.valueOf(index) });
        Intrinsics.checkNotNullExpressionValue(name, "format(...)");
        return new File(dir, name);
    }

    public final String sha256(File file) throws Exception {
        Intrinsics.checkNotNullParameter(file, "file");
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        try (FileInputStream in = new FileInputStream(file)) {
            byte[] buffer = new byte[CHUNK];
            int n;
            while ((n = in.read(buffer)) > 0) {
                digest.update(buffer, 0, n);
            }
        }
        byte[] hash = digest.digest();
        Intrinsics.checkNotNullExpressionValue(hash, "digest(...)");
        return hex(hash);
    }

    public final String shaOrEmpty(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            return file.isFile() ? sha256(file) : "";
        } catch (Exception e) {
            return "";
        }
    }

    private static String hex(byte[] bytes) {
        StringBuilder out = new StringBuilder();
        for (byte b : bytes) {
            String part = String.format("%02x",
                new Object[] { Byte.valueOf(b) });
            Intrinsics.checkNotNullExpressionValue(part, "format(...)");
            out.append(part);
        }
        return out.toString();
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapDownload بنفس الترتيب
    public static dev.togo.rider.offlinemap.MapDownload clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MapDownload();
    }
}
