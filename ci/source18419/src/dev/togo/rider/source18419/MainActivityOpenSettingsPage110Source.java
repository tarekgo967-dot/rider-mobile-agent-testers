package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.ShiftAlarm;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$10 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage110Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityOpenSettingsPage110Source(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-alarm-test-tapped");
        if (!ShiftAlarm.INSTANCE.canNotify(this.this$0)) {
            Log.i("RiderOfflineMap", "alarm-test notifications=denied requesting-permission");
            MainActivity.access$requestNotificationPermissionIfNeeded(this.this$0, true);
        }
        ShiftAlarm.INSTANCE.scheduleTest(this.this$0, Session.INSTANCE.subject(this.this$0));
        return Unit.INSTANCE;
    }
}
