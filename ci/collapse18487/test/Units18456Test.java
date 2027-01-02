import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Modifier;

/** اختبار وحدات 18456: عنقود C2 (Dropdown+UiPatch).
 * قيم ذهبية من smali tree155؛ ما يحتاج Android حي
 * (View/Canvas/Log) توقيعاته هنا وبوابة Revyl للحي
 * بلقطات مقارنة قبل/بعد. */
public class Units18456Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(Dropdown.class.getSuperclass() == android.widget.FrameLayout.class,
           "Dropdown wrapper");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getSuperclass()
                == android.widget.FrameLayout.class, "DropdownSource FrameLayout");
        ok(Class.forName("dev.togo.rider.offlinemap.Dropdown$Companion")
                .getSuperclass() == java.lang.Object.class,
           "Dropdown Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.Dropdown$CardOutline")
                .getSuperclass() == dev.togo.rider.offlinemap.Dropdown.CardOutline.class,
           "Dropdown CardOutline wrapper");
        ok(dev.togo.rider.offlinemap.Dropdown.CardOutline.class.getSuperclass()
                == android.view.ViewOutlineProvider.class,
           "CardOutline outline provider");
        ok(UiPatch.class.getSuperclass() == java.lang.Object.class,
           "UiPatch wrapper");
        ok(Dropdown.Companion != null
                && Dropdown.Companion.getClass() == Dropdown.Companion.class,
           "Dropdown Companion instance");
        ok(Modifier.isPrivate(UiPatch.class
                .getDeclaredConstructor().getModifiers()),
           "UiPatch private ctor");
        ok(Modifier.isPrivate(Dropdown.Companion.class
                .getDeclaredConstructor().getModifiers()),
           "Companion private ctor");
        ok(Dropdown.Companion.class.getDeclaredConstructor(
                kotlin.jvm.internal.DefaultConstructorMarker.class) != null,
           "Companion synthetic ctor");
        ok(Dropdown.class.getConstructor(android.content.Context.class)
                != null, "Dropdown ctor sig");
        ok(Dropdown.CardOutline.class.getConstructor(int.class) != null,
           "CardOutline ctor sig");

        // Pointer: ترتيب clinit وقيم وgetEntries
        eq(Dropdown.Pointer.values().length, 3, "Pointer count");
        ok(Dropdown.Pointer.TRAPEZOID.ordinal() == 0
                && Dropdown.Pointer.DIAMOND.ordinal() == 1
                && Dropdown.Pointer.NONE.ordinal() == 2,
           "Pointer order TRAPEZOID DIAMOND NONE");
        ok(Dropdown.Pointer.valueOf("DIAMOND") == Dropdown.Pointer.DIAMOND,
           "Pointer valueOf");
        ok(Dropdown.Pointer.getEntries() != null, "Pointer entries");

        // ثوابت Dropdown الذهبية
        eq(Dropdown.BORDER_DP, 4, "BORDER_DP");
        eq(Dropdown.DURATION_MS, 400, "DURATION_MS");
        eq(Dropdown.GAP_DP, 14, "GAP_DP");
        eq(Dropdown.INK, -15656921, "INK");
        eq(Dropdown.INSET_DP, 16, "INSET_DP");
        eq(Dropdown.ORIGIN_ABOVE_DP, 18, "ORIGIN_ABOVE_DP");
        eq(Dropdown.POINTER_H_DP, 16, "POINTER_H_DP");
        eq(Dropdown.POINTER_W_DP, 56, "POINTER_W_DP");
        eq(Dropdown.RADIUS_DP, 28, "RADIUS_DP");
        eq(Dropdown.ROW_SLIDE_DP, -60, "ROW_SLIDE_DP");
        ok(Dropdown.SCRIM_ALPHA == 0.45f, "SCRIM_ALPHA");
        eq(Dropdown.STAGGER_MS, 80, "STAGGER_MS");
        ok(Dropdown.START_SCALE == 0.3f, "START_SCALE");
        eq(Dropdown.START_TRANSLATE_DP, -30, "START_TRANSLATE_DP");

        // توقيعات Dropdown الواردة من MenuDrawer/NotificationPanel/
        // SupportSheet وclasses5 (OrdersPeek/DestinationSheet)
        ok(Dropdown.class.getMethod("viewContains", android.view.View.class,
                float.class, float.class).getReturnType() == boolean.class,
           "viewContains sig");
        ok(!Dropdown.viewContains(null, 1.0f, 2.0f),
           "viewContains null false");
        ok(Dropdown.class.getMethod("cardContains", float.class, float.class)
                != null, "cardContains sig");
        ok(Dropdown.class.getMethod("getCard").getReturnType()
                == android.widget.LinearLayout.class, "getCard sig");
        ok(Dropdown.class.getMethod("getHeader").getReturnType()
                == android.widget.LinearLayout.class, "getHeader sig");
        ok(Dropdown.class.getMethod("getList").getReturnType()
                == android.widget.LinearLayout.class, "getList sig");
        ok(Dropdown.class.getMethod("show", int.class, int.class) != null,
           "show sig");
        ok(Dropdown.class.getMethod("hide") != null, "hide sig");
        ok(Dropdown.class.getMethod("isOpen").getReturnType()
                == boolean.class, "isOpen sig");
        ok(Dropdown.class.getMethod("setBottomSafety", boolean.class)
                != null, "setBottomSafety sig");
        ok(Dropdown.class.getMethod("setCardPadding", int.class) != null,
           "setCardPadding sig");
        ok(Dropdown.class.getMethod("setCurve", float[].class) != null,
           "setCurve sig");
        ok(Dropdown.class.getMethod("getCurve").getReturnType()
                == float[].class, "getCurve sig");
        ok(Dropdown.class.getMethod("setDurationMs", int.class) != null,
           "setDurationMs sig");
        ok(Dropdown.class.getMethod("getDurationMs").getReturnType()
                == int.class, "getDurationMs sig");
        ok(Dropdown.class.getMethod("setInsetDp", int.class) != null,
           "setInsetDp sig");
        ok(Dropdown.class.getMethod("getInsetDp") != null, "getInsetDp sig");
        ok(Dropdown.class.getMethod("setOnDismiss",
                kotlin.jvm.functions.Function0.class) != null,
           "setOnDismiss sig");
        ok(Dropdown.class.getMethod("getOnDismiss") != null,
           "getOnDismiss sig");
        ok(Dropdown.class.getMethod("setPointerColor", int.class) != null,
           "setPointerColor sig");
        ok(Dropdown.class.getMethod("getPointerColor") != null,
           "getPointerColor sig");
        ok(Dropdown.class.getMethod("setPointerKind",
                Dropdown.Pointer.class) != null, "setPointerKind sig");
        ok(Dropdown.class.getMethod("getPointerKind").getReturnType()
                == Dropdown.Pointer.class, "getPointerKind sig");
        ok(Dropdown.class.getMethod("setRadiusDp", int.class) != null,
           "setRadiusDp sig");
        ok(Dropdown.class.getMethod("getRadiusDp") != null, "getRadiusDp sig");
        ok(Dropdown.class.getMethod("setScrimOn", boolean.class) != null,
           "setScrimOn sig");
        ok(Dropdown.class.getMethod("getScrimOn") != null, "getScrimOn sig");
        ok(Dropdown.class.getMethod("setScrimTopPx", int.class) != null,
           "setScrimTopPx sig");
        ok(Dropdown.class.getMethod("getScrimTopPx") != null,
           "getScrimTopPx sig");
        ok(Dropdown.class.getMethod("setShowBorder", boolean.class) != null,
           "setShowBorder sig");
        ok(Dropdown.class.getMethod("getShowBorder") != null,
           "getShowBorder sig");
        ok(Dropdown.class.getMethod("setStartScale", float.class) != null,
           "setStartScale sig");
        ok(Dropdown.class.getMethod("getStartScale").getReturnType()
                == float.class, "getStartScale sig");
        ok(Dropdown.class.getMethod("setTopGapDp", int.class) != null,
           "setTopGapDp sig");
        ok(Dropdown.class.getMethod("getTopGapDp") != null, "getTopGapDp sig");
        ok(Dropdown.class.getMethod("settleForShots$app_release") != null,
           "settleForShots sig");
        ok(Dropdown.class.getMethod("pointerCentreForTest$app_release")
                .getReturnType() == int.class, "pointerCentreForTest sig");
        ok(Dropdown.class.getMethod("pointerDebug$app_release")
                .getReturnType() == String.class, "pointerDebug sig");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredMethod("onDraw",
                android.graphics.Canvas.class) != null, "onDraw sig");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredMethod("onLayout",
                boolean.class, int.class, int.class, int.class, int.class)
                != null, "onLayout sig");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredMethod("dispatchDraw",
                android.graphics.Canvas.class) != null, "dispatchDraw sig");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredMethod("measureRow") != null,
           "measureRow sig");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredMethod("animationsOff") != null,
           "animationsOff sig");
        ok(dev.togo.rider.offlinemap.Dropdown.class.getDeclaredMethod("dp", int.class) != null,
           "dp sig");

        // حقول UiPatch الستاتيك وأنواعها وvolatile
        ok(UiPatch.class.getField("headerBottom").getType() == int.class,
           "headerBottom field");
        ok(UiPatch.class.getField("overview").getType() == boolean.class
                && Modifier.isVolatile(dev.togo.rider.offlinemap.UiPatch.class
                        .getField("overview").getModifiers()),
           "overview volatile field");
        ok(UiPatch.class.getField("peekPlaced").getType() == boolean.class,
           "peekPlaced field");
        ok(UiPatch.class.getField("pillView").getType()
                == android.view.View.class, "pillView field");
        UiPatch.headerBottom = 7;
        eq(dev.togo.rider.offlinemap.UiPatch.headerBottom, 7, "headerBottom shared storage");
        UiPatch.overview = true;
        ok(dev.togo.rider.offlinemap.UiPatch.overview, "overview shared storage");
        UiPatch.overview = false;
        UiPatch.headerBottom = 0;

        // توقيعات UiPatch الواردة من HomeOverlay/MapSheet/
        // MainActivity وclasses5 (OrdersPeek/Nav053)
        ok(UiPatch.class.getMethod("addOrdersLabel",
                android.view.View.class) != null, "addOrdersLabel sig");
        ok(UiPatch.class.getMethod("addTimeDistance", OrdersPeek.class,
                android.widget.LinearLayout.class, OrdersPeek.Row.class)
                != null, "addTimeDistance sig");
        ok(UiPatch.class.getMethod("addressBeforeFacts",
                android.view.View.class) != null, "addressBeforeFacts sig");
        ok(UiPatch.class.getMethod("doneGate", android.view.View.class)
                != null, "doneGate sig");
        UiPatch.doneGate(null); ok(true, "doneGate empty no-throw");
        ok(UiPatch.class.getMethod("dp", float.class).getReturnType()
                == int.class, "dp float sig");
        ok(UiPatch.class.getMethod("fitContext",
                android.content.Context.class).getReturnType()
                == android.content.Context.class, "fitContext sig");
        ok(UiPatch.class.getMethod("fitStops",
                org.maplibre.android.maps.MapLibreMap.class,
                java.util.List.class) != null, "fitStops sig");
        ok(UiPatch.class.getMethod("moveToEnd",
                android.view.ViewGroup.class, android.view.View.class)
                != null, "moveToEnd sig");
        UiPatch.moveToEnd(null, null); ok(true, "moveToEnd null no-throw");
        ok(UiPatch.class.getMethod("sp", float.class).getReturnType()
                == float.class, "sp sig");
        ok(UiPatch.class.getMethod("zeroView", android.view.View.class)
                .getReturnType() == android.view.View.class, "zeroView sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("bold") != null,
           "bold reflection sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("hasReturnPoint",
                android.content.Context.class) != null,
           "hasReturnPoint reflection sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("invokeNav",
                android.view.View.class) != null, "invokeNav reflection sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("pri", Object.class)
                != null, "pri reflection sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("field", Object.class,
                String.class) != null, "field reflection sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("findField", Class.class,
                String.class) != null, "findField reflection sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("factsParent",
                android.view.View.class, int.class) != null,
           "factsParent sig");
        ok(dev.togo.rider.offlinemap.UiPatch.class.getDeclaredMethod("access$0",
                android.view.View.class) != null, "access$0 sig");

        System.out.println("Units18456Test OK " + n + " checks");
    }
}
