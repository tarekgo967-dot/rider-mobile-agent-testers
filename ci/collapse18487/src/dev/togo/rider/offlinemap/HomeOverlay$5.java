package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MapSheet;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$5 extends Lambda implements Function0 {

    public final HomeOverlay this$0;

    public HomeOverlay$5(HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = homeOverlay;
    }

    @Override
    public final Object invoke() {
        if (!HomeOverlay.access$getSheet$p(this.this$0).isCollapsed()) {
            HomeOverlay.access$getPeek$p(this.this$0).close();
        }
        HomeOverlay.access$updateLocate(this.this$0);
        MapSheet sheet = HomeOverlay.access$getSheet$p(this.this$0);
        boolean collapsed = sheet.isCollapsed();
        int top = (int) (HomeOverlay.access$getSheet$p(this.this$0).getTop()
                + HomeOverlay.access$getSheet$p(this.this$0)
                        .getTranslationY());
        int offset = HomeOverlay.access$getSheet$p(this.this$0).foldOffset();
        Log.i("RiderOverlay", "sheet-fold collapsed=" + collapsed
                + " top=" + top + " offset=" + offset);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
