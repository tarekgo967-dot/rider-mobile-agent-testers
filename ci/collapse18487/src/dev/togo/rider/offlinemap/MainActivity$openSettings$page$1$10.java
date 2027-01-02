package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.ShiftAlarm;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openSettings$page$1$10 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$openSettings$page$1$10(MainActivity this$0) {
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
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
