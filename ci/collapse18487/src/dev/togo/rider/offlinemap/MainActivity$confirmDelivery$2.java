package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$confirmDelivery$2 extends Lambda implements Function0 {

    public final String $orderId;
    public final MainActivity this$0;
    public final OrdersPage.Order $order;
    public final Long $due;
    public final Long $version;

    public MainActivity$confirmDelivery$2(String orderId, MainActivity this_0, OrdersPage.Order order, Long due, Long version) {
        super(0);
        this.$orderId = orderId;
        this.this$0 = this_0;
        this.$order = order;
        this.$due = due;
        this.$version = version;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "deliver kind-ask=ok kind=return_pickup id=" + this.$orderId);
        MainActivity.access$showInvoice(this.this$0, this.$order,
                this.$version.longValue(), this.$due.longValue(), true, false);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
