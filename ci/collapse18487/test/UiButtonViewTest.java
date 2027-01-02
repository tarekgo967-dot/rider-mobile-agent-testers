import dev.togo.rider.source18419.UiButtonView;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * اختبار 18423 لنقل رسم Ui102.button إلى UiButtonView.
 * بناء الـView نفسه يحتاج أندرويد حقيقي (بوابة Revyl)، هنا نثبت
 * الثوابت المكافئة لsmali وحساب dp وتوقيع الدالة بالانعكاس.
 */
public class UiButtonViewTest {
    static int n = 0;
    static void eq(Object a, Object b, String name) {
        n++; if (a == null ? b != null : !a.equals(b))
            throw new AssertionError(name + ": " + a + " != " + b);
    }
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // ثوابت smali المحذوف حرفيًا
        eq(UiButtonView.GRAVITY_CENTER, 0x11, "gravity center 0x11");
        eq(UiButtonView.HORIZONTAL_PADDING_DP, 16, "padding dp16");
        eq(UiButtonView.BACKGROUND_SHAPE, 0, "shape rectangle 0");

        // Ui102.dp: (int)(value * density + 0.5f)
        eq(UiButtonView.dpPx(1.0f, 16), 16, "dp mdpi");
        eq(UiButtonView.dpPx(2.0f, 16), 32, "dp xhdpi");
        eq(UiButtonView.dpPx(2.625f, 16), 42, "dp pixel7 padding");
        eq(UiButtonView.dpPx(2.625f, 52), 137, "dp pixel7 minHeight 52");
        eq(UiButtonView.dpPx(2.625f, 12), 32, "dp pixel7 corner 12");
        eq(UiButtonView.dpPx(3.0f, 1), 3, "dp 1dp xxxhdpi");
        eq(UiButtonView.dpPx(0.75f, 16), 12, "dp ldpi");
        eq(UiButtonView.dpPx(2.625f, 0), 0, "dp zero");

        // توقيع button: نفس وسائط Ui102.button + Typeface أخير، ويرجع TextView
        Method m = UiButtonView.class.getMethod("button",
            android.content.Context.class, String.class,
            int.class, int.class, int.class, int.class, float.class,
            android.graphics.Typeface.class);
        ok(Modifier.isPublic(m.getModifiers()) && Modifier.isStatic(m.getModifiers()),
           "button public static");
        eq(m.getReturnType().getName(), "android.widget.TextView", "button returns TextView");

        System.out.println("UiButtonViewTest OK cases=" + n);
    }
}
