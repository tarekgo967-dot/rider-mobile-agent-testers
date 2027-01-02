import android.content.Context;
import android.view.View;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

/** اختبار وحدات 18444: عنقود الأوردرات (OrdersPage/OrderCard/OrdersPeek).
 * الكلاسات اللي تهيئتها بتعتمد على أندرويد بتتفحص بالانعكاس وUnsafe
 * من غير تشغيل كونستركتورات واجهة. */
public class Units18444Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
            name + " expected=" + b + " actual=" + a);
    }
    static sun.misc.Unsafe unsafe() throws Exception {
        Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return (sun.misc.Unsafe) f.get(null);
    }
    static Object alloc(Class<?> c) throws Exception {
        return unsafe().allocateInstance(c);
    }
    static Method priv(Class<?> c, String name, Class<?>... params)
            throws Exception {
        Method m = c.getDeclaredMethod(name, params);
        m.setAccessible(true);
        return m;
    }
    static OrdersPage.Order order(Long dueMinor, String pay) {
        return new OrdersPage.Order("id1", "عميل", "REF1", "زون", "عنوان",
            null, null, false, "delivery", null, null, null, null, null,
            null, null, null, "0100", dueMinor, pay, null, false, null, null);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("SECTION // ثوابت OrdersPeek");
        eq(dev.togo.rider.offlinemap.OrdersPeek.ARROW, "▼", "ARROW");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.ARROW_DP), Integer.valueOf(32), "ARROW_DP");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.CALL_BG), Integer.valueOf(-15368131), "CALL_BG");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.CALL_DP), Integer.valueOf(48), "CALL_DP");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.CALL_RADIUS_DP), Integer.valueOf(14), "CALL_RADIUS_DP");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.CARD), Integer.valueOf(-15656921), "CARD");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.GAP_DP), Integer.valueOf(12), "GAP_DP");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.MUTED), Integer.valueOf(-11840157), "MUTED");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.NUM_DP), Integer.valueOf(44), "NUM_DP");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.ORANGE), Integer.valueOf(-4046580), "ORANGE");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.ROW_BG), Integer.valueOf(-789258), "ROW_BG");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.ROW_RADIUS_DP), Integer.valueOf(18), "ROW_RADIUS_DP");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.OrdersPeek.TEXT), Integer.valueOf(-15656921), "TEXT");

        System.out.println("SECTION // وراثة وتوقيعات");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getSuperclass() == FrameLayout.class, "OrdersPageSource extends FrameLayout");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getSuperclass() == FrameLayout.class, "OrdersPeekSource extends FrameLayout");
        ok(OrdersPage.class.getSuperclass() == android.widget.FrameLayout.class, "OrdersPage wrapper");
        ok(OrdersPeek.class.getSuperclass() == android.widget.FrameLayout.class, "OrdersPeek wrapper");
        ok(OrderCard.class.getSuperclass() == java.lang.Object.class, "OrderCard wrapper");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getMethod("render$default", OrdersPage.class,
            List.class, OrdersPage.Filter.class, String.class, Calendar.class,
            java.util.Map.class, String.class, List.class, int.class, List.class,
            java.util.Map.class, java.util.Map.class, List.class, int.class,
            Object.class) != null, "render$default signature");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getDeclaredMethod("txt$default", OrdersPage.class,
            float.class, int.class, String.class, boolean.class, int.class,
            Object.class) != null, "txt$default signature");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getMethod("access$goToDay", OrdersPage.class,
            Calendar.class) != null, "access$goToDay");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getMethod("access$shiftDays", OrdersPage.class,
            Calendar.class, int.class) != null, "access$shiftDays");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getMethod("isPageOpen") != null, "isPageOpen");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getMethod("open") != null, "open");
        ok(dev.togo.rider.offlinemap.OrdersPage.class.getMethod("close") != null, "close");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getMethod("show$default", OrdersPeek.class,
            List.class, boolean.class, int.class, Object.class) != null, "show$default");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getMethod("toggle$default", OrdersPeek.class,
            List.class, boolean.class, int.class, Object.class) != null, "toggle$default");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getMethod("isTargetOpen") != null, "isTargetOpen");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getMethod("cardBottomPx") != null, "cardBottomPx");
        ok(dev.togo.rider.offlinemap.OrdersPeek.class.getMethod("isOutsideCard", float.class, float.class) != null, "isOutsideCard");
        ok(dev.togo.rider.offlinemap.OrderCard.class.getMethod("put", String.class, OrdersPage.Order.class) != null, "put");
        ok(dev.togo.rider.offlinemap.OrderCard.class.getMethod("show", Context.class, OrdersPage.Order.class) != null, "show");
        ok(dev.togo.rider.offlinemap.OrderCard.class.getMethod("showById", Context.class, String.class) != null, "showById");
        ok(dev.togo.rider.offlinemap.OrderCard.class.getMethod("showFirst", Context.class) != null, "showFirst");
        ok(dev.togo.rider.offlinemap.OrderCard.class.getMethod("setActivity", Context.class) != null, "setActivity");

        System.out.println("SECTION // Filter");
        eq(OrdersPage.Filter.ACTIVE.getLabel(), "المتبقي", "ACTIVE label");
        eq(OrdersPage.Filter.DONE.getLabel(), "سجل التسليم", "DONE label");
        eq(Integer.valueOf(OrdersPage.Filter.values().length), Integer.valueOf(2), "Filter count");

        System.out.println("SECTION // OrderCard fmtEgp/dueText");
        Method fmt = priv(dev.togo.rider.offlinemap.OrderCard.class, "fmtEgp", long.class);
        eq(fmt.invoke(null, 0L), "0 ج.م", "fmtEgp 0");
        eq(fmt.invoke(null, 12345L), "123.45 ج.م", "fmtEgp 12345");
        eq(fmt.invoke(null, 100000L), "1,000 ج.م", "fmtEgp 100000");
        eq(fmt.invoke(null, -250L), "-2.50 ج.م", "fmtEgp -250");
        Method due = priv(dev.togo.rider.offlinemap.OrderCard.class, "dueText", OrdersPage.Order.class);
        eq(due.invoke(null, order(null, "cash")), "المبلغ غير متحقق، حدّث الطلب", "dueText null");
        eq(due.invoke(null, order(0L, "prepaid_company")), "مدفوع مسبقًا", "dueText prepaid");
        eq(due.invoke(null, order(0L, "cash")), "لا يوجد مبلغ مطلوب من العميل", "dueText zero cash");
        eq(due.invoke(null, order(5000L, "cash")), "50 ج.م", "dueText cash");
        eq(due.invoke(null, order(-5000L, "cash")), "50 ج.م", "dueText negative abs");
        eq(due.invoke(null, order(5000L, "mixed_company")),
            "50 ج.م متبقي بعد دفع جزء للشركة", "dueText mixed");
        // put/showById map behaviour (no dialog: unknown id only logs)
        dev.togo.rider.offlinemap.OrderCard.put("id1", order(100L, "cash"));
        dev.togo.rider.offlinemap.OrderCard.put(null, order(100L, "cash"));
        Field mapF = dev.togo.rider.offlinemap.OrderCard.class.getDeclaredField("MAP");
        mapF.setAccessible(true);
        java.util.HashMap map = (java.util.HashMap) mapF.get(null);
        ok(map.containsKey("id1"), "MAP put");
        Field curF = dev.togo.rider.offlinemap.OrderCard.class.getDeclaredField("CURRENT");
        curF.setAccessible(true);
        eq(curF.get(null), "id1", "CURRENT first put");

        System.out.println("SECTION // OrdersPeek eta");
        Object peek = alloc(dev.togo.rider.offlinemap.OrdersPeek.class);
        Method eta = priv(dev.togo.rider.offlinemap.OrdersPeek.class, "eta", OrdersPeek.Row.class);
        eq(eta.invoke(peek, new OrdersPeek.Row("a", 1, "ن", "5 دقائق", "2 كم", null, false, Collections.emptyList(), false)),
            "5 دقائق · 2 كم", "eta both");
        eq(eta.invoke(peek, new OrdersPeek.Row("a", 1, "ن", "—", "2 كم", null, false, Collections.emptyList(), false)),
            "2 كم", "eta dash time");
        eq(eta.invoke(peek, new OrdersPeek.Row("a", 1, "ن", null, null, null, true, Collections.emptyList(), false)),
            "بدون موقع", "eta no location");
        eq(eta.invoke(peek, new OrdersPeek.Row("a", 1, "ن", null, null, null, false, Collections.emptyList(), false)),
            "", "eta empty");
        eq(eta.invoke(peek, new OrdersPeek.Row("a", 1, "ن", "  ", "3 كم", null, false, Collections.emptyList(), false)),
            "3 كم", "eta blank time");

        System.out.println("SECTION // OrdersPage dayKey/shiftDays/note");
        Object page = alloc(dev.togo.rider.offlinemap.OrdersPage.class);
        Method dayKey = priv(dev.togo.rider.offlinemap.OrdersPage.class, "dayKey", Calendar.class);
        Calendar cal = Calendar.getInstance();
        cal.set(2027, 0, 1, 12, 0, 0);
        eq(dayKey.invoke(page, cal), "2027-01-01", "dayKey");
        Method shift = priv(dev.togo.rider.offlinemap.OrdersPage.class, "shiftDays", Calendar.class, int.class);
        Calendar shifted = (Calendar) shift.invoke(page, cal, 7);
        eq(dayKey.invoke(page, shifted), "2027-01-08", "shiftDays +7");
        Calendar back = (Calendar) shift.invoke(page, cal, -7);
        eq(dayKey.invoke(page, back), "2026-12-25", "shiftDays -7");
        eq(dayKey.invoke(page, cal), "2027-01-01", "shiftDays does not mutate");
        Method note = priv(dev.togo.rider.offlinemap.OrdersPage.class, "note", OrdersPage.Order.class);
        ok(note.invoke(page, order(null, "cash")) != null, "note nonnull");

        System.out.println("UNITS18444 OK " + n);
    }
}
