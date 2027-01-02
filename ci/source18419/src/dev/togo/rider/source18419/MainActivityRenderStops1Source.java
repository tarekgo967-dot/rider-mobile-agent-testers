package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.OrdersPage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$renderStops$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityRenderStops1Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityRenderStops1Source(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String id) {
        List stopOrders = MainActivity.access$getStopOrders$p(this.this$0);
        boolean seen = false;
        for (int i = 0; i < stopOrders.size(); i++) {
            OrdersPage.Order order = (OrdersPage.Order) stopOrders.get(i);
            if (!order.getDone() && order.getLat() != null
                    && order.getLng() != null) {
                if (id.equals(order.getId())) {
                    if (!seen) {
                        Nav053.log("station tap first/done no-op like 498 pickStop");
                        return;
                    }
                    MainActivity.access$pickStopFromPeek(this.this$0, id);
                    return;
                }
                seen = true;
            }
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
