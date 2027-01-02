package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NewOrderAlert;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$15 extends Lambda implements Function1 {

    public final HomeOverlay $homeOverlay;
    public final MainActivity this$0;

    public MainActivity$startMap$15(MainActivity this_0, HomeOverlay homeOverlay) {
        super(1);
        this.this$0 = this_0;
        this.$homeOverlay = homeOverlay;
    }

    public final void invoke(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Log.i("RiderOfflineMap", "peek-row id=" + id);
        NewOrderAlert newOrderAlert =
                MainActivity.access$getNewOrderAlert$p(this.this$0);
        if (newOrderAlert != null) {
            newOrderAlert.stop("order-open");
        }
        MainActivity.access$setCurrentOrderId$p(this.this$0, id);
        this.$homeOverlay.closeOrdersPeek("row-open");
        MainActivity.access$renderMapSheet(this.this$0);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
