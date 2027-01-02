package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$loadOrders$2$9$2 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$loadOrders$2$9$2(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$setRefreshAsked$p(this.this$0, true);
        HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
        if (home != null) {
            home.setRefreshSpinning(true);
        }
        MainActivity.access$loadOrders(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
