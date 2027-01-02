package dev.togo.rider.offlinemap;

import android.os.Build;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openSettings$page$1$8 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$openSettings$page$1$8(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-exact-open tapped");
        if (Build.VERSION.SDK_INT >= 31) {
            MainActivity.access$openSystemScreen(this.this$0, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM", "exact");
        }
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
