import dev.togo.rider.source18419.Ui102View;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * اختبار 18424 لنقل وحدة Ui102 إلى Ui102View.
 * بناء الـViews يحتاج أندرويد حقيقي (بوابة Revyl)، هنا نثبت أعلام
 * sheet ومقاساتها المكافئة لsmali وتوقيعات الدوال بالانعكاس.
 */
public class Ui102ViewTest {
    static int n = 0;
    static void eq(Object a, Object b, String name) {
        n++; if (a == null ? b != null : !a.equals(b))
            throw new AssertionError(name + ": " + a + " != " + b);
    }
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // وضع عادي (flags=0) كما في smali
        eq(Ui102View.padTopDp(0), 20, "padTop normal");
        eq(Ui102View.padBottomDp(0), 16, "padBottom normal");
        eq(Ui102View.cornerDp(0), 24, "corner normal");
        ok(Ui102View.titleSp(0) == 22f, "title sp normal");
        eq(Ui102View.titleColor(0), -0xeee7d9, "title color normal");
        ok(Ui102View.dimAmount(0) == 0.67f, "dim normal");
        ok(Ui102View.canceledOnTouchOutside(0), "touch outside normal");
        ok(!Ui102View.keepOpen(0), "keepOpen off");

        // وضع مضغوط FLAG_COMPACT=0x10
        eq(Ui102View.padTopDp(0x10), 18, "padTop compact");
        eq(Ui102View.padBottomDp(0x10), 22, "padBottom compact");
        eq(Ui102View.cornerDp(0x10), 20, "corner compact");
        ok(Ui102View.titleSp(0x10) == 18f, "title sp compact");
        eq(Ui102View.titleColor(0x10), -0x46e3e4, "title color compact");
        ok(Ui102View.dimAmount(0x10) == 0.8f, "dim compact");

        // أعلام مفردة ومجمعة
        ok(!Ui102View.canceledOnTouchOutside(0x2), "no touch outside flag");
        ok(Ui102View.keepOpen(0x4), "keepOpen flag");
        ok(Ui102View.keepOpen(0x17) && !Ui102View.canceledOnTouchOutside(0x17),
           "combined flags");
        eq(Ui102View.FLAG_ROW_BUTTONS, 0x1, "row flag");
        eq(Ui102View.FLAG_NO_SAVING_TEXT, 0x8, "saving flag");

        // توقيعات مكافئة لUi102 + Typeface أخير عند الحاجة
        Method sheet = Ui102View.class.getMethod("sheet",
            android.content.Context.class, String.class, android.view.View.class,
            String.class, android.content.DialogInterface.OnClickListener.class,
            String.class, android.content.DialogInterface.OnClickListener.class,
            int.class, int.class, android.graphics.Typeface.class);
        ok(Modifier.isPublic(sheet.getModifiers()) && Modifier.isStatic(sheet.getModifiers()),
           "sheet public static");
        eq(sheet.getReturnType().getName(), "android.app.Dialog", "sheet returns Dialog");
        eq(Ui102View.class.getMethod("tv", android.content.Context.class, String.class,
            float.class, int.class, boolean.class, android.graphics.Typeface.class)
            .getReturnType().getName(), "android.widget.TextView", "tv returns TextView");
        eq(Ui102View.class.getMethod("bg", android.content.Context.class, int.class, int.class)
            .getReturnType().getName(), "android.graphics.drawable.GradientDrawable",
           "bg returns GradientDrawable");
        eq(Ui102View.class.getMethod("bgStroke", android.content.Context.class,
            int.class, int.class, int.class, int.class).getReturnType().getName(),
           "android.graphics.drawable.GradientDrawable", "bgStroke returns GradientDrawable");
        eq(Ui102View.class.getMethod("dp", android.content.Context.class, int.class)
            .getReturnType(), int.class, "dp returns int");
        eq(Ui102View.class.getMethod("lp", int.class, int.class).getReturnType().getName(),
           "android.widget.LinearLayout$LayoutParams", "lp returns LayoutParams");

        System.out.println("Ui102ViewTest OK cases=" + n);
    }
}
