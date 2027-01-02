package dev.togo.rider.offlinemap;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.content.FileProvider;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class InstallSession {

    public static final String ACTION = "dev.togo.rider.offlinemap.INSTALL_STATUS";
    public static final String TAG = "RiderUpdate";
    public static volatile boolean active;
    public static BroadcastReceiver activeReceiver;
    public static volatile int activeSession;
    public static volatile boolean fallbackUsed;
    public static volatile boolean pendingSeen;

    public InstallSession() {
    }

    public final Pair cardFor(int status) {
        if (status == -1) {
            return TuplesKt.to(UpdateCardState.INSTALLING,
                "خطوتين: اضغط «تثبيت» في شاشة أندرويد، وبعدها «تثبيت» في فحص Play Protect");
        }
        if (status == 0) {
            return TuplesKt.to(UpdateCardState.HIDDEN, "تم تثبيت التحديث");
        }
        if (status == 4) {
            return TuplesKt.to(UpdateCardState.INSTALL_FAILED, "ملف التحديث تالف");
        }
        if (status == 5) {
            return TuplesKt.to(UpdateCardState.INSTALL_FAILED,
                "توقيع مختلف عن النسخة المثبتة");
        }
        if (status == 6) {
            return TuplesKt.to(UpdateCardState.NO_SPACE, "مساحة غير كافية للتثبيت");
        }
        if (status == 7) {
            return TuplesKt.to(UpdateCardState.INSTALL_FAILED,
                "التحديث مش متوافق مع الجهاز");
        }
        return TuplesKt.to(UpdateCardState.INSTALL_FAILED,
            "فشل التثبيت: " + describe(status));
    }

    public final String describe(int status) {
        switch (status) {
            case -1:
                return "محتاج موافقة من المستخدم";
            case 0:
                return "تم التثبيت";
            case 1:
                return "فشل التثبيت";
            case 2:
                return "أندرويد أو مشرف الجهاز منع التثبيت";
            case 3:
                return "التثبيت اتلغى";
            case 4:
                return "ملف التحديث تالف";
            case 5:
                return "توقيع مختلف عن النسخة المثبتة";
            case 6:
                return "مساحة غير كافية";
            case 7:
                return "التحديث مش متوافق مع الجهاز";
            default:
                return "حالة غير معروفة";
        }
    }

    public final boolean hasRoomFor(long freeBytes, long apkSize) {
        return freeBytes >= requiredBytes(apkSize);
    }

    public final String logLine(int status, String message) {
        if (message == null) {
            message = "-";
        }
        return "update-install-status=" + status + " msg=" + message
            + " reason=" + describe(status);
    }

    public final boolean needsUserAction(int status) {
        return status == -1;
    }

    public final void finishActive() {
        active = false;
        activeSession = -1;
        activeReceiver = null;
    }

    public final boolean openFallback(Context context, File apk) {
        try {
            Uri uri = FileProvider.getUriForFile(context,
                context.getPackageName() + ".updates", apk);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.setClipData(ClipData.newRawUri("", uri));
            intent.addFlags(268435457);
            Log.i(TAG, "update-install-fallback-intent-open");
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            Log.i(TAG, "update-install-fallback-intent-failed");
            return false;
        }
    }

    public final long requiredBytes(long apkSize) {
        return apkSize + 209715200L;
    }

    public final String sizeText(long bytes) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%,.1f",
            Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return StringsKt.replace$default(format, ",", ",", false, 4, null) + " ميجا";
    }

    public final boolean start(final Context context, final File apk,
            final Function2 onResult) {
        if (!apk.isFile()) {
            return false;
        }
        if (active) {
            Log.i(TAG, "update-install-duplicate-tap-ignored");
            return true;
        }
        active = true;
        pendingSeen = false;
        fallbackUsed = false;
        activeSession = -1;
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    run$orig111();
                } catch (Throwable th) {
                    Log.e(MainActivity.TAG, "async-guard111 installWorker", th);
                }
            }

            public void run$orig111() {
                if (InstallSession.INSTANCE.startInternal(context, apk, onResult)) {
                    return;
                }
                InstallSession.INSTANCE.finishActive();
                if (!fallbackUsed) {
                    fallbackUsed = true;
                    if (InstallSession.INSTANCE.openFallback(context, apk)) {
                        onResult.invoke(Integer.valueOf(-1), "fallback");
                        return;
                    }
                }
                onResult.invoke(Integer.valueOf(1), "session-refused");
            }
        }, "rider-update-install").start();
        return true;
    }

    public final boolean startInternal(final Context context, final File apk,
            final Function2 onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apk, "apk");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!apk.isFile()) {
            Log.i(TAG, "update-session-refused reason=no-file path="
                + apk.getAbsolutePath());
            return false;
        }
        final PackageInstaller installer =
            context.getPackageManager().getPackageInstaller();
        Intrinsics.checkNotNullExpressionValue(installer, "getPackageInstaller(...)");
        PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(1);
        String packageName = context.getPackageName();
        params.setAppPackageName(packageName);
        for (PackageInstaller.SessionInfo info : installer.getMySessions()) {
            String appPackageName = info.getAppPackageName();
            if (appPackageName != null && appPackageName.equals(packageName)) {
                int sessionId = info.getSessionId();
                Log.i(TAG, "update-session-abandon-old id=");
                try {
                    installer.abandonSession(sessionId);
                } catch (Throwable th) {
                }
            }
        }
        final int sessionId;
        try {
            sessionId = installer.createSession(params);
        } catch (Exception e) {
            Log.i(TAG, "update-session-create-failed "
                + e.getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        }
        long length = apk.length();
        File parent = apk.getParentFile();
        Log.i(TAG, "update-session-open id=" + sessionId + " bytes=" + length
            + " free=" + (parent != null ? Long.valueOf(parent.getUsableSpace()) : null));
        try {
            PackageInstaller.Session session = installer.openSession(sessionId);
            try {
                OutputStream out = session.openWrite("rider-update.apk", 0L, apk.length());
                try {
                    FileInputStream in = new FileInputStream(apk);
                    try {
                        byte[] buffer = new byte[65536];
                        long written = 0L;
                        while (true) {
                            int read = in.read(buffer);
                            if (read <= 0) {
                                break;
                            }
                            out.write(buffer, 0, read);
                            written += read;
                        }
                        out.flush();
                        session.fsync(out);
                        long expected = apk.length();
                        String line = "update-session-written bytes=" + written
                            + " expected=" + expected;
                        if (written != expected) {
                            throw new IOException("written bytes mismatch");
                        }
                        Log.i(TAG, line);
                    } finally {
                        in.close();
                    }
                } finally {
                    out.close();
                }
            } finally {
                session.close();
            }
        } catch (Exception e) {
            Log.i(TAG, "update-session-write-failed "
                + e.getClass().getSimpleName() + ": " + e.getMessage());
            try {
                installer.abandonSession(sessionId);
            } catch (Throwable th) {
            }
            return false;
        }
        activeSession = sessionId;
        BroadcastReceiver receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent intent) {
                try {
                    onReceive$orig111(ctx, intent);
                } catch (Throwable th) {
                    Log.e(MainActivity.TAG, "async-guard111 installReceiver", th);
                }
            }

            public void onReceive$orig111(Context ctx, Intent intent) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(intent, "intent");
                int status = intent.getIntExtra("android.content.pm.extra.STATUS", 1);
                int sid = intent.getIntExtra("android.content.pm.extra.SESSION_ID", -1);
                if (sid != -1 && sid != activeSession) {
                    Log.i(TAG, "update-install-stale-session-ignored");
                    return;
                }
                String message =
                    intent.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                Log.i(TAG, InstallSession.INSTANCE.logLine(status, message));
                if (InstallSession.INSTANCE.needsUserAction(status)) {
                    Intent userAction;
                    if (Build.VERSION.SDK_INT >= 33) {
                        userAction = intent.getParcelableExtra(
                            "android.intent.extra.INTENT", Intent.class);
                    } else {
                        userAction = (Intent) intent.getParcelableExtra(
                            "android.intent.extra.INTENT");
                    }
                    if (userAction != null) {
                        userAction.addFlags(268435456);
                        Log.i(TAG, "update-install-user-action-open");
                        try {
                            ctx.startActivity(userAction);
                        } catch (Throwable th) {
                        }
                    } else {
                        Log.i(TAG, "update-install-user-action-missing");
                    }
                }
                if (status == -1) {
                    pendingSeen = true;
                    onResult.invoke(Integer.valueOf(status), message);
                    return;
                }
                try {
                    ctx.unregisterReceiver(this);
                } catch (Throwable th) {
                }
                InstallSession.INSTANCE.finishActive();
                onResult.invoke(Integer.valueOf(status), message);
            }
        };
        activeReceiver = receiver;
        context.registerReceiver(receiver, new IntentFilter(ACTION), 4);
        PendingIntent pending = PendingIntent.getBroadcast(context, sessionId,
            new Intent(ACTION).setPackage(context.getPackageName()), 167772160);
        try {
            PackageInstaller.Session session = installer.openSession(sessionId);
            try {
                session.commit(pending.getIntentSender());
            } finally {
                session.close();
            }
        } catch (Exception e) {
            Log.i(TAG, "update-session-commit-failed "
                + e.getClass().getSimpleName() + ": " + e.getMessage());
            try {
                installer.abandonSession(sessionId);
            } catch (Throwable th) {
            }
            return false;
        }
        Log.i(TAG, "update-session-committed id=" + sessionId);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                if (active && activeSession == sessionId && !pendingSeen) {
                    Log.i(TAG, "update-install-watchdog-timeout fallback");
                    try {
                        context.getPackageManager().getPackageInstaller()
                            .abandonSession(sessionId);
                    } catch (Throwable th) {
                    }
                    BroadcastReceiver current = activeReceiver;
                    if (current != null) {
                        try {
                            context.unregisterReceiver(current);
                        } catch (Throwable th) {
                        }
                    }
                    InstallSession.INSTANCE.finishActive();
                    if (fallbackUsed) {
                        return;
                    }
                    fallbackUsed = true;
                    InstallSession.INSTANCE.openFallback(context, apk);
                }
            }
        }, 20000L);
        return true;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.InstallSession بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.InstallSession INSTANCE = new dev.togo.rider.offlinemap.InstallSession();
}
