import dev.togo.rider.offlinemap.nav.ControlKind;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/** اختبار وحدات 18463: NavOverlay Views الداخلية الأربعة
 * (بانر/حبة/أزرار تحكم/دبابيس وسهم، واجهة ملاحة من الممنوعات
 * شكلًا وأداءً). قيم ذهبية من smali tree162؛ الرسم الحي بوابة
 * Revyl بمقارنة لقطات قبل/بعد. الكلاسات تعتمد على أندرويد
 * فتُفحص بالانعكاس وUnsafe من غير تشغيل كونستركتور View. */
public class Units18463Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static Object alloc(Class<?> c) throws Exception {
        Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return ((sun.misc.Unsafe) f.get(null)).allocateInstance(c);
    }
    static void set(Object o, String field, Object v) throws Exception {
        Field f = o.getClass().getDeclaredField(field);
        f.setAccessible(true); f.set(o, v);
    }
    static void setF(Object o, String field, float v) throws Exception {
        Field f = o.getClass().getDeclaredField(field);
        f.setAccessible(true); f.setFloat(o, v);
    }
    static void setB(Object o, String field, boolean v) throws Exception {
        Field f = o.getClass().getDeclaredField(field);
        f.setAccessible(true); f.setBoolean(o, v);
    }
    static Object call(Object o, String m, Class<?>[] sig, Object... args)
            throws Exception {
        Method mm = o.getClass().getDeclaredMethod(m, sig);
        mm.setAccessible(true);
        return mm.invoke(o, args);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات والسوبركلاس
        ok(NavOverlay.BannerView.class.getSuperclass()
                == android.view.View.class, "banner wrapper");
        ok(NavOverlay.PillView.class.getSuperclass()
                == android.view.View.class, "pill wrapper");
        ok(NavOverlay.ControlView.class.getSuperclass()
                == android.view.View.class, "control wrapper");
        ok(NavOverlay.MarkersView.class.getSuperclass()
                == android.view.View.class, "markers wrapper");
        for (Class<?> c : new Class<?>[]{dev.togo.rider.offlinemap.nav.NavOverlay.BannerView.class,
                dev.togo.rider.offlinemap.nav.NavOverlay.PillView.class,
                dev.togo.rider.offlinemap.nav.NavOverlay.ControlView.class,
                dev.togo.rider.offlinemap.nav.NavOverlay.MarkersView.class}) {
            ok(c.getSuperclass() == android.view.View.class,
               c.getSimpleName() + " superclass");
            ok(c.getDeclaredConstructor(NavOverlay.class,
                    android.content.Context.class) != null,
               c.getSimpleName() + " ctor");
            Field t0 = c.getDeclaredField("this$0");
            ok(t0.getType() == NavOverlay.class
                    && Modifier.isFinal(t0.getModifiers()),
               c.getSimpleName() + " this$0");
        }

        // توقيعات BannerView كما في smali
        Class<?> b = dev.togo.rider.offlinemap.nav.NavOverlay.BannerView.class;
        ok(b.getMethod("apply", NavState.class) != null, "banner apply");
        ok(b.getMethod("currentDistance").getReturnType() == String.class,
           "currentDistance");
        ok(b.getMethod("currentInstruction").getReturnType()
                == String.class, "currentInstruction");
        ok(b.getMethod("heightFor", int.class, float.class)
                .getReturnType() == int.class, "heightFor");
        ok(b.getMethod("getTf").getReturnType()
                == android.graphics.Typeface.class, "banner getTf");
        ok(b.getMethod("setTf", android.graphics.Typeface.class) != null,
           "banner setTf");
        ok(b.getMethod("getOnClose").getReturnType() == Function0.class,
           "banner getOnClose");
        ok(b.getMethod("setOnClose", Function0.class) != null,
           "banner setOnClose");
        ok(b.getDeclaredMethod("wrap", String.class, float.class)
                .getReturnType() == List.class, "wrap");
        ok(b.getDeclaredMethod("wrapWith", android.graphics.Paint.class,
                String.class, float.class).getReturnType() == List.class,
           "wrapWith");
        for (String f : new String[]{"arrived", "bg", "closeDisc",
                "closeRect", "disc", "distance", "iconTile",
                "instruction", "onClose", "step", "stroke", "text",
                "tf"}) {
            ok(b.getDeclaredField(f) != null, "banner field " + f);
        }
        Object banner = alloc(b);
        set(banner, "distance", "300 m");
        set(banner, "instruction", "x");
        eq(call(banner, "currentDistance", new Class<?>[0]), "300 m",
           "banner distance value");
        eq(call(banner, "currentInstruction", new Class<?>[0]), "x",
           "banner instruction value");

        // توقيعات PillView + قيم ذهبية للمقاسات
        Class<?> p = dev.togo.rider.offlinemap.nav.NavOverlay.PillView.class;
        ok(p.getMethod("getIconStep").getReturnType()
                == RouteStepView.class, "getIconStep");
        ok(p.getMethod("setIconStep", RouteStepView.class) != null,
           "setIconStep");
        ok(p.getMethod("getNavy").getReturnType() == boolean.class,
           "getNavy");
        ok(p.getMethod("getWarn").getReturnType() == boolean.class,
           "getWarn");
        ok(p.getMethod("getText").getReturnType() == String.class,
           "pill getText");
        Object pill = alloc(p);
        Class<?>[] ff = new Class<?>[]{float.class};
        ok((Float) call(pill, "iconSize", ff, 2.0f) == 48.0f, "iconSize");
        ok((Float) call(pill, "heightDp", new Class<?>[0]) == 34.0f,
           "heightDp plain");
        ok((Float) call(pill, "textSize", ff, 2.0f) == 30.0f,
           "textSize plain");
        ok((Float) call(pill, "startPad", ff, 2.0f) == 36.0f,
           "startPad plain");
        ok((Float) call(pill, "endPad", ff, 2.0f) == 36.0f,
           "endPad plain");
        setB(pill, "warn", true);
        ok((Float) call(pill, "heightDp", new Class<?>[0]) == 22.0f,
           "heightDp warn");
        ok((Float) call(pill, "textSize", ff, 2.0f) == 26.0f,
           "textSize warn");
        setB(pill, "warn", false);
        setB(pill, "navy", true);
        // NavStyle compact=true افتراضيًا: altPill 28/13/12/8
        ok((Float) call(pill, "heightDp", new Class<?>[0]) == 28.0f,
           "heightDp navy");
        ok((Float) call(pill, "textSize", ff, 2.0f) == 26.0f,
           "textSize navy");
        ok((Float) call(pill, "startPad", ff, 2.0f) == 24.0f,
           "startPad navy");
        ok((Float) call(pill, "endPad", ff, 2.0f) == 16.0f,
           "endPad navy");

        // توقيعات ControlView + ControlKind
        Class<?> c = dev.togo.rider.offlinemap.nav.NavOverlay.ControlView.class;
        ok(c.getMethod("getKind").getReturnType() == ControlKind.class,
           "getKind");
        ok(c.getMethod("setKind", ControlKind.class) != null, "setKind");
        ok(c.getMethod("getMuted").getReturnType() == boolean.class,
           "getMuted");
        ok(c.getMethod("getActive").getReturnType() == boolean.class,
           "getActive");
        ok(c.getMethod("getText").getReturnType() == String.class,
           "control getText");
        ok(c.getMethod("performClick").getReturnType() == boolean.class,
           "performClick");
        for (String m : new String[]{"drawCompass", "drawFollow",
                "drawOverview", "drawRecenter", "drawSpeaker"}) {
            ok(c.getDeclaredMethod(m, android.graphics.Canvas.class,
                    float.class, float.class, float.class, float.class)
                    != null, m);
        }
        ok(c.getDeclaredMethod("drawIcon", android.graphics.Canvas.class,
                int.class, float.class, float.class, float.class,
                float.class, int.class) != null, "drawIcon");
        ok(c.getDeclaredMethod("drawSpeed", android.graphics.Canvas.class,
                float.class, float.class, float.class, float.class)
                != null, "drawSpeed");
        for (String f : new String[]{"ICON_DP", "active", "bg",
                "bgDrawable101", "downId101", "fg", "iconCache101",
                "iconCacheRes101", "kind", "muted", "onTap", "ring",
                "text", "tf"}) {
            ok(c.getDeclaredField(f) != null, "control field " + f);
        }
        eq(ControlKind.values().length, 5, "ControlKind count");
        ok(ControlKind.MUTE.ordinal() == 0
                && ControlKind.SPEED.ordinal() == 1
                && ControlKind.FOLLOW.ordinal() == 2
                && ControlKind.OVERVIEW.ordinal() == 3
                && ControlKind.RECENTER.ordinal() == 4,
           "ControlKind order");
        ok(Modifier.isPublic(ControlKind.class.getModifiers()),
           "ControlKind public 18463");
        Object control = alloc(c);
        set(control, "kind", ControlKind.SPEED);
        set(control, "text", "42");
        ok(call(control, "getKind", new Class<?>[0])
                == ControlKind.SPEED, "kind value");
        eq(call(control, "speedValue", new Class<?>[0]), 42,
           "speedValue 42");
        set(control, "text", "abc");
        eq(call(control, "speedValue", new Class<?>[0]), 0,
           "speedValue abc");
        set(control, "text", "-5");
        eq(call(control, "speedValue", new Class<?>[0]), -5,
           "speedValue -5");

        // توقيعات MarkersView + قيم ذهبية
        Class<?> mk = dev.togo.rider.offlinemap.nav.NavOverlay.MarkersView.class;
        ok(mk.getMethod("apply", NavState.class) != null, "markers apply");
        ok(mk.getMethod("getProject").getReturnType() == Function2.class,
           "getProject");
        ok(mk.getMethod("setProject", Function2.class) != null,
           "setProject");
        ok(mk.getMethod("screenPoints").getReturnType() == List.class,
           "screenPoints");
        for (String f : new String[]{"border", "fill", "number",
                "project", "state"}) {
            ok(mk.getDeclaredField(f) != null, "markers field " + f);
        }
        Object markers = alloc(mk);
        // project null -> قائمة فارغة قبل لمس الموارد
        List pts = (List) call(markers, "screenPoints", new Class<?>[0]);
        ok(pts != null && pts.isEmpty(), "screenPoints null project");
        android.graphics.PointF pt = (android.graphics.PointF)
                alloc(android.graphics.PointF.class);
        setF(pt, "x", 100.0f); setF(pt, "y", 200.0f);
        Method ax = mk.getDeclaredMethod("onDraw$ax",
                android.graphics.PointF.class, float.class, float.class);
        ax.setAccessible(true);
        Method ay = mk.getDeclaredMethod("onDraw$ay",
                android.graphics.PointF.class, float.class, float.class);
        ay.setAccessible(true);
        ok((Float) ax.invoke(null, pt, 2.0f, 24.0f) == 100.0f, "ax 24");
        ok((Float) ax.invoke(null, pt, 2.0f, 38.0f) == 128.0f, "ax 38");
        ok((Float) ax.invoke(null, pt, 2.0f, 10.0f) == 72.0f, "ax 10");
        ok((Float) ay.invoke(null, pt, 2.0f, 5.0f) == 162.0f, "ay 5");
        ok((Float) ay.invoke(null, pt, 2.0f, 40.0f) == 232.0f, "ay 40");
        ok((Float) ay.invoke(null, pt, 2.0f, 33.0f) == 218.0f, "ay 33");

        // ثوابت ألوان NavStyle المستعملة في العنقود
        ok(dev.togo.rider.offlinemap.nav.NavStyle.CLOSE_DISC == 536870911, "CLOSE_DISC");
        ok(dev.togo.rider.offlinemap.nav.NavStyle.INSTRUCTION_TEXT == -2761240,
           "INSTRUCTION_TEXT");
        ok(dev.togo.rider.offlinemap.nav.NavStyle.PILL_NAVY == -435215816, "PILL_NAVY");
        ok(dev.togo.rider.offlinemap.nav.NavStyle.STATUS_AMBER == -4959479, "STATUS_AMBER");
        ok(dev.togo.rider.offlinemap.nav.NavStyle.PILL_ICON_BG == 587202559, "PILL_ICON_BG");
        ok(dev.togo.rider.offlinemap.nav.NavStyle.MUTED_RED == -4645860, "MUTED_RED");

        System.out.println("Units18463Test OK " + n + " checks");
    }
}
