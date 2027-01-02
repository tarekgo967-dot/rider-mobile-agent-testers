package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openOrders$page$1$10 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenOrdersPage110Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityOpenOrdersPage110Source(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(OrdersPage.Order order) {
        Intrinsics.checkNotNullParameter(order, "order");
        MainActivity.access$confirmWarehouseReceive(this.this$0, order);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((OrdersPage.Order) a0);
        return Unit.INSTANCE;
    }
}
