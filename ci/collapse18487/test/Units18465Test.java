import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18465: داخليات Nt498 ال36 (إشعارات، من
 * الممنوعات شكلًا وأداءً). قيم ذهبية من smali tree164؛ السلوك
 * الحي (لوحة/شارة/تفاصيل) بوابة Revyl قبل/بعد. الرئيسي Nt498
 * stub هنا فلا تُشغَّل أجسام تعتمد حالته إلا المقارن والحقول. */
public class Units18465Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static Field field(Class<?> c, String name) throws Exception {
        while (c != null) {
            try { return c.getDeclaredField(name); }
            catch (NoSuchFieldException e) { c = c.getSuperclass(); }
        }
        throw new NoSuchFieldException(name);
    }
    static Object get(Object o, String name) throws Exception {
        Field f = field(o.getClass(), name); f.setAccessible(true);
        return f.get(o);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات ال36 كلها
        Object[][] wrap = {
            {Nt498$1.class, dev.togo.rider.offlinemap.Nt498$1.class},
            {Nt498$2.class, dev.togo.rider.offlinemap.Nt498$2.class},
            {Nt498$3.class, dev.togo.rider.offlinemap.Nt498$3.class},
            {Nt498$4.class, dev.togo.rider.offlinemap.Nt498$4.class},
            {Nt498$4$1.class, dev.togo.rider.offlinemap.Nt498$4$1.class},
            {Nt498$4$2.class, dev.togo.rider.offlinemap.Nt498$4$2.class},
            {Nt498$4$3.class, dev.togo.rider.offlinemap.Nt498$4$3.class},
            {Nt498$4$4.class, dev.togo.rider.offlinemap.Nt498$4$4.class},
            {Nt498$5.class, dev.togo.rider.offlinemap.Nt498$5.class},
            {Nt498$5$1.class, dev.togo.rider.offlinemap.Nt498$5$1.class},
            {Nt498$6.class, dev.togo.rider.offlinemap.Nt498$6.class},
            {Nt498$7.class, dev.togo.rider.offlinemap.Nt498$7.class},
            {Nt498$8.class, dev.togo.rider.offlinemap.Nt498$8.class},
            {Nt498$9.class, dev.togo.rider.offlinemap.Nt498$9.class},
            {Nt498$10.class, dev.togo.rider.offlinemap.Nt498$10.class},
            {Nt498$11.class, dev.togo.rider.offlinemap.Nt498$11.class},
            {Nt498$12.class, dev.togo.rider.offlinemap.Nt498$12.class},
            {Nt498$13.class, dev.togo.rider.offlinemap.Nt498$13.class},
            {Nt498$14.class, dev.togo.rider.offlinemap.Nt498$14.class},
            {Nt498$15.class, dev.togo.rider.offlinemap.Nt498$15.class},
            {Nt498$15$1.class, dev.togo.rider.offlinemap.Nt498$15$1.class},
            {Nt498$16.class, dev.togo.rider.offlinemap.Nt498$16.class},
            {Nt498$16$1.class, dev.togo.rider.offlinemap.Nt498$16$1.class},
            {Nt498$17.class, dev.togo.rider.offlinemap.Nt498$17.class},
            {Nt498$18.class, dev.togo.rider.offlinemap.Nt498$18.class},
            {Nt498$19.class, dev.togo.rider.offlinemap.Nt498$19.class},
            {Nt498$19$1.class, dev.togo.rider.offlinemap.Nt498$19$1.class},
            {Nt498$19$1$1.class, dev.togo.rider.offlinemap.Nt498$19$1$1.class},
            {Nt498$19$1$1$1.class, dev.togo.rider.offlinemap.Nt498$19$1$1$1.class},
            {Nt498$20.class, dev.togo.rider.offlinemap.Nt498$20.class},
            {Nt498$20$1.class, dev.togo.rider.offlinemap.Nt498$20$1.class},
            {Nt498$20$1$1.class, dev.togo.rider.offlinemap.Nt498$20$1$1.class},
            {Nt498$20$1$1$1.class, dev.togo.rider.offlinemap.Nt498$20$1$1$1.class},
            {Nt498$CapScroll.class, dev.togo.rider.offlinemap.Nt498$CapScroll.class},
            {Nt498$Group.class, dev.togo.rider.offlinemap.Nt498$Group.class},
        };
        eq(wrap.length, 35, "35 class wrappers + Cb interface");
        for (Object[] w : wrap) {
            ok(((Class<?>) w[0]).getSuperclass() == w[1],
               "superclass " + ((Class<?>) w[0]).getSimpleName());
        }
        ok(Nt498$Cb.class.isInterface(), "Cb interface");
        ok(Nt498CbSource.class.isAssignableFrom(Nt498$Cb.class),
           "Cb extends source");
        eq(Nt498$Cb.class.getMethod("run", boolean.class).getReturnType(),
           void.class, "Cb.run(Z)V");
        ok(Runnable.class.isAssignableFrom(Nt498$4.class), "$4 Runnable");
        ok(android.view.View.OnClickListener.class
                .isAssignableFrom(Nt498$11.class), "$11 click");
        ok(Nt498$Cb.class.isAssignableFrom(Nt498$7.class), "$7 Cb");
        ok(android.widget.ScrollView.class
                .isAssignableFrom(Nt498$CapScroll.class), "CapScroll ScrollView");
        ok(android.view.ViewOutlineProvider.class
                .isAssignableFrom(Nt498$8.class), "$8 outline");

        // كونستركتورات حرفية (ترتيب smali)
        ok(Nt498$5.class.getConstructor(String.class,
                NotificationCenter.Item.class, String.class,
                boolean.class, Nt498$Cb.class) != null, "$5 ctor order");
        ok(Nt498$7.class.getConstructor(List.class, String[].class,
                int.class, boolean.class, Nt498$Cb.class, int.class,
                boolean.class) != null, "$7 ctor order");
        ok(Nt498$4$2.class.getConstructor(Nt498$4.class, String.class)
                != null, "$4$2 ctor");
        ok(Nt498$5$1.class.getConstructor(Nt498$5.class, boolean.class)
                != null, "$5$1 ctor");
        ok(Nt498$CapScroll.class.getConstructor(android.content.Context.class)
                != null, "CapScroll ctor");
        ok(Nt498$Group.class.getConstructor() != null, "Group ctor");

        // حقول ملتقطة: أسماء وأنواع وfinal
        Object[][] fields = {
            {dev.togo.rider.offlinemap.Nt498$3.class, "val$id", String.class},
            {dev.togo.rider.offlinemap.Nt498$4$1.class, "this$0", Nt498$4.class},
            {dev.togo.rider.offlinemap.Nt498$4$2.class, "val$err", String.class},
            {dev.togo.rider.offlinemap.Nt498$5.class, "val$key", String.class},
            {dev.togo.rider.offlinemap.Nt498$5.class, "val$n", NotificationCenter.Item.class},
            {dev.togo.rider.offlinemap.Nt498$5.class, "val$ev", String.class},
            {dev.togo.rider.offlinemap.Nt498$5.class, "val$loud", boolean.class},
            {dev.togo.rider.offlinemap.Nt498$5.class, "val$done", Nt498$Cb.class},
            {dev.togo.rider.offlinemap.Nt498$5$1.class, "val$g", boolean.class},
            {dev.togo.rider.offlinemap.Nt498$7.class, "val$grp", List.class},
            {dev.togo.rider.offlinemap.Nt498$7.class, "val$evs", String[].class},
            {dev.togo.rider.offlinemap.Nt498$7.class, "val$mi", int.class},
            {dev.togo.rider.offlinemap.Nt498$7.class, "val$ei", int.class},
            {dev.togo.rider.offlinemap.Nt498$7.class, "val$okSoFar", boolean.class},
            {dev.togo.rider.offlinemap.Nt498$14.class, "val$box", NotificationPanel.class},
            {dev.togo.rider.offlinemap.Nt498$16.class, "val$okBtn", android.widget.TextView.class},
            {dev.togo.rider.offlinemap.Nt498$19$1$1$1.class, "this$2", Nt498$19$1$1.class},
            {dev.togo.rider.offlinemap.Nt498$20$1$1$1.class, "this$2", Nt498$20$1$1.class},
        };
        for (Object[] f : fields) {
            Field fld = field((Class<?>) f[0], (String) f[1]);
            eq(fld.getType(), f[2], "field type " + f[1]);
            ok(Modifier.isFinal(fld.getModifiers()), "field final " + f[1]);
        }
        // عيبا $15/$19 الأصليان: حقل معلن لا يُسند (لا final)
        ok(!Modifier.isFinal(field(dev.togo.rider.offlinemap.Nt498$15.class, "val$okBtn")
                .getModifiers()), "$15 dead val$okBtn non-final");
        ok(!Modifier.isFinal(field(dev.togo.rider.offlinemap.Nt498$19.class, "val$n")
                .getModifiers()), "$19 dead val$n non-final");
        eq(get(new Nt498$15(), "val$okBtn"), null, "$15 val$okBtn null");
        eq(get(new Nt498$19(), "val$n"), null, "$19 val$n null");

        // Group: all قائمة فارغة جديدة وn null
        Nt498$Group g = new Nt498$Group();
        ok(g.all != null && g.all.isEmpty(), "Group.all empty list");
        eq(g.n, null, "Group.n null");
        ok(Modifier.isPublic(field(dev.togo.rider.offlinemap.Nt498$Group.class, "all")
                .getModifiers()), "Group.all public (access raise)");

        // CapScroll: capPx public وonMeasure protected
        Field cap = field(dev.togo.rider.offlinemap.Nt498$CapScroll.class, "capPx");
        ok(Modifier.isPublic(cap.getModifiers()) && cap.getType() == int.class,
           "capPx public int");
        ok(Modifier.isProtected(dev.togo.rider.offlinemap.Nt498$CapScroll.class
                .getDeclaredMethod("onMeasure", int.class, int.class)
                .getModifiers()), "onMeasure protected");

        // حراس async-guard: run$orig موجودة بتوقيعاتها
        String[][] orig = {
            {"Nt498$3", "run$orig111"}, {"Nt498$14", "run$orig111"},
            {"Nt498$4$1", "run$orig111"}, {"Nt498$4$2", "run$orig111"},
            {"Nt498$4$4", "run$orig110"}, {"Nt498$5$1", "run$orig111"},
            {"Nt498$6", "run$orig111"},
        };
        for (String[] o : orig) {
            Class<?> c = Class.forName("dev.togo.rider.offlinemap." + o[0]);
            ok(c.getMethod(o[1]) != null, o[0] + "." + o[1]);
            ok(c.getMethod("run") != null, o[0] + ".run");
        }

        // مقارن $4$3: pend stub false للكل فالترتيب createdAt تنازلي
        NotificationCenter.Item a = new NotificationCenter.Item(
                "a", "k", "t", "b", "2027-01-02T10:00:00Z", null, null,
                null, null);
        NotificationCenter.Item b = new NotificationCenter.Item(
                "b", "k", "t", "b", "2027-01-02T09:00:00Z", null, null,
                null, null);
        NotificationCenter.Item cNull = new NotificationCenter.Item(
                "c", "k", "t", "b", "", null, null, null, null);
        Nt498$4$3 cmp = new Nt498$4$3(new Nt498$4());
        ok(cmp.compare(a, b) < 0, "compare newer first");
        ok(cmp.compare(b, a) > 0, "compare older last");
        eq(cmp.compare(a, a), 0, "compare equal");
        ok(cmp.compare(cNull, b) > 0, "compare empty createdAt");
        ok(cmp.compare(b, cNull) < 0, "compare vs empty createdAt");

        // $7 حقول ملتقطة بقيمها وترتيب الكونستركتور
        List grp = new ArrayList();
        String[] evs = {"opened", "read"};
        Nt498$Cb done = new Nt498$17(null);
        Nt498$7 seven = new Nt498$7(grp, evs, 3, true, done, 5, false);
        eq(get(seven, "val$grp"), grp, "$7 grp");
        eq(get(seven, "val$evs"), evs, "$7 evs");
        eq(get(seven, "val$mi"), 3, "$7 mi");
        eq(get(seven, "val$loud"), true, "$7 loud");
        eq(get(seven, "val$done"), done, "$7 done");
        eq(get(seven, "val$ei"), 5, "$7 ei");
        eq(get(seven, "val$okSoFar"), false, "$7 okSoFar");

        // $5 حقول ملتقطة
        Nt498$5 five = new Nt498$5("key1", a, "read", true, done);
        eq(get(five, "val$key"), "key1", "$5 key");
        eq(get(five, "val$n"), a, "$5 n");
        eq(get(five, "val$ev"), "read", "$5 ev");
        eq(get(five, "val$loud"), true, "$5 loud");
        eq(get(five, "val$done"), done, "$5 done");
        Nt498$5$1 five1 = new Nt498$5$1(five, true);
        eq(get(five1, "this$0"), five, "$5$1 this$0");
        eq(get(five1, "val$g"), true, "$5$1 g");

        // سلاسل this$: $20$1$1$1 -> this$2 -> this$1 -> this$0 -> val$n
        Nt498$20 twenty = new Nt498$20(a);
        Nt498$20$1 t1 = new Nt498$20$1(twenty);
        Nt498$20$1$1 t11 = new Nt498$20$1$1(t1);
        Nt498$20$1$1$1 t111 = new Nt498$20$1$1$1(t11);
        eq(get(t111, "this$2"), t11, "$20 chain this$2");
        eq(get(t11, "this$1"), t1, "$20 chain this$1");
        eq(get(t1, "this$0"), twenty, "$20 chain this$0");
        eq(get(twenty, "val$n"), a, "$20 val$n");

        System.out.println("Units18465Test OK " + n + " checks");
    }
}
