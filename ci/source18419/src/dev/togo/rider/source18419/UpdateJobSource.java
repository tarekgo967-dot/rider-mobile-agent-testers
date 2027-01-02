package dev.togo.rider.source18419;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import dev.togo.rider.offlinemap.DownloadGuard;
import dev.togo.rider.offlinemap.InstallSession;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.offlinemap.UpdateJob;
import dev.togo.rider.offlinemap.UpdateLog;
import dev.togo.rider.offlinemap.UpdateParts;
import dev.togo.rider.offlinemap.UpdatePatch;
import dev.togo.rider.offlinemap.UpdateRelease;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * 18443: نقل وحدة UpdateJob (object) كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: نفس الحقول الstatic وترتيب تهيئتها ونفس اللوجات
 * وفروع الباتش/الأجزاء/الملف الواحد ونفس محاولات transfer الخمس
 * ونفس حساب tick/detailFor. UpdateJob في smali غلاف يرث UpdateJobSource
 * وبيحتفظ بـINSTANCE وclinit والكونستركتور الخاص بس.
 * publish$default بنفس التوقيع والماسك (الباراميتر الأول UpdateJob).
 * start$lambda$6 وtransfer اتعاد بناؤهما من smali فرعًا فرعًا بعد ما
 * jadx فشل فيهما؛ علم settled في start$lambda$6 هو v2 في smali.
 */
public class UpdateJobSource {
    private static final int MAX_ATTEMPTS = 5;
    private static final long RETRY_BACKOFF_MS = 1500L;
    private static final String TAG = "RiderUpdate";
    private static final long TICK_MS = 500L;
    private static Context appContext;
    private static volatile long bytesPerSecond;
    private static volatile boolean cancelRequested;
    private static final OkHttpClient client = new OkHttpClient();
    private static volatile String detail;
    private static volatile long done;
    private static volatile boolean installOpened;
    private static volatile int lastPartLogged = -2;
    private static long lastTick;
    private static long lastTickBytes;
    private static final CopyOnWriteArrayList listeners = new CopyOnWriteArrayList();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static volatile File partForLog;
    private static final Object partLock = new Object();
    private static volatile int patchRefusedFor = -1;
    private static volatile UpdateRelease release;
    private static volatile boolean running;
    private static volatile UpdateCardState state = UpdateCardState.HIDDEN;
    private static Thread thread;
    private static volatile long total;

    protected UpdateJobSource() {
    }

    private static RuntimeException sneaky(Throwable e) {
        UpdateJobSource.<RuntimeException>sneakyThrow(e);
        return null;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable e) throws T {
        throw (T) e;
    }

    public final UpdateRelease getRelease() {
        return release;
    }

    public final void setRelease(UpdateRelease updateRelease) {
        release = updateRelease;
    }

    public final UpdateCardState getState() {
        return state;
    }

    public final void setState(UpdateCardState updateCardState) {
        Intrinsics.checkNotNullParameter(updateCardState, "<set-?>");
        state = updateCardState;
    }

    public final long getDone() {
        return done;
    }

    public final void setDone(long j) {
        done = j;
    }

    public final long getTotal() {
        return total;
    }

    public final void setTotal(long j) {
        total = j;
    }

    public final String getDetail() {
        return detail;
    }

    public final void setDetail(String str) {
        detail = str;
    }

    public final long getBytesPerSecond() {
        return bytesPerSecond;
    }

    public final void setBytesPerSecond(long j) {
        bytesPerSecond = j;
    }

    public final boolean getCancelRequested() {
        return cancelRequested;
    }

    public final void setCancelRequested(boolean z) {
        cancelRequested = z;
    }

    public final boolean getInstallOpened() {
        return installOpened;
    }

    public final void setInstallOpened(boolean z) {
        installOpened = z;
    }

    public final void addListener(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = listeners;
        if (copyOnWriteArrayList.contains(listener)) {
            return;
        }
        copyOnWriteArrayList.add(listener);
    }

    public final void removeListener(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.remove(listener);
    }

    public final void bind(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (appContext == null) {
            appContext = context.getApplicationContext();
        }
    }

