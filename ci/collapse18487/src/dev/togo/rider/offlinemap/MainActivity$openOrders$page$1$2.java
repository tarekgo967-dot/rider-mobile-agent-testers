package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openOrders$page$1$2 extends Lambda implements Function0 {

    public final MainActivity this$0;
    public final OrdersPage $it;

    public MainActivity$openOrders$page$1$2(MainActivity this$0, OrdersPage it) {
        super(0);
        this.this$0 = this$0;
        this.$it = it;
    }

    @Override
    public final Object invoke() {
        OrdersPage.Filter filter;
        List pageOrders;
        OrdersPage.Filter filter2;
        Calendar calendar;
        Map deliveryCounts;
        List list;
        String str;
        Log.i("RiderOfflineMap", "orders-refresh-tapped");
        MainActivity.access$loadOrders(this.this$0);
        MainActivity mainActivity = this.this$0;
        filter = MainActivity.access$getOrdersFilter$p(mainActivity);
        pageOrders = MainActivity.access$pageOrders(mainActivity, filter);
        filter2 = MainActivity.access$getOrdersFilter$p(this.this$0);
        calendar = MainActivity.access$getOrdersDate$p(this.this$0);
        deliveryCounts = MainActivity.access$deliveryCounts(this.this$0);
        list = MainActivity.access$getDeliveryLog$p(this.this$0);
        str = MainActivity.access$getOrdersError$p(this.this$0);
        OrdersPage.render$default(this.$it, pageOrders, filter2, "", calendar, deliveryCounts, str, null, 0, null, null, null, list, 1984, null);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
