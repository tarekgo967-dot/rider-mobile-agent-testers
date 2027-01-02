package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.Unit;

/** 18473: نقل MainActivity$confirmDelivery$2 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityConfirmDelivery2Source extends Lambda implements Function0 {
    public final String $orderId;
    public final MainActivity this$0;
    public final OrdersPage.Order $order;
    public final Long $due;
    public final Long $version;

    protected MainActivityConfirmDelivery2Source(String orderId, MainActivity this_0, OrdersPage.Order order, Long due, Long version) {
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
}
