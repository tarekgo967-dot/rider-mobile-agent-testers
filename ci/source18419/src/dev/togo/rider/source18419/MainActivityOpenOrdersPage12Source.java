package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openOrders$page$1$2 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenOrdersPage12Source extends Lambda implements Function0 {
    public final MainActivity this$0;
    public final OrdersPage $it;

    protected MainActivityOpenOrdersPage12Source(MainActivity this$0, OrdersPage it) {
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
}
