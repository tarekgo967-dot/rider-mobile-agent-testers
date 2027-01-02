package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$sheet$1$7 extends Lambda implements Function0 {

    public final HomeOverlay this$0;

    public HomeOverlay$sheet$1$7(HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = homeOverlay;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOverlay", "ns-l7");
        Function0 fn = this.this$0.getOnStartWork();
        if (fn != null) {
            fn.invoke();
        }
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
