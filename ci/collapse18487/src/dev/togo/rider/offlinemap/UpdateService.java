package dev.togo.rider.offlinemap;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.offlinemap.UpdateJob;
import dev.togo.rider.offlinemap.UpdateRelease;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class UpdateService extends Service {

    public static final String CHANNEL = "rider_update_download";
    public static final int NOTIF_ID = 4711;

    private Function0 serviceListener;
    private WifiManager.WifiLock wifiLock;

    public UpdateService() {
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        final NotificationManager manager =
            (NotificationManager) getSystemService(NotificationManager.class);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel channel =
                new NotificationChannel(CHANNEL, "تنزيل التحديث", 2);
            channel.setShowBadge(false);
            manager.createNotificationChannel(channel);
        }
        startForeground(NOTIF_ID, build(0, 0L, "بنجهّز التنزيل…"));
        try {
            WifiManager wifi =
                (WifiManager) getApplicationContext().getSystemService(WifiManager.class);
            WifiManager.WifiLock lock =
                wifi != null ? wifi.createWifiLock(3, "rider-update") : null;
            if (lock != null) {
                lock.setReferenceCounted(false);
                lock.acquire();
                this.wifiLock = lock;
            }
            Log.i("RiderUpdate", "update-wifilock held="
                + (lock != null ? Boolean.valueOf(lock.isHeld()) : null));
        } catch (Throwable th) {
        }
        Log.i("RiderUpdate", "update-service-start foreground=true");
        final Function0[] listenerRef = new Function0[1];
        Function0 listener = new Function0() {
            @Override
            public Object invoke() {
                long done = UpdateJob.INSTANCE.getDone();
                long size;
                if (UpdateJob.INSTANCE.getTotal() > 0) {
                    size = UpdateJob.INSTANCE.getTotal();
                } else {
                    UpdateRelease release = UpdateJob.INSTANCE.getRelease();
                    size = release != null ? release.getSize() : 0L;
                }
                int pct = size > 0 ? (int) ((100 * done) / size) : 0;
                String detail = UpdateJob.INSTANCE.getDetail();
                if (detail == null) {
                    detail = "بيبدأ التنزيل…";
                }
                try {
                    manager.notify(NOTIF_ID, build(pct, done, detail));
                } catch (Throwable th) {
                }
                UpdateCardState state = UpdateJob.INSTANCE.getState();
                switch (state) {
                    case READY:
                    case INSTALLING:
                    case DOWNLOAD_FAILED:
                    case NO_SPACE:
                    case OFFLINE:
                    case PERMISSION_DENIED:
                    case INSTALL_FAILED:
                    case AVAILABLE:
                        Log.i("RiderUpdate", "update-service-stop state=" + state);
                        if (listenerRef[0] == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listener");
                        }
                        UpdateJob.INSTANCE.removeListener(listenerRef[0]);
                        stopSelf();
                        break;
                    default:
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        listenerRef[0] = listener;
        this.serviceListener = listener;
        UpdateJob.INSTANCE.addListener(listener);
        UpdateJob.INSTANCE.start(this);
        return 2;
    }

    @Override
    public void onDestroy() {
        Log.i("RiderUpdate", "update-service-destroy");
        try {
            WifiManager.WifiLock lock = this.wifiLock;
            if (lock != null && lock.isHeld()) {
                lock.release();
            }
        } catch (Throwable th) {
        }
        Function0 listener = this.serviceListener;
        if (listener != null) {
            UpdateJob.INSTANCE.removeListener(listener);
        }
        this.serviceListener = null;
        super.onDestroy();
    }

    public final Notification build(int pct, long done, String text) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle("تنزيل التحديث")
            .setContentText(text)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setPriority(-1);
        Intrinsics.checkNotNullExpressionValue(builder, "setPriority(...)");
        if (done > 0) {
            builder.setProgress(100, RangesKt.coerceIn(pct, 0, 100), false);
        }
        Notification notification = builder.build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        return notification;
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.UpdateService بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.UpdateService.Companion Companion = new dev.togo.rider.offlinemap.UpdateService.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static final android.app.Notification access$build(dev.togo.rider.offlinemap.UpdateService a0, int a1, long a2, java.lang.String a3) {
        android.app.Notification p0 = a0.build(a1, a2, a3);
        return p0;
    }
    public static final class Companion {

        private Companion() {
        }

        public final void begin(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ContextCompat.startForegroundService(context,
                new Intent(context, (Class<?>) UpdateService.class));
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