    public final boolean isRunning() {
        return running;
    }

    public final File updateFile(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Context context = appContext;
        if (context == null) {
            throw new IllegalStateException("UpdateJob.bind was never called".toString());
        }
        File file = new File(context.getFilesDir(), "updates");
        file.mkdirs();
        return new File(file, name);
    }

    private final int installedCode(Context context) {
        try {
            return (int) RangesKt.coerceIn(
                context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0)
                    .getLongVersionCode(), 0L, 2147483647L);
        } catch (Exception e) {
            throw sneaky(e);
        }
    }

    private final String baseApkPath(Context context) {
        try {
            String sourceDir = context.getPackageManager()
                .getApplicationInfo(context.getPackageName(), 0).sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            return sourceDir;
        } catch (Exception e) {
            throw sneaky(e);
        }
    }

    private final UpdatePatch$Plan planFor(Context context, UpdateRelease target) {
        int installedCode = installedCode(context);
        Log.i(TAG, "update-patch-consider from=" + installedCode
            + " available=" + target.getPatches().size()
            + " listed=" + CollectionsKt.joinToString$default(
                target.getPatches(), ",", null, null, 0, null,
                new Function1() {
                    public Object invoke(Object it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return String.valueOf(((UpdatePatch$Plan) it).getFrom());
                    }
                }, 30, null));
        if (target.getPatches().isEmpty()) {
            return null;
        }
        UpdatePatch$Plan patchFrom = target.patchFrom(installedCode);
        if (patchFrom == null) {
            Log.i(TAG, "update-patch-skip reason=no-patch-for-installed installed="
                + installedCode + " available="
                + CollectionsKt.joinToString$default(
                    target.getPatches(), ",", null, null, 0, null,
                    new Function1() {
                        public Object invoke(Object it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return String.valueOf(((UpdatePatch$Plan) it).getFrom());
                        }
                    }, 30, null));
            return null;
        }
        if (patchRefusedFor == target.getVersionCode()) {
            Log.i(TAG, "update-patch-skip reason=already-refused installed="
                + installedCode);
            return null;
        }
        if (patchFrom.getSize() > 0
                && (target.getSize() <= 0 || patchFrom.getSize() < target.getSize())) {
            return patchFrom;
        }
        Log.i(TAG, "update-patch-skip reason=not-smaller patch=" + patchFrom.getSize()
            + " apk=" + target.getSize());
        return null;
    }

    public static void publish$default(UpdateJob updateJob, UpdateCardState updateCardState,
            String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        updateJob.publish(updateCardState, str);
    }

    public final void publish(UpdateCardState next, String detail2) {
        Intrinsics.checkNotNullParameter(next, "next");
        state = next;
        detail = detail2;
        notifyChanged();
    }

    public static final void notifyChanged$lambda$3() {
        Iterator it = listeners.iterator();
        while (it.hasNext()) {
            Function0 function0 = (Function0) it.next();
            try {
                function0.invoke();
            } catch (Throwable th) {
                // runCatching في الأصل: الخطأ يبتلع لكل مستمع على حدة
            }
        }
    }

    public final void notifyChanged() {
        main.post(new Runnable() {
            public void run() {
                UpdateJobSource.notifyChanged$lambda$3();
            }
        });
    }

    public final synchronized void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        bind(context);
        final UpdateRelease updateRelease = release;
        if (updateRelease == null) {
            Log.i(TAG, "update-download-refused reason=no-release");
            return;
        }
        if (running) {
            Log.i(TAG, "update-download-refused reason=already-running");
            return;
        }
        final Context context2 = appContext;
        if (context2 == null) {
            Log.w(TAG, "update-download-refused reason=no-context");
            publish(UpdateCardState.DOWNLOAD_FAILED,
                "مش قادر أبدأ التنزيل. اقفل التطبيق وافتحه تاني.");
            return;
        }
        if (updateRelease.getVersionCode() <= installedCode(context2)) {
            File updateFile = updateFile("update.apk");
            if (updateFile.isFile()) {
                Log.i(TAG, "update-stale-cleared reason=installed installed="
                    + installedCode(context2) + " remote="
                    + updateRelease.getVersionCode()
                    + " bytes=" + updateFile.length());
                UpdateLog.INSTANCE.write(context2,
                    "update-stale-cleared reason=installed");
                updateFile.delete();
            }
            return;
        }
        running = true;
        Log.i(TAG, "update-download-start url=" + updateRelease.getApkUrl()
            + " size=" + updateRelease.getSize());
        final UpdatePatch$Plan planFor = planFor(context2, updateRelease);
        if (!online(context2)) {
            Log.i(TAG, "update-download-refused reason=offline");
            running = false;
            publish$default(UpdateJob.INSTANCE, UpdateCardState.OFFLINE, null, 2, null);
            return;
        }
        if (updateRelease.getSize() > 0
                && !InstallSession.INSTANCE.hasRoomFor(
                    context2.getFilesDir().getUsableSpace(), updateRelease.getSize())) {
            Log.i(TAG, "update-download-refused reason=no-space free="
                + context2.getFilesDir().getUsableSpace()
                + " need=" + updateRelease.getSize());
            running = false;
            publish(UpdateCardState.NO_SPACE,
                "محتاج " + mb(updateRelease.getSize()) + " ميجا، المتاح "
                    + mb(context2.getFilesDir().getUsableSpace()));
            return;
        }
        if (metered(context2) && state != UpdateCardState.METERED) {
            long size = planFor != null ? planFor.getSize() : updateRelease.getSize();
            Log.i(TAG, "update-download-refused reason=metered bytes=" + size);
            running = false;
            publish(UpdateCardState.METERED, mb(size) + " ميجا على بيانات الموبايل");
            return;
        }
        if (!canInstall(context2)) {
            Log.i(TAG, "update-download-refused reason=install-permission-missing");
            running = false;
            publish$default(UpdateJob.INSTANCE, UpdateCardState.PERMISSION_DENIED,
                null, 2, null);
            return;
        }
        final File updateFile2 = updateFile("update.apk.part");
        if (updateFile2.isFile()) {
            Log.i(TAG, "update-part-discard bytes=" + updateFile2.length()
                + " reason=no-trusted-resume");
            UpdateLog.INSTANCE.write(context2,
                "update-part-discard bytes=" + updateFile2.length());
            updateFile2.delete();
        }
        partForLog = updateFile2;
        lastPartLogged = -2;
        final File updateFile3 = updateFile("update.apk");
        if (verifiedApk(context2, updateRelease) != null) {
            Log.i(TAG, "update-download-skip reason=already-downloaded sha=match bytes="
                + updateFile3.length());
            UpdateLog.INSTANCE.write(context2,
                "update-download-skip reason=already-downloaded sha=match bytes="
                    + updateFile3.length());
            running = false;
            done = updateFile3.length();
            total = updateFile3.length();
            publish$default(UpdateJob.INSTANCE, UpdateCardState.READY, null, 2, null);
            return;
        }
        if (updateFile2.isFile() && DownloadGuard.INSTANCE.oversize(
                updateFile2.length(), updateRelease.getSize())) {
            long length = updateFile2.length();
            Log.i(TAG, "update-part-oversize bytes=" + length
                + " size=" + updateRelease.getSize() + " action=delete");
            UpdateLog.INSTANCE.write(context2,
                "update-part-oversize bytes=" + length
                    + " size=" + updateRelease.getSize());
            updateFile2.delete();
            publish(UpdateCardState.DOWNLOAD_FAILED,
                DownloadGuard.failureText$default(DownloadGuard.INSTANCE,
                    DownloadGuard.Failure.OVERSIZE, 0L, updateRelease.getSize(),
                    null, 8, null));
        }
        if (state == UpdateCardState.DOWNLOAD_FAILED && updateRelease.getSize() > 0
                && updateFile2.isFile()
                && updateFile2.length() >= updateRelease.getSize()) {
            Log.i(TAG, "update-download-restart reason=explicit-retry bytes="
                + updateFile2.length());
            updateFile2.delete();
        }
        cancelRequested = false;
        installOpened = false;
        done = updateFile2.isFile() ? updateFile2.length() : 0L;
        total = updateRelease.getSize();
        bytesPerSecond = 0L;
        lastTick = 0L;
        lastTickBytes = done;
        state = UpdateCardState.DOWNLOADING;
        detail = detailFor(done, total, 0L);
        Log.i(TAG, "update-download-allowed metered=" + metered(context2)
            + " free=" + context2.getFilesDir().getUsableSpace()
            + " resume=" + done);
        notifyChanged();
        Thread thread2 = new Thread(new Runnable() {
            public void run() {
                UpdateJobSource.start$lambda$6(planFor, updateRelease, context2,
                    updateFile3, updateFile2);
            }
        }, "rider-update-download");
        thread2.setDaemon(true);
        thread = thread2;
        thread2.start();
    }

    public static final void start$lambda$6(UpdatePatch$Plan plan,
            final UpdateRelease target, Context ctx, File apk, File part) {
        Intrinsics.checkNotNullParameter(target, "$target");
        Intrinsics.checkNotNullParameter(ctx, "$ctx");
        Intrinsics.checkNotNullParameter(apk, "$apk");
        Intrinsics.checkNotNullParameter(part, "$part");
        try {
            boolean settled;
            if (plan != null) {
                Log.i(TAG, "update-download-path=patch from=" + plan.getFrom()
                    + " to=" + target.getVersionCode()
                    + " patchBytes=" + plan.getSize()
                    + " apkBytes=" + target.getSize());
                UpdateLog.INSTANCE.write(ctx, "update-download-path=patch from="
                    + plan.getFrom() + " to=" + target.getVersionCode()
                    + " size=" + plan.getSize());
                UpdateJob updateJob = UpdateJob.INSTANCE;
                done = 0L;
                total = plan.getSize();
                detail = updateJob.detailFor(0L, plan.getSize(), 0L);
                updateJob.notifyChanged();
                String refusal;
                try {
                    refusal = UpdatePatch.INSTANCE.attempt(ctx, plan, target, apk,
                        new File(((UpdateJobSource) updateJob).baseApkPath(ctx)), client,
                        new Function1() {
                            public Object invoke(Object stage) {
                                Intrinsics.checkNotNullParameter(stage, "stage");
                                UpdateJob.INSTANCE.publish(
                                    UpdateCardState.DOWNLOADING, (String) stage);
                                return Unit.INSTANCE;
                            }
                        });
                } catch (Exception e) {
                    throw sneaky(e);
                }
                settled = true;
                if (refusal == null) {
                    done = apk.length();
                    total = apk.length();
                    publish$default(updateJob, UpdateCardState.READY, null, 2, null);
                } else {
                    patchRefusedFor = target.getVersionCode();
                    if (updateJob.metered(ctx) && plan.getSize() < target.getSize()) {
                        Log.i(TAG, "update-patch-regate reason=metered size="
                            + target.getSize());
                        updateJob.publish(UpdateCardState.METERED,
                            updateJob.mb(target.getSize())
                                + " ميجا على بيانات الموبايل");
                    } else {
                        settled = false;
                    }
                }
            } else {
                Log.i(TAG, "update-download-path=full reason=no-patch");
                settled = false;
            }
            if (!settled && target.getChunked()) {
                Log.i(TAG, "update-download-path=parts count="
                    + target.getParts().size());
                UpdateLog.INSTANCE.write(ctx, "update-download-path=parts count="
                    + target.getParts().size());
                String partsBase = target.getPartsBase();
                Intrinsics.checkNotNull(partsBase);
                File download;
                try {
                    download = UpdateParts.INSTANCE.download(ctx, partsBase,
                        target.getParts(), target.getSize(), target.getSha256(),
                        UpdateJob.INSTANCE.updateFile("parts"), apk,
                        new Function5() {
                            public Object invoke(Object i, Object i2, Object i3,
                                    Object j, Object j2) {
                                UpdateJob.INSTANCE.setDone(((Long) j).longValue());
                                UpdateJob.INSTANCE.setTotal(((Long) j2).longValue());
                                UpdateJob.INSTANCE.setDetail(
                                    PartPlan.INSTANCE.progressText(
                                        ((Integer) i).intValue(),
                                        ((Integer) i2).intValue(),
                                        ((Integer) i3).intValue()));
                                UpdateJob.INSTANCE.setState(
                                    UpdateCardState.DOWNLOADING);
                                UpdateJob.INSTANCE.notifyChanged();
                                return Unit.INSTANCE;
                            }
                        },
                        new Function1() {
                            public Object invoke(Object i) {
                                UpdateJob.INSTANCE.publish(
                                    UpdateCardState.DOWNLOAD_FAILED,
                                    PartPlan.INSTANCE.retryText(
                                        ((Integer) i).intValue(),
                                        target.getParts().size()));
                                return Unit.INSTANCE;
                            }
                        });
                } catch (Exception e) {
                    throw sneaky(e);
                }
                if (download != null) {
                    done = download.length();
                    total = download.length();
                    publish$default(UpdateJob.INSTANCE, UpdateCardState.READY,
                        null, 2, null);
                }
            } else if (!settled) {
                Log.i(TAG, "update-download-path=single");
                ((UpdateJobSource) UpdateJob.INSTANCE).transfer(target, part, apk);
            }
        } finally {
            running = false;
        }
    }

    public final void cancel() {
        cancelRequested = true;
        File updateFile = updateFile("update.apk.part");
        if (updateFile.isFile()) {
            Log.i(TAG, "update-part-discard bytes=" + updateFile.length()
                + " reason=cancelled");
            UpdateLog.INSTANCE.write(appContext,
                "update-part-discard bytes=" + updateFile.length());
            updateFile.delete();
        }
        Log.i(TAG, "update-cancel requested");
        publish$default(UpdateJob.INSTANCE, UpdateCardState.AVAILABLE, null, 2, null);
    }

    private final void transfer(UpdateRelease target, File part, File apk) {
        synchronized (partLock) {
            if (part.isFile()) {
                long length = part.length();
                Log.i(TAG, "update-part-discard bytes=" + length
                    + " reason=no-trusted-resume");
                UpdateLog.INSTANCE.write(appContext,
                    "update-part-discard bytes=" + length);
                part.delete();
            }
            done = 0L;
        }
        int attempt = 0;
        String lastReason = null;
        while (!cancelRequested
                && (target.getSize() <= 0 || part.length() < target.getSize())
                && attempt < MAX_ATTEMPTS) {
            attempt++;
            try {
                long have = part.isFile() ? part.length() : 0L;
                Log.i(TAG, "update-attempt n=" + attempt + " have=" + have
                    + " size=" + target.getSize());
                fetch(target, part, have);
            } catch (InterruptedException e) {
                Log.i(TAG, "update-download-cancelled at="
                    + (part.isFile() ? part.length() : 0L));
                return;
            } catch (Exception e) {
                if (cancelRequested) {
                    return;
                }
                lastReason = reason(e);
                Log.i(TAG, "update-download-attempt-failed n=" + attempt
                    + " text=" + e.getClass().getSimpleName() + ": " + e.getMessage());
                if (attempt < MAX_ATTEMPTS) {
                    try {
                        Thread.sleep(attempt * RETRY_BACKOFF_MS);
                    } catch (InterruptedException e2) {
                        return;
                    }
                }
            }
        }
        if (cancelRequested) {
            Log.i(TAG, "update-download-stopped reason=cancelled");
            return;
        }
        long have = part.isFile() ? part.length() : 0L;
        if (target.getSize() > 0 && have != target.getSize()) {
            String failureText = DownloadGuard.INSTANCE.failureText(
                DownloadGuard.Failure.NETWORK,
                Math.min(have, target.getSize()), target.getSize(),
                (lastReason == null ? "الشبكة قطعت" : lastReason)
                    + " · جرّبنا " + attempt + " مرات");
            Log.i(TAG, "update-download-incomplete have=" + have
                + " size=" + target.getSize() + " attempts=" + attempt
                + " reason=" + lastReason);
            publish(UpdateCardState.DOWNLOAD_FAILED, failureText);
            return;
        }
        verify(target, part, apk);
    }

    private final void fetch(UpdateRelease target, File part, long have)
            throws Exception {
        Request.Builder url = new Request.Builder().url(target.getApkUrl());
        if (have > 0) {
            url.header("Range", "bytes=" + have + "-");
        }
        Request build = url.build();
        Log.i(TAG, "update-download-request range="
            + (have > 0 ? "bytes=" + have + "-" : "none"));
        Response response = client.newCall(build).execute();
        try {
            if (response.code() == 200 && have > 0) {
                throw new IllegalStateException(
                    "السيرفر مش بيكمل من نص، رجّع 200 بدل 206");
            }
            if (response.code() != 200 && response.code() != 206) {
                throw new IllegalStateException("apk " + response.code());
            }
            boolean resume = response.code() == 206 && have > 0;
            if (resume && !DownloadGuard.INSTANCE.rangeMatches(
                    Response.header$default(response, "Content-Range", null, 2, null),
                    have)) {
                Log.i(TAG, "update-resume-mismatch have=" + have + " range="
                    + Response.header$default(response, "Content-Range", null, 2, null));
                UpdateLog.INSTANCE.write(appContext,
                    "update-resume-mismatch have=" + have + " range="
                        + Response.header$default(response, "Content-Range",
                            null, 2, null));
                part.delete();
                done = 0L;
                throw new IllegalStateException("السيرفر مكملش من نفس المكان");
            }
            ResponseBody body = response.body();
            Log.i(TAG, "update-download-response code=" + response.code()
                + " resume=" + resume
                + " contentLength=" + (body != null ? body.contentLength() : -1L)
                + " rangeHeader="
                + Response.header$default(response, "Content-Range", null, 2, null));
            if (!resume && part.isFile()) {
                part.delete();
            }
            if (!resume) {
                have = 0L;
            }
            ResponseBody body2 = response.body();
            long contentLength = body2 != null ? body2.contentLength() : -1L;
            if (total <= 0) {
                long j = contentLength + have;
                if (j <= 0) {
                    j = 0L;
                }
                total = j;
            }
            done = have;
            long began = System.currentTimeMillis();
            ResponseBody body3 = response.body();
            InputStream inputStream = body3 != null ? body3.byteStream() : null;
            if (inputStream != null) {
                try {
                    synchronized (partLock) {
                        FileOutputStream output = new FileOutputStream(part, resume);
                        try {
                            byte[] buffer = new byte[65536];
                            int read = inputStream.read(buffer);
                            int lastTickAt = -1;
                            while (read > 0) {
                                if (cancelRequested) {
                                    throw new InterruptedException("cancelled");
                                }
                                long onDisk = part.isFile() ? part.length() : 0L;
                                int capWrite = DownloadGuard.INSTANCE.capWrite(
                                    onDisk, target.getSize(), read);
                                if (capWrite <= 0) {
                                    Log.i(TAG, "update-write-cap reached onDisk="
                                        + onDisk + " size=" + target.getSize());
                                    throw new IllegalStateException("الملف وصل لحجمه");
                                }
                                output.write(buffer, 0, capWrite);
                                done += capWrite;
                                long now = System.currentTimeMillis();
                                if (now - lastTickAt >= TICK_MS) {
                                    tick(began);
                                    lastTickAt = (int) now;
                                }
                                read = inputStream.read(buffer);
                            }
                        } finally {
                            CloseableKt.closeFinally(output, null);
                        }
                    }
                } finally {
                    CloseableKt.closeFinally(inputStream, null);
                }
            }
            done = part.isFile() ? part.length() : done;
            tick(began);
        } finally {
            CloseableKt.closeFinally(response, null);
        }
    }

    private final void tick(long began) {
        File file = partForLog;
        long have = (file == null || !file.isFile()) ? -1L : file.length();
        int pct = (total <= 0 || have < 0) ? -1 : (int) ((100 * have) / total);
        if (pct != lastPartLogged) {
            lastPartLogged = pct;
            UpdateLog.INSTANCE.write(appContext,
                "update-part-progress have=" + have + " size=" + total
                    + " pct=" + pct);
        }
        long now = System.currentTimeMillis();
        double seconds = (now - began) / 1000.0d;
        if (seconds >= 0.5d) {
            long bps = (long) ((done - lastTickBytes) / seconds);
            if (bytesPerSecond > 0) {
                bps = ((bytesPerSecond * 3) + bps) / 4;
            }
            bytesPerSecond = bps;
        }
        lastTick = now;
        lastTickBytes = done;
        detail = detailFor(done, total, bytesPerSecond);
        state = UpdateCardState.DOWNLOADING;
        notifyChanged();
    }

    private final void verify(UpdateRelease target, File part, File apk) {
        long length = part.length();
        if (target.getSize() > 0 && length != target.getSize()) {
            Log.i(TAG, "update-verify-size mismatch actual=" + length
                + " expected=" + target.getSize());
            UpdateLog.INSTANCE.write(appContext,
                "update-verify-size mismatch actual=" + length
                    + " expected=" + target.getSize());
            part.delete();
            Log.i(TAG, "update-verify-delete reason=size bytes=" + length);
            publish(UpdateCardState.DOWNLOAD_FAILED,
                DownloadGuard.failureText$default(DownloadGuard.INSTANCE,
                    DownloadGuard.Failure.SIZE, length, target.getSize(),
                    null, 8, null));
            return;
        }
        Log.i(TAG, "update-verify-size ok bytes=" + length
            + " expected=" + target.getSize());
        publish(UpdateCardState.DOWNLOADING, "بنراجع الملف…");
        if (target.getSha256().length() > 0) {
            String sha256 = sha256(part);
            if (!StringsKt.equals(sha256, target.getSha256(), true)) {
                Log.i(TAG, "update-verify-sha mismatch actual=" + sha256
                    + " expected=" + target.getSha256() + " kept=" + length);
                UpdateLog.INSTANCE.write(appContext,
                    "update-verify-sha mismatch actual=" + sha256
                        + " expected=" + target.getSha256());
                part.delete();
                Log.i(TAG, "update-verify-delete reason=sha bytes=" + length);
                Log.i(TAG, "update-verify ok size=" + length + " sha="
                    + StringsKt.take(sha256, 12) + " matched=false");
                UpdateLog.INSTANCE.write(appContext,
                    "update-verify ok size=" + length + " sha="
                        + StringsKt.take(sha256, 12) + " matched=false");
                publish(UpdateCardState.DOWNLOAD_FAILED,
                    DownloadGuard.INSTANCE.failureText(DownloadGuard.Failure.SHA,
                        length, target.getSize(),
                        "متوقع " + StringsKt.take(target.getSha256(), 12)
                            + "… · اللي نزل " + StringsKt.take(sha256, 12) + "…"));
                return;
            }
            Log.i(TAG, "update-verify-sha ok sha=" + sha256);
            Log.i(TAG, "update-verify ok size=" + length + " sha="
                + StringsKt.take(sha256, 12) + " matched=true");
            UpdateLog.INSTANCE.write(appContext,
                "update-verify ok size=" + length + " sha="
                    + StringsKt.take(sha256, 12) + " matched=true");
        } else {
            Log.i(TAG, "update-verify-sha skipped reason=no-hash-in-descriptor");
        }
        if (apk.isFile() && !apk.delete()) {
            Log.i(TAG, "update-store-failed reason=old-file-locked bytes="
                + apk.length());
        }
        if (!part.renameTo(apk)) {
            Log.i(TAG, "update-store-failed reason=rename path="
                + part.getAbsolutePath() + " bytes=" + length);
            publish(UpdateCardState.DOWNLOAD_FAILED,
                DownloadGuard.failureText$default(DownloadGuard.INSTANCE,
                    DownloadGuard.Failure.STORE, length, target.getSize(),
                    null, 8, null));
        } else {
            done = apk.length();
            total = apk.length();
            bytesPerSecond = 0L;
            Log.i(TAG, "update-card-shown state=READY bytes=" + apk.length());
            publish$default(UpdateJob.INSTANCE, UpdateCardState.READY, null, 2, null);
        }
    }

    public final String detailFor(long done2, long total2, long bps) {
        String base = mb(done2) + "/" + mb(total2) + " ميجا، "
            + (total2 > 0 ? (int) ((100 * done2) / total2) : 0) + "%";
        if (bps <= 0 || total2 <= done2) {
            return base;
        }
        long remain = (total2 - done2) / bps;
        String remainText;
        if (remain < 60) {
            remainText = remain + " ثانية";
        } else if (remain < 3600) {
            String format = String.format(Locale.US, "%02d",
                Arrays.copyOf(new Object[]{Long.valueOf(remain % 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            remainText = (remain / 60) + ":" + format + " دقيقة";
        } else {
            String format = String.format(Locale.US, "%02d",
                Arrays.copyOf(new Object[]{Long.valueOf((remain % 3600) / 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            remainText = (remain / 3600) + ":" + format + " ساعة";
        }
        return base + "، باقي " + remainText;
    }

    public final String mb(long bytes) {
        return DownloadGuard.INSTANCE.mb(bytes);
    }

    public final File verifiedApk(Context context, UpdateRelease target) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(target, "target");
        File updateFile = updateFile("update.apk");
        if (!updateFile.isFile()) {
            return null;
        }
        if (target.getSize() > 0 && updateFile.length() != target.getSize()) {
            Log.i(TAG, "update-stale-discard reason=size have=" + updateFile.length()
                + " want=" + target.getSize());
            UpdateLog.INSTANCE.write(context,
                "update-stale-discard reason=size have=" + updateFile.length());
            updateFile.delete();
            return null;
        }
        if (StringsKt.isBlank(target.getSha256())) {
            return updateFile;
        }
        String sha256 = sha256(updateFile);
        if (StringsKt.equals(sha256, target.getSha256(), true)) {
            return updateFile;
        }
        Log.i(TAG, "update-stale-discard reason=sha have="
            + StringsKt.take(sha256, 12)
            + " want=" + StringsKt.take(target.getSha256(), 12)
            + " bytes=" + updateFile.length());
        UpdateLog.INSTANCE.write(context,
            "update-stale-discard reason=sha have=" + StringsKt.take(sha256, 12)
                + " want=" + StringsKt.take(target.getSha256(), 12));
        updateFile.delete();
        return null;
    }

    private final String sha256(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            FileInputStream input = new FileInputStream(file);
            try {
                byte[] buffer = new byte[65536];
                for (int read = input.read(buffer); read > 0;
                        read = input.read(buffer)) {
                    messageDigest.update(buffer, 0, read);
                }
            } finally {
                CloseableKt.closeFinally(input, null);
            }
            byte[] digest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
            return ArraysKt.joinToString$default(digest, "", null, null, 0, null,
                new Function1() {
                    public Object invoke(Object b) {
                        String format = String.format("%02x",
                            Arrays.copyOf(new Object[]{b}, 1));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                        return format;
                    }
                }, 30, null);
        } catch (Exception e) {
            throw sneaky(e);
        }
    }

    private final String reason(Exception e) {
        return e instanceof InterruptedException ? "اتلغى"
            : e instanceof UnknownHostException ? "مفيش اتصال"
            : e instanceof IOException ? "الشبكة قطعت أثناء التنزيل"
            : "حصل خطأ أثناء التنزيل";
    }

    public final boolean canInstall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 26
            || context.getPackageManager().canRequestPackageInstalls();
    }

    public final boolean online(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService,
            "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        NetworkCapabilities capabilities =
            connectivityManager.getNetworkCapabilities(activeNetwork);
        if (capabilities == null) {
            return false;
        }
        return capabilities.hasCapability(12);
    }

    public final boolean metered(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService,
            "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        NetworkCapabilities capabilities =
            connectivityManager.getNetworkCapabilities(activeNetwork);
        if (capabilities == null) {
            return false;
        }
        return !capabilities.hasCapability(11);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.UpdateJob بنفس الترتيب
    public static dev.togo.rider.offlinemap.UpdateJob clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.UpdateJob();
    }
}
