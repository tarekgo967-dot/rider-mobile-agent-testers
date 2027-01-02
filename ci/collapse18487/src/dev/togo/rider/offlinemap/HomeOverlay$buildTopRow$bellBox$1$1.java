package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$buildTopRow$bellBox$1$1 extends Lambda implements Function0 {

    public final HomeOverlay this$0;

    public HomeOverlay$buildTopRow$bellBox$1$1(HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = homeOverlay;
    }

    @Override
    public final Object invoke() {
        Function0 fn = this.this$0.getOnBellClick();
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
