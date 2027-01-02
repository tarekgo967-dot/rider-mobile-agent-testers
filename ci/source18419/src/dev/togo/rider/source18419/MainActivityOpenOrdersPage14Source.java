package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/** 18472: نقل MainActivity$openOrders$page$1$4 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenOrdersPage14Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityOpenOrdersPage14Source(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(Calendar day) {
        String ordersDayKeyOf;
        Intrinsics.checkNotNullParameter(day, "day");
        MainActivity.access$setOrdersDate$p(this.this$0, day);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(day.get(1)), Integer.valueOf(day.get(2) + 1), Integer.valueOf(day.get(5))}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        MainActivity mainActivity = this.this$0;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        ordersDayKeyOf = MainActivity.access$ordersDayKeyOf(mainActivity, calendar);
        Log.i("RiderOfflineMap", "orders-date=" + format + " today=" + ordersDayKeyOf + " tz=" + TimeZone.getDefault().getID());
    }

    @Override
    public Object invoke(Object a0) {
        invoke((Calendar) a0);
        return Unit.INSTANCE;
    }
}
