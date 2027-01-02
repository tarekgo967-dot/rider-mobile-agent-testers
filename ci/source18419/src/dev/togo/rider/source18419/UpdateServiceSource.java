package dev.togo.rider.source18419;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.offlinemap.UpdateJob;
import dev.togo.rider.offlinemap.UpdateRelease;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18449: نقل وحدة UpdateService كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس CHANNEL/
 * NOTIF_ID (4711) وonBind (null) وonStartCommand (قناة
 * rider_update_download بأهمية 2 وبلا badge، startForeground
 * بإشعار «بنجهّز التنزيل…»، WifiLock بوضع 3 واسم rider-update
 * وبلا reference-counted، لوجات update-wifilock/update-service-
 * start، listener بيحدّث الإشعار بنسبة done/size وبيوقف الخدمة
 * عند READY/INSTALLING/DOWNLOAD_FAILED/NO_SPACE/OFFLINE/
 * PERMISSION_DENIED/INSTALL_FAILED/AVAILABLE، addListener ثم
 * UpdateJob.start وبيرجع 2) وonDestroy (تحرير الـWifiLock
 * وإزالة الـlistener) وbuild (أيقونة stat_sys_download وعنوان
 * «تنزيل التحديث» وongoing وonlyAlertOnce وأولوية -1 وprogress
 * لما done>0 بنسبة محصورة 0..100). build كانت private في smali
 * وبقت public هنا عشان غلاف access$build يوصلها (فرق وصول بس).
 * jadx فكك runCatching فأُعيد بناؤها try/catch صريحة بنفس
 * اللوجات، وسمّى حقل Companion باسم INSTANCE فأُعيد من smali.
 * UpdateService في smali غلاف يرث UpdateServiceSource وبيحتفظ
 * بـCHANNEL/Companion/NOTIF_ID وclinit والكونستركتور العام
 * وaccess$build بنفس التوقيعات؛ الاسم في المانيفست
 * (dev.togo.rider.offlinemap.UpdateService، exported=false،
 * foregroundServiceType=dataSync) بلا أي تغيير. كلاس الـlistener
 * وWhenMappings القديمين اتحذفا (صفر مراجع خارجية) وبقى
 * anonymous في السورس. الوارد من سورس classes5.dex
 * (UpdateControllerSource عبر Companion.begin).
 */
public class UpdateServiceSource extends Service {
    public static final String CHANNEL = "rider_update_download";
    public static final int NOTIF_ID = 4711;

    private Function0 serviceListener;
    private WifiManager.WifiLock wifiLock;

    public UpdateServiceSource() {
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
    public static dev.togo.rider.offlinemap.UpdateService.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.UpdateService.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
