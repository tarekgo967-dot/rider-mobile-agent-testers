import dev.togo.rider.offlinemap.nav.ControlKind;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.nav.TurnIcon;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/** اختبار وحدات 18464: NavOverlay الرئيسي (واجهة ملاحة من
 * الممنوعات شكلًا وأداءً). قيم ذهبية من smali tree163؛ الرسم
 * والترتيب الحي بوابة Revyl بمقارنة لقطات قبل/بعد. الكلاس
 * يعتمد على أندرويد فيُفحص بالانعكاس وUnsafe من غير تشغيل
 * كونستركتور View. */
public class Units18464Test {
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
        Class<?> c = o.getClass();
        while (c != null) {
            try {
                Field f = c.getDeclaredField(field);
                f.setAccessible(true); f.set(o, v);
                return;
            } catch (NoSuchFieldException e) {
                c = c.getSuperclass();
            }
        }
        throw new NoSuchFieldException(field);
    }
    static void setF(Object o, String field, float v) throws Exception {
        Field f = o.getClass().getDeclaredField(field);
        f.setAccessible(true); f.setFloat(o, v);
    }
    static float getF(Object o, String field) throws Exception {
        Field f = o.getClass().getDeclaredField(field);
        f.setAccessible(true); return f.getFloat(o);
    }
    static Object call(Object o, String m, Class<?>[] sig, Object... args)
            throws Exception {
        Method mm = o.getClass().getDeclaredMethod(m, sig);
        mm.setAccessible(true);
        return mm.invoke(o, args);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلاف والسوبركلاس والكونستركتور
        ok(NavOverlay.class.getSuperclass() == android.widget.FrameLayout.class,
           "wrapper superclass");
        ok(dev.togo.rider.offlinemap.nav.NavOverlay.class.getSuperclass()
                == android.widget.FrameLayout.class, "source superclass");
        ok(Modifier.isFinal(NavOverlay.class.getModifiers()), "wrapper final");
        ok(NavOverlay.class.getConstructor(android.content.Context.class)
                != null, "wrapper ctor Context");
        ok(dev.togo.rider.offlinemap.nav.NavOverlay.class.getDeclaredConstructor(
                android.content.Context.class) != null, "source ctor");

        // الحقول كما في smali (أسماء وأنواع وfinal)
        String[][] fields = {
            {"altPill", "NavOverlay$PillView", "final"},
            {"altRow", "LinearLayout", "final"},
            {"banner", "NavOverlay$BannerView", "final"},
            {"bannerInsetPx", "int", ""},
            {"digitsFace", "Typeface", "final"},
            {"markers", "NavOverlay$MarkersView", "final"},
            {"mute", "NavOverlay$ControlView", "final"},
            {"onAlternative", "Function1", ""},
            {"onClose", "Function0", ""},
            {"onFollowMode", "Function1", ""},
            {"onMuteToggle", "Function0", ""},
            {"onRecenter", "Function0", ""},
            {"onVisible", "Function1", ""},
            {"overlayTypeface", "Typeface", ""},
            {"overview", "NavOverlay$ControlView", "final"},
            {"project", "Function2", ""},
            {"rotationAnimator", "ValueAnimator", ""},
            {"shownRotation", "float", ""},
            {"speed", "NavOverlay$ControlView", "final"},
            {"state", "NavState", ""},
            {"statusPill", "StatusStrip", "final"},
            {"streetPill", "TextView", ""},
            {"typeface", "Typeface", ""},
        };
        for (String[] f : fields) {
            Field fld = dev.togo.rider.offlinemap.nav.NavOverlay.class.getDeclaredField(f[0]);
            ok(fld.getType().getSimpleName().equals(f[1])
                    || fld.getType().getName().endsWith("$" + f[1])
                    || fld.getType().getName().endsWith("." + f[1]),
               "field " + f[0] + " type " + fld.getType());
            ok(Modifier.isPrivate(fld.getModifiers()),
               "field " + f[0] + " private");
            ok(Modifier.isFinal(fld.getModifiers()) == f[2].equals("final"),
               "field " + f[0] + " final=" + f[2]);
        }

        // توقيعات عامة كما في smali
        Class<?> c = dev.togo.rider.offlinemap.nav.NavOverlay.class;
        ok(c.getMethod("getBannerInsetPx").getReturnType() == int.class,
           "getBannerInsetPx");
        ok(c.getMethod("setBannerInsetPx", int.class) != null,
           "setBannerInsetPx");
        ok(c.getMethod("topBlockHeightPx").getReturnType() == int.class,
           "topBlockHeightPx");
        ok(c.getMethod("bannerVisibleForTest").getReturnType()
                == boolean.class, "bannerVisibleForTest");
        ok(c.getMethod("bannerViewForTest").getReturnType()
                == android.view.View.class, "bannerViewForTest");
        ok(c.getMethod("showStatus", String.class) != null, "showStatus");
        ok(c.getMethod("hasRouteForTest").getReturnType() == boolean.class,
           "hasRouteForTest");
        ok(c.getMethod("distanceDigitsFace").getReturnType()
                == android.graphics.Typeface.class, "distanceDigitsFace");
        ok(c.getMethod("distanceTextSizePx").getReturnType() == float.class,
           "distanceTextSizePx");
        ok(c.getMethod("stationScreenPoints").getReturnType() == List.class,
           "stationScreenPoints");
        ok(c.getMethod("bannerDistanceText").getReturnType() == String.class,
           "bannerDistanceText");
        ok(c.getMethod("bannerInstructionText").getReturnType()
                == String.class, "bannerInstructionText");
        ok(c.getMethod("turnIconShape", ManeuverType.class, TurnSide.class)
                .getReturnType() == TurnIcon.Shape.class, "turnIconShape");
        ok(c.getMethod("cameraModeLabel").getReturnType() == String.class,
           "cameraModeLabel");
        ok(c.getMethod("setTypeface", android.graphics.Typeface.class)
                != null, "setTypeface");
        ok(c.getMethod("bindProjection", Function2.class) != null,
           "bindProjection");
        ok(c.getMethod("refreshMarkers") != null, "refreshMarkers");
        ok(c.getMethod("show", boolean.class) != null, "show");
        ok(c.getMethod("setStations", List.class) != null, "setStations");
        ok(c.getMethod("stationCount").getReturnType() == int.class,
           "stationCount");
        ok(c.getMethod("update", NavState.class) != null, "update");
        for (String g : new String[]{"getOnClose", "getOnMuteToggle",
                "getOnRecenter"}) {
            ok(c.getMethod(g).getReturnType() == Function0.class, g);
        }
        for (String g : new String[]{"getOnAlternative", "getOnFollowMode",
                "getOnVisible"}) {
            ok(c.getMethod(g).getReturnType() == Function1.class, g);
        }
        for (String s : new String[]{"setOnClose", "setOnMuteToggle",
                "setOnRecenter"}) {
            ok(c.getMethod(s, Function0.class) != null, s);
        }
        for (String s : new String[]{"setOnAlternative", "setOnFollowMode",
                "setOnVisible"}) {
            ok(c.getMethod(s, Function1.class) != null, s);
        }
        // synthetic: access$ وdraw$default و$r8 بنفس التوقيعات public
        ok(c.getMethod("access$getDigitsFace$p", NavOverlay.class)
                .getReturnType() == android.graphics.Typeface.class,
           "access$getDigitsFace$p");
        ok(c.getMethod("access$getState$p", NavOverlay.class)
                .getReturnType() == NavState.class, "access$getState$p");
        ok(c.getMethod("access$getTypeface$p", NavOverlay.class)
                .getReturnType() == android.graphics.Typeface.class,
           "access$getTypeface$p");
        ok(c.getMethod("access$smoothRotation", NavOverlay.class, float.class)
                .getReturnType() == float.class, "access$smoothRotation");
        ok(c.getMethod("drawTurnGlyph$default", NavOverlay.class,
                android.graphics.Canvas.class, RouteStepView.class,
                float.class, float.class, float.class, boolean.class,
                int.class, Object.class) != null, "drawTurnGlyph$default");
        ok(c.getMethod("drawArriveGlyph$default", NavOverlay.class,
                android.graphics.Canvas.class, float.class, float.class,
                float.class, boolean.class, int.class, Object.class) != null,
           "drawArriveGlyph$default");
        ok(c.getMethod("$r8$lambda$EICURzJOFoajhcLaZo4bP67TkDA",
                NavOverlay.class, int.class, android.view.View.class) != null,
           "$r8 click");
        ok(c.getMethod("$r8$lambda$NNsnL7O22yhG156rl1gUM_G2r_k",
                NavOverlay.class, float.class,
                android.animation.ValueAnimator.class) != null, "$r8 anim");
        // خاصة كما في smali
        for (String[] m : new String[][]{
                {"smoothRotation", "float"},
                {"drawTurnGlyph", "x"}, {"drawArriveGlyph", "x"},
                {"drawThenGlyph", "x"}, {"placeChildren", "x"},
                {"renderAlternatives", "x"}, {"invalidateAll", "x"},
                {"systemTopInset", "x"}, {"nav053MakeStreetPill", "x"},
                {"nav053UpdateStreet", "x"}}) {
            boolean found = false;
            for (Method mm : c.getDeclaredMethods()) {
                if (mm.getName().equals(m[0])) {
                    found = true;
                    ok(Modifier.isPrivate(mm.getModifiers()),
                       m[0] + " private");
                }
            }
            ok(found, m[0] + " exists");
        }

        // drawTurnGlyph$px/$py ذهبي: f + (v-32)*scale
        Method px = c.getDeclaredMethod("drawTurnGlyph$px",
                float.class, float.class, float.class);
        px.setAccessible(true);
        eq(px.invoke(null, 100f, 2f, 32f), 100f, "px center");
        eq(px.invoke(null, 100f, 2f, 46f), 128f, "px right");
        eq(px.invoke(null, 100f, 0.5f, 8f), 88f, "px left");
        Method py = c.getDeclaredMethod("drawTurnGlyph$py",
                float.class, float.class, float.class);
        py.setAccessible(true);
        eq(py.invoke(null, 50f, 1f, 54f), 72f, "py bottom");
        eq(py.invoke(null, 50f, 1f, 8f), 26f, "py top");

        // smoothRotation: NaN يثبّت الهدف، فرق <0.5 يبقي الحالي
        Object o = alloc(dev.togo.rider.offlinemap.nav.NavOverlay.class);
        setF(o, "shownRotation", Float.NaN);
        eq(call(o, "smoothRotation", new Class<?>[]{float.class}, 123f),
           123f, "smooth NaN target");
        eq(getF(o, "shownRotation"), 123f, "smooth NaN stored");
        eq(call(o, "smoothRotation", new Class<?>[]{float.class}, 123.4f),
           123f, "smooth small diff keeps");
        eq(call(o, "smoothRotation", new Class<?>[]{float.class}, 122.6f),
           123f, "smooth small neg diff keeps");

        // cameraModeLabel/stationCount/hasRoute من state
        NavState st = new NavState(false, false, 0.0, null, null, 0.0,
                null, null, Collections.emptyList(), null, "0", false,
                true, false, null,
                Arrays.asList(null, null, null), 0.0, 0.0, null, true, 0.0);
        set(o, "state", st);
        eq(call(o, "cameraModeLabel", new Class<?>[]{}), "follow",
           "camera follow");
        eq(call(o, "stationCount", new Class<?>[]{}), 3, "stationCount 3");
        eq(call(o, "hasRouteForTest", new Class<?>[]{}), false,
           "hasRoute false");
        eq(call(o, "bannerVisibleForTest", new Class<?>[]{}), false,
           "bannerVisible false");
        NavState st2 = new NavState(true, false, 0.0, null, null, 0.0,
                null, null, Collections.emptyList(), null, "0", false,
                false, false, null, Collections.emptyList(), 0.0, 0.0,
                null, false, 0.0);
        set(o, "state", st2);
        eq(call(o, "cameraModeLabel", new Class<?>[]{}), "overview",
           "camera overview");
        eq(call(o, "hasRouteForTest", new Class<?>[]{}), true,
           "hasRoute true");
        eq(call(o, "stationCount", new Class<?>[]{}), 0, "stationCount 0");

        // access$getState$p عبر غلاف مخصص بلا كونستركتور
        Object w = alloc(NavOverlay.class);
        set(w, "state", st);
        eq(dev.togo.rider.offlinemap.nav.NavOverlay.access$getState$p((NavOverlay) w), st,
           "access state");
        eq(dev.togo.rider.offlinemap.nav.NavOverlay.access$getDigitsFace$p((NavOverlay) w), null,
           "access digits null");
        eq(dev.togo.rider.offlinemap.nav.NavOverlay.access$getTypeface$p((NavOverlay) w), null,
           "access typeface null");

        // renderAlternatives$lambda و$r8 يناديان onAlternative بالفهرس
        final int[] got = {-1};
        set(w, "onAlternative", new Function1() {
            public Object invoke(Object v) {
                got[0] = ((Integer) v).intValue();
                return kotlin.Unit.INSTANCE;
            }
        });
        dev.togo.rider.offlinemap.nav.NavOverlay.$r8$lambda$EICURzJOFoajhcLaZo4bP67TkDA(
                (NavOverlay) w, 2, null);
        eq(got[0], 2, "r8 click index 2");
        Method lam = c.getDeclaredMethod(
                "renderAlternatives$lambda$5$lambda$4$lambda$3",
                NavOverlay.class, int.class, android.view.View.class);
        lam.setAccessible(true);
        lam.invoke(null, w, 0, null);
        eq(got[0], 0, "lambda index 0");
        // بلا مستمع: لا استثناء
        set(w, "onAlternative", null);
        dev.togo.rider.offlinemap.nav.NavOverlay.$r8$lambda$EICURzJOFoajhcLaZo4bP67TkDA(
                (NavOverlay) w, 5, null);
        ok(true, "r8 click no listener");

        // getters/setters للمستمعات (بلا View: حقول فقط)
        Object o2 = alloc(dev.togo.rider.offlinemap.nav.NavOverlay.class);
        Function0 f0 = new Function0() {
            public Object invoke() { return kotlin.Unit.INSTANCE; }
        };
        call(o2, "setOnClose", new Class<?>[]{Function0.class}, f0);
        eq(call(o2, "getOnClose", new Class<?>[]{}), f0, "onClose rt");
        call(o2, "setOnMuteToggle", new Class<?>[]{Function0.class}, f0);
        eq(call(o2, "getOnMuteToggle", new Class<?>[]{}), f0,
           "onMuteToggle rt");
        call(o2, "setOnRecenter", new Class<?>[]{Function0.class}, f0);
        eq(call(o2, "getOnRecenter", new Class<?>[]{}), f0, "onRecenter rt");
        Function1 f1 = new Function1() {
            public Object invoke(Object v) { return kotlin.Unit.INSTANCE; }
        };
        call(o2, "setOnAlternative", new Class<?>[]{Function1.class}, f1);
        eq(call(o2, "getOnAlternative", new Class<?>[]{}), f1,
           "onAlternative rt");
        call(o2, "setOnFollowMode", new Class<?>[]{Function1.class}, f1);
        eq(call(o2, "getOnFollowMode", new Class<?>[]{}), f1,
           "onFollowMode rt");
        call(o2, "setOnVisible", new Class<?>[]{Function1.class}, f1);
        eq(call(o2, "getOnVisible", new Class<?>[]{}), f1, "onVisible rt");
        eq(call(o2, "getBannerInsetPx", new Class<?>[]{}), 0,
           "bannerInset default 0");

        // ControlKind ترتيب ثابت (يستخدمه update)
        eq(ControlKind.values()[0], ControlKind.MUTE, "kind mute");
        eq(ControlKind.values()[3], ControlKind.OVERVIEW, "kind overview");
        eq(ControlKind.values()[4], ControlKind.RECENTER, "kind recenter");

        System.out.println("Units18464Test OK " + n + " checks");
    }
}
