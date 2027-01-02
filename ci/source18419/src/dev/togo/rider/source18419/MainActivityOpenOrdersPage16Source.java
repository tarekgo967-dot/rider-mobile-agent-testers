package dev.togo.rider.source18419;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.nav.NavDestination;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openOrders$page$1$6 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenOrdersPage16Source extends Lambda implements Function1 {
    public final MainActivity this$0;
    public final OrdersPage $it;

    protected MainActivityOpenOrdersPage16Source(MainActivity this$0, OrdersPage it) {
        super(1);
        this.this$0 = this$0;
        this.$it = it;
    }

    public final void invoke(String id) {
        List list;
        Object obj;
        List stationsFor;
        HomeOverlay homeOverlay;
        HomeOverlay homeOverlay2;
        Intrinsics.checkNotNullParameter(id, "id");
        list = MainActivity.access$getStopOrders$p(this.this$0);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((OrdersPage.Order) obj).getId(), id)) {
                    break;
                }
            }
        }
        OrdersPage.Order order = (OrdersPage.Order) obj;
        Double lat = order != null ? order.getLat() : null;
        Double lng = order != null ? order.getLng() : null;
        Log.i("RiderOfflineMap", "order-map id=" + id + " has_position=" + ((lat == null || lng == null) ? false : true));
        if (lat == null || lng == null) {
            Toast.makeText(this.this$0, "الموقع غير محدد. تواصل مع الإدارة قبل التوجّه.", 1).show();
            return;
        }
        MainActivity mainActivity = this.this$0;
        double doubleValue = lat.doubleValue();
        double doubleValue2 = lng.doubleValue();
        stationsFor = MainActivity.access$stationsFor(this.this$0, id, lat.doubleValue(), lng.doubleValue());
        MainActivity.access$setCurrentDestination$p(mainActivity, new NavDestination(doubleValue, doubleValue2, stationsFor, "order", id, null, 32, null));
        MainActivity.access$setCurrentOrderId$p(this.this$0, id);
        homeOverlay = MainActivity.access$getHome$p(this.this$0);
        if (homeOverlay != null) {
            homeOverlay.setStartNavVisible(true);
        }
        this.$it.close();
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            clean = "العميل";
        }
        homeOverlay2 = MainActivity.access$getHome$p(this.this$0);
        if (homeOverlay2 != null) {
            HomeOverlay.toast$default(homeOverlay2, "وجهتك: " + clean, null, null, 6, null);
        }
        Log.i("RiderOfflineMap", "order-map toast text=وجهتك: " + clean);
        Log.i("RiderOfflineMap", "order-map destination id=" + id + " lat=" + lat + " lng=" + lng);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
