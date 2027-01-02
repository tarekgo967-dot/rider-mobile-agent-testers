package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$13 extends Lambda implements Function0 {

    public final HomeOverlay $homeOverlay;
    public final MainActivity this$0;

    public MainActivity$startMap$13(HomeOverlay homeOverlay, MainActivity this_0) {
        super(0);
        this.$homeOverlay = homeOverlay;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        if (this.this$0.consumeOutsideClose("orders")) {
            return Unit.INSTANCE;
        }
        if (!this.$homeOverlay.isOrdersPeekOpen()) {
            Log.i("RiderOfflineMap", "pill-open sheet-folded="
                    + this.$homeOverlay.foldSheet());
            MainActivity.access$closeOtherPopovers(this.this$0,
                    "orders");
        }
        MainActivity.access$toggleOrdersPeek(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
