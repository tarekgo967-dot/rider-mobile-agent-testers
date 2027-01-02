import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/** اختبار وحدات 18459: عنقود C5 SupportPage وحده. قيم ذهبية
 * من smali tree158؛ ما يحتاج Android حي (رسم الصفحة) توقيعاته
 * هنا وبوابة Revyl للحي ومقارنة لقطات قبل/بعد. */
public class Units18459Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static Object unsafe(Class<?> cls) throws Exception {
        Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return ((sun.misc.Unsafe) f.get(null)).allocateInstance(cls);
    }
    static void setField(Object o, Class<?> cls, String name,
            Object value) throws Exception {
        Field f = cls.getDeclaredField(name);
        f.setAccessible(true);
        f.set(o, value);
    }
    static Object getField(Object o, Class<?> cls, String name)
            throws Exception {
        Field f = cls.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(o);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلاف
        ok(SupportPage.class.getSuperclass() == android.widget.FrameLayout.class,
           "SupportPage wrapper");
        ok(dev.togo.rider.offlinemap.SupportPage.class.getSuperclass()
                == android.widget.FrameLayout.class, "source superclass");
        ok(Modifier.isFinal(SupportPage.class.getModifiers()),
           "SupportPage final");
        ok(SupportPage.class.getConstructor(android.content.Context.class)
                != null, "SupportPage ctor sig");

        // توقيعات عامة كما في smali
        Class<?> c = dev.togo.rider.offlinemap.SupportPage.class;
        ok(c.getMethod("open").getReturnType() == void.class, "open sig");
        ok(c.getMethod("close").getReturnType() == void.class, "close sig");
        ok(c.getMethod("isPageOpen").getReturnType() == boolean.class,
           "isPageOpen sig");
        ok(c.getMethod("setState", org.json.JSONObject.class) != null,
           "setState sig");
        ok(c.getMethod("setStateFailed") != null, "setStateFailed sig");
        ok(c.getMethod("setPicked", String.class) != null, "setPicked sig");
        ok(c.getMethod("setOrders", java.util.List.class) != null,
           "setOrders sig");
        ok(c.getMethod("getOrders").getReturnType() == java.util.List.class,
           "getOrders sig");
        ok(c.getMethod("getOnBack").getReturnType()
                == kotlin.jvm.functions.Function0.class, "getOnBack sig");
        ok(c.getMethod("setOnBack", kotlin.jvm.functions.Function0.class)
                != null, "setOnBack sig");
        ok(c.getMethod("getOnPick").getReturnType()
                == kotlin.jvm.functions.Function1.class, "getOnPick sig");
        ok(c.getMethod("setOnPick", kotlin.jvm.functions.Function1.class)
                != null, "setOnPick sig");
        ok(c.getMethod("getOnOpenOrders").getReturnType()
                == kotlin.jvm.functions.Function0.class,
           "getOnOpenOrders sig");
        ok(c.getMethod("setOnOpenOrders",
                kotlin.jvm.functions.Function0.class) != null,
           "setOnOpenOrders sig");
        ok(c.getMethod("getOnDecide").getReturnType()
                == kotlin.jvm.functions.Function4.class, "getOnDecide sig");
        ok(c.getMethod("setOnDecide", kotlin.jvm.functions.Function4.class)
                != null, "setOnDecide sig");
        ok(c.getMethod("getOnAskAdjust").getReturnType()
                == kotlin.jvm.functions.Function1.class,
           "getOnAskAdjust sig");
        ok(c.getMethod("setOnAskAdjust",
                kotlin.jvm.functions.Function1.class) != null,
           "setOnAskAdjust sig");

        // حقول كما في smali (أسماء وأنواع وخصوصية)
        String[][] fields = {
            {"column", "android.widget.LinearLayout"},
            {"decision", "java.lang.String"},
            {"decisions", "java.util.Map"},
            {"list", "android.widget.LinearLayout"},
            {"logTag", "java.lang.String"},
            {"onAskAdjust", "kotlin.jvm.functions.Function1"},
            {"onBack", "kotlin.jvm.functions.Function0"},
            {"onDecide", "kotlin.jvm.functions.Function4"},
            {"onOpenOrders", "kotlin.jvm.functions.Function0"},
            {"onPick", "kotlin.jvm.functions.Function1"},
            {"open", "boolean"},
            {"orders", "java.util.List"},
            {"pickedId", "java.lang.String"},
            {"stateError", "boolean"},
            {"terms", "int"},
        };
        for (String[] fd : fields) {
            Field f = c.getDeclaredField(fd[0]);
            ok(f.getType().getName().equals(fd[1]), "field type " + fd[0]);
            ok(Modifier.isPrivate(f.getModifiers()), "field private " + fd[0]);
        }
        ok(Modifier.isFinal(c.getDeclaredField("column").getModifiers()),
           "column final");
        ok(Modifier.isFinal(c.getDeclaredField("list").getModifiers()),
           "list final");
        ok(Modifier.isFinal(c.getDeclaredField("logTag").getModifiers()),
           "logTag final");

        // سلوك بلا Android حي: صفحة مقفولة لا ترسم
        dev.togo.rider.offlinemap.SupportPage page =
                (dev.togo.rider.offlinemap.SupportPage) unsafe(dev.togo.rider.offlinemap.SupportPage.class);
        setField(page, c, "logTag", "RiderSupport");
        setField(page, c, "orders", Collections.emptyList());
        setField(page, c, "decisions", Collections.emptyMap());
        ok(!page.isPageOpen(), "closed by default");
        page.setPicked("ord-1");
        eq(getField(page, c, "pickedId"), "ord-1", "setPicked stores");
        page.setPicked(null);
        eq(getField(page, c, "pickedId"), null, "setPicked null");
        page.setOrders(Arrays.asList());
        eq(page.getOrders().size(), 0, "setOrders closed no render");
        page.setStateFailed();
        ok((Boolean) getField(page, c, "stateError"),
           "setStateFailed sets flag");
        try {
            page.setOrders(null);
            ok(false, "setOrders null throws");
        } catch (NullPointerException e) {
            ok(true, "setOrders null throws");
        }

        // callbacks ذهابًا وإيابًا
        kotlin.jvm.functions.Function0 back =
                new kotlin.jvm.functions.Function0() {
                    public Object invoke() { return kotlin.Unit.INSTANCE; }
                };
        page.setOnBack(back);
        ok(page.getOnBack() == back, "onBack roundtrip");
        kotlin.jvm.functions.Function1 pick =
                new kotlin.jvm.functions.Function1() {
                    public Object invoke(Object a) {
                        return kotlin.Unit.INSTANCE;
                    }
                };
        page.setOnPick(pick);
        ok(page.getOnPick() == pick, "onPick roundtrip");
        page.setOnOpenOrders(back);
        ok(page.getOnOpenOrders() == back, "onOpenOrders roundtrip");
        kotlin.jvm.functions.Function4 decide =
                new kotlin.jvm.functions.Function4() {
                    public Object invoke(Object a, Object b, Object d,
                            Object e) { return kotlin.Unit.INSTANCE; }
                };
        page.setOnDecide(decide);
        ok(page.getOnDecide() == decide, "onDecide roundtrip");
        page.setOnAskAdjust(pick);
        ok(page.getOnAskAdjust() == pick, "onAskAdjust roundtrip");

        // cairoShort ذهبي من smali
        Method cairo = c.getDeclaredMethod("cairoShort", String.class);
        cairo.setAccessible(true);
        eq(cairo.invoke(page, (Object) null), "غير معروف", "cairo null");
        eq(cairo.invoke(page, "  "), "غير معروف", "cairo blank");
        eq(cairo.invoke(page, "2027-01-02 03:04"), "02/01/2027, 03:04",
           "cairo plain");
        eq(cairo.invoke(page, "2027-01-02T03:04:05"), "02/01/2027, 03:04",
           "cairo iso");
        eq(cairo.invoke(page, "مش تاريخ"), "مش تاريخ", "cairo fallback raw");

        // setState: قرارات غير معكوسة فقط + terms عدّ فقط
        org.json.JSONObject state = new org.json.JSONObject(
            "{\"decisions\":["
            + "{\"order_id\":\"a1\",\"kind\":\"cancel\","
            + "\"recorded_at\":\"2027-01-02 03:04\",\"reversed_at\":null},"
            + "{\"order_id\":\"a2\",\"kind\":\"postpone\","
            + "\"recorded_at\":\"2027-01-02 03:04\","
            + "\"reversed_at\":\"2027-01-02\"},"
            + "{\"order_id\":\"  \",\"kind\":\"cancel\","
            + "\"recorded_at\":\"\",\"reversed_at\":null}],"
            + "\"order_terms\":[{},{}]}");
        page.setState(state);
        Map decisions = (Map) getField(page, c, "decisions");
        eq(decisions.size(), 1, "setState decisions filtered");
        eq(decisions.get("a1"), "cancel · 02/01/2027, 03:04",
           "setState decision text");
        eq(getField(page, c, "terms"), 2, "setState terms count");
        page.setState(null);
        eq(((Map) getField(page, c, "decisions")).size(), 0,
           "setState null decisions empty");
        eq(getField(page, c, "terms"), 0, "setState null terms zero");

        System.out.println("Units18459Test OK " + n + " checks");
    }
}
