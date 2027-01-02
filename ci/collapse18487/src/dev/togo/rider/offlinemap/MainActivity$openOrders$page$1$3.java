package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openOrders$page$1$3 extends Lambda implements Function1 {

    public final MainActivity this$0;
    public final OrdersPage $it;

    public MainActivity$openOrders$page$1$3(MainActivity this$0, OrdersPage it) {
        super(1);
        this.this$0 = this$0;
        this.$it = it;
    }

    public final void invoke(OrdersPage.Filter filter) {
        List pageOrders;
        Calendar calendar;
        Map deliveryCounts;
        List list;
        String str;
        Intrinsics.checkNotNullParameter(filter, "filter");
        MainActivity.access$setOrdersFilter$p(this.this$0, filter);
        Log.i("RiderOfflineMap", "orders-filter=" + filter.getLabel());
        pageOrders = MainActivity.access$pageOrders(this.this$0, filter);
        calendar = MainActivity.access$getOrdersDate$p(this.this$0);
        deliveryCounts = MainActivity.access$deliveryCounts(this.this$0);
        list = MainActivity.access$getDeliveryLog$p(this.this$0);
        str = MainActivity.access$getOrdersError$p(this.this$0);
        OrdersPage.render$default(this.$it, pageOrders, filter, "", calendar, deliveryCounts, str, null, 0, null, null, null, list, 1984, null);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((OrdersPage.Filter) a0);
        return Unit.INSTANCE;
    }
}
