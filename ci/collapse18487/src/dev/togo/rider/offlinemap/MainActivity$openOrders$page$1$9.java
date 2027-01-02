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
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openOrders$page$1$9 extends Lambda implements Function1 {

    public final MainActivity this$0;
    public final OrdersPage $it;

    public MainActivity$openOrders$page$1$9(MainActivity this$0, OrdersPage it) {
        super(1);
        this.this$0 = this$0;
        this.$it = it;
    }

    public final void invoke(int i) {
        OrdersPage.Filter filter;
        List pageOrders;
        OrdersPage.Filter filter2;
        Calendar calendar;
        Map deliveryCounts;
        List list;
        String str;
        List list2;
        int i2;
        MainActivity.access$setOrdersPageIndex$p(this.this$0, i);
        Log.i("RiderOfflineMap", "orders-page=" + (i + 1));
        MainActivity mainActivity = this.this$0;
        filter = MainActivity.access$getOrdersFilter$p(mainActivity);
        pageOrders = MainActivity.access$pageOrders(mainActivity, filter);
        filter2 = MainActivity.access$getOrdersFilter$p(this.this$0);
        calendar = MainActivity.access$getOrdersDate$p(this.this$0);
        deliveryCounts = MainActivity.access$deliveryCounts(this.this$0);
        list = MainActivity.access$getDeliveryLog$p(this.this$0);
        str = MainActivity.access$getOrdersError$p(this.this$0);
        list2 = MainActivity.access$getOrdersAdmin$p(this.this$0);
        i2 = MainActivity.access$getOrdersPageIndex$p(this.this$0);
        OrdersPage.render$default(this.$it, pageOrders, filter2, "", calendar, deliveryCounts, str, list2, i2, null, null, null, list, 1792, null);
    }

    @Override
    public Object invoke(Object a0) {
        invoke(((Integer) a0).intValue());
        return Unit.INSTANCE;
    }
}
