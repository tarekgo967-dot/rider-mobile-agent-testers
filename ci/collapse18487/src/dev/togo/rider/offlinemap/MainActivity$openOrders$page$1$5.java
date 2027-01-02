package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NewOrderAlert;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openOrders$page$1$5 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$openOrders$page$1$5(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(String id) {
        NewOrderAlert newOrderAlert;
        Intrinsics.checkNotNullParameter(id, "id");
        Log.i("RiderOfflineMap", "orders-open id=" + id);
        newOrderAlert = MainActivity.access$getNewOrderAlert$p(this.this$0);
        if (newOrderAlert != null) {
            newOrderAlert.stop("order-open");
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
