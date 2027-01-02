import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.NewOrderAlert;
import dev.togo.rider.offlinemap.NtLineSpan;
import dev.togo.rider.offlinemap.nav.Nav053AltApplyRunnable;
import dev.togo.rider.offlinemap.nav.Nav053AltRunnable;
import dev.togo.rider.offlinemap.nav.NavLayers;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.NavStyle;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.nav.StopPins;
import dev.togo.rider.offlinemap.nav.TurnIcon;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.Nav053AltApplyRunnableSource;
import dev.togo.rider.source18419.Nav053AltRunnableSource;
import dev.togo.rider.source18419.NavStateCompanionSource;
import dev.togo.rider.source18419.NavStyleSource;
import dev.togo.rider.source18419.NavVoicePlayerCompanionSource;
import dev.togo.rider.source18419.NewOrderAlertCompanionSource;
import dev.togo.rider.source18419.NewOrderAlertSource;
import dev.togo.rider.source18419.NtLineSpanSource;
import dev.togo.rider.source18419.RouteStepViewCompanionSource;
import dev.togo.rider.source18419.StopPinsSource;
import dev.togo.rider.source18419.TurnIconSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.offlinemap.nav.*;
import dev.togo.rider.offlinemap.routing.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;

/** اختبار وحدات 18457: عنقود C3 مساعدات ملاحة/خريطة نقية
 * (StopPins/TurnIcon/NewOrderAlert/NavStyle/NavState$Companion/
 * ControlKind/Nav053AltRunnable+Apply/RouteStepView$Companion/
 * NtLineSpan/NavVoicePlayer$Companion). قيم ذهبية من smali
 * tree156؛ ما يحتاج Android/MapLibre حي توقيعاته هنا وبوابة
 * Revyl للحي. */
public class Units18457Test {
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
        ok(StopPins.class.getSuperclass() == StopPinsSource.class,
           "StopPins wrapper");
        ok(TurnIcon.class.getSuperclass() == TurnIconSource.class,
           "TurnIcon wrapper");
        ok(NewOrderAlert.class.getSuperclass() == NewOrderAlertSource.class,
           "NewOrderAlert wrapper");
        ok(NavStyle.class.getSuperclass() == NavStyleSource.class,
           "NavStyle wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.nav.NavState.Companion")
                .getSuperclass() == NavStateCompanionSource.class,
           "NavState Companion wrapper");
        ok(Class.forName(
                "dev.togo.rider.offlinemap.nav.RouteStepView.Companion")
                .getSuperclass() == RouteStepViewCompanionSource.class,
           "RouteStepView Companion wrapper");
        ok(NtLineSpan.class.getSuperclass() == NtLineSpanSource.class,
           "NtLineSpan wrapper");
        ok(Nav053AltRunnable.class.getSuperclass()
                == Nav053AltRunnableSource.class, "AltRunnable wrapper");
        ok(Nav053AltApplyRunnable.class.getSuperclass()
                == Nav053AltApplyRunnableSource.class, "AltApply wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.NewOrderAlert.Companion")
                .getSuperclass() == NewOrderAlertCompanionSource.class,
           "NewOrderAlert Companion wrapper");
        ok(Class.forName(
                "dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer.Companion")
                .getSuperclass() == NavVoicePlayerCompanionSource.class,
           "NavVoicePlayer Companion wrapper");
        ok(StopPins.INSTANCE != null && TurnIcon.INSTANCE != null
                && NavStyle.INSTANCE != null, "INSTANCEs");
        ok(Modifier.isPrivate(StopPins.class
                .getDeclaredConstructor().getModifiers()), "StopPins ctor");
        ok(Modifier.isPrivate(TurnIcon.class
                .getDeclaredConstructor().getModifiers()), "TurnIcon ctor");
        ok(Modifier.isPrivate(NavStyle.class
                .getDeclaredConstructor().getModifiers()), "NavStyle ctor");
        ok(NewOrderAlert.class.getConstructor(android.content.Context.class)
                != null, "NewOrderAlert ctor sig");
        ok(NtLineSpan.class.getConstructor(float.class) != null,
           "NtLineSpan ctor sig");
        ok(Nav053AltRunnable.class.getConstructor(NavSession.class) != null,
           "AltRunnable ctor sig");
        ok(Nav053AltApplyRunnable.class.getConstructor(NavSession.class,
                java.util.List.class) != null, "AltApply ctor sig");

        // StopPins: ثوابت ذهبية
        ok(StopPins.BORDER_DP == 3.0f, "BORDER_DP");
        ok(StopPins.FIRST_DP == 40.0f, "FIRST_DP");
        ok(StopPins.FIRST_NUMBER_SP == 17.0f, "FIRST_NUMBER_SP");
        eq(StopPins.INK, -15656921, "INK");
        eq(StopPins.LAYER, "rider-stops-layer", "LAYER");
        ok(StopPins.NUMBER_SP == 14.0f, "NUMBER_SP");
        ok(StopPins.PIN_DP == 32.0f, "PIN_DP");
        eq(StopPins.PRI, -890341, "PRI");
        ok(StopPins.SHADOW_MARGIN_DP == 6.0f, "SHADOW_MARGIN_DP");
        eq(StopPins.SOURCE, "rider-stops", "SOURCE");
        eq(StopPins.WHITE, -1, "WHITE");
        eq(StopPins.INSTANCE.imageId(1), "stop-pin-1", "imageId 1");
        eq(StopPins.INSTANCE.imageId(12), "stop-pin-12", "imageId 12");

        // softZone/background ذهبيًا من smali
        eq(StopPins.INSTANCE.softZone(null), null, "softZone null");
        eq(StopPins.INSTANCE.softZone("#FF0000"), -4836043, "softZone red");
        eq(StopPins.INSTANCE.softZone("#00FF00"), -13257163, "softZone green");
        eq(StopPins.INSTANCE.softZone("#0000FF"), -13290058, "softZone blue");
        eq(StopPins.INSTANCE.softZone("#123456"), -13084810, "softZone 123456");
        eq(StopPins.INSTANCE.softZone("#abcdef"), -11962975, "softZone abcdef");
        eq(StopPins.INSTANCE.softZone("#fff"), -1, "softZone fff");
        eq(StopPins.INSTANCE.softZone("#f008"), -1996554240, "softZone f008");
        eq(StopPins.INSTANCE.softZone("#11223344"), 1141973555,
           "softZone 8hex");
        eq(StopPins.INSTANCE.softZone("red"), null, "softZone red-name");
        eq(StopPins.INSTANCE.softZone("#gggggg"), null, "softZone bad hex");
        eq(StopPins.INSTANCE.softZone("bad"), -4478243, "softZone bad is 3hex");
        eq(StopPins.INSTANCE.softZone("  #FF8800  "), -4818379,
           "softZone trim");
        eq(StopPins.INSTANCE.background(true, "#00FF00"), -890341,
           "background first PRI");
        eq(StopPins.INSTANCE.background(false, "#FF0000"), -4836043,
           "background zone");
        eq(StopPins.INSTANCE.background(false, null), -15656921,
           "background fallback INK");
        eq(StopPins.INSTANCE.background(false, "xyz"), -15656921,
           "background bad INK");

        // features: ترتيب وحقول (stub JSON بصيغة Map)
        String features = StopPins.INSTANCE.features(Arrays.asList(
                new StopPins.Stop("a", 30.0, 31.0, "#FF0000"),
                new StopPins.Stop("b", 30.1, 31.1, null)));
        ok(features.contains("FeatureCollection"), "features type");
        ok(features.contains("stop-pin-1") && features.contains("stop-pin-2"),
           "features images");
        ok(features.contains("first=true") && features.contains("first=false"),
           "features first flags");
        ok(features.indexOf("stop-pin-1") < features.indexOf("stop-pin-2"),
           "features order");
        ok(StopPins.class.getMethod("install",
                org.maplibre.android.maps.MapLibreMap.class,
                org.maplibre.android.maps.Style.class, java.util.List.class,
                float.class, android.graphics.Typeface.class,
                kotlin.jvm.functions.Function1.class,
                kotlin.jvm.functions.Function0.class) != null,
           "install sig");
        ok(StopPins.class.getMethod("clear",
                org.maplibre.android.maps.Style.class) != null, "clear sig");
        ok(StopPins.class.getMethod("bitmap", int.class, boolean.class,
                String.class, float.class,
                android.graphics.Typeface.class).getReturnType()
                == android.graphics.Bitmap.class, "bitmap sig");
        ok(StopPinsSource.class.getMethod("install$default", StopPins.class,
                org.maplibre.android.maps.MapLibreMap.class,
                org.maplibre.android.maps.Style.class, java.util.List.class,
                float.class, android.graphics.Typeface.class,
                kotlin.jvm.functions.Function1.class,
                kotlin.jvm.functions.Function0.class, int.class,
                Object.class) != null, "install$default sig");
        ok(StopPinsSource.class.getMethod("bitmap$default", StopPins.class,
                int.class, boolean.class, String.class, float.class,
                android.graphics.Typeface.class, int.class, Object.class)
                != null, "bitmap$default sig");
        ok(StopPinsSource.class.getMethod("install$lambda$2",
                org.maplibre.android.maps.MapLibreMap.class,
                kotlin.jvm.functions.Function1.class,
                kotlin.jvm.functions.Function0.class,
                org.maplibre.android.geometry.LatLng.class).getReturnType()
                == boolean.class, "install$lambda$2 sig");
        // NavLayers صادر بتوقيع حرفي
        ok(NavLayers.class.getMethod("registerPins", java.util.List.class)
                != null, "NavLayers registerPins sig");
        ok(NavLayers.class.getMethod("clear",
                org.maplibre.android.maps.Style.class) != null,
           "NavLayers clear sig");
        ok(NavLayers.class.getMethod("refreshTrip",
                org.maplibre.android.maps.Style.class) != null,
           "NavLayers refreshTrip sig");
        ok(org.maplibre.android.maps.MapLibreMap.OnMapClickListener.class
                .getMethod("onMapClick",
                        org.maplibre.android.geometry.LatLng.class)
                .getReturnType() == boolean.class, "onMapClick LatLng sig");

        // TurnIcon: Kind ترتيب وangleDegrees كل الفروع
        eq(TurnIcon.Kind.values().length, 4, "Kind count");
        ok(TurnIcon.Kind.ARROW.ordinal() == 0
                && TurnIcon.Kind.ROUNDABOUT.ordinal() == 1
                && TurnIcon.Kind.UTURN.ordinal() == 2
                && TurnIcon.Kind.PIN.ordinal() == 3, "Kind order");
        ok(TurnIcon.Kind.valueOf("PIN") == TurnIcon.Kind.PIN, "Kind valueOf");
        ok(TurnIcon.Kind.getEntries() != null, "Kind entries");
        ok(TurnIcon.VIEWBOX == 64.0f, "VIEWBOX");
        TurnIcon ti = TurnIcon.INSTANCE;
        ok(ti.angleDegrees(ManeuverType.TURN, TurnSide.LEFT) == -90.0f,
           "angle turn left");
        ok(ti.angleDegrees(ManeuverType.TURN, TurnSide.RIGHT) == 90.0f,
           "angle turn right");
        ok(ti.angleDegrees(ManeuverType.END_OF_ROAD, TurnSide.LEFT) == -90.0f,
           "angle end left");
        ok(ti.angleDegrees(ManeuverType.END_OF_ROAD, TurnSide.NONE) == 90.0f,
           "angle end none");
        ok(ti.angleDegrees(ManeuverType.SLIGHT, TurnSide.LEFT) == -40.0f,
           "angle slight left");
        ok(ti.angleDegrees(ManeuverType.SLIGHT, TurnSide.RIGHT) == 40.0f,
           "angle slight right");
        ok(ti.angleDegrees(ManeuverType.FORK, TurnSide.LEFT) == -40.0f,
           "angle fork left");
        ok(ti.angleDegrees(ManeuverType.FORK, TurnSide.RIGHT) == 40.0f,
           "angle fork right");
        ok(ti.angleDegrees(ManeuverType.SHARP, TurnSide.LEFT) == -135.0f,
           "angle sharp left");
        ok(ti.angleDegrees(ManeuverType.SHARP, TurnSide.RIGHT) == 135.0f,
           "angle sharp right");
        ok(ti.angleDegrees(ManeuverType.UTURN, TurnSide.LEFT) == 180.0f,
           "angle uturn");
        ok(ti.angleDegrees(ManeuverType.STRAIGHT, TurnSide.LEFT) == 0.0f,
           "angle straight");
        ok(ti.angleDegrees(ManeuverType.ARRIVE, TurnSide.RIGHT) == 0.0f,
           "angle arrive");
        ok(ti.angleDegrees(ManeuverType.ROUNDABOUT, TurnSide.LEFT) == 0.0f,
           "angle roundabout");
        // shape: أنواع ونقاط ذهبية
        TurnIcon.Shape pin = ti.shape(ManeuverType.ARRIVE, TurnSide.NONE);
        ok(pin.getKind() == TurnIcon.Kind.PIN, "shape pin kind");
        eq(pin.getPin().size(), 4, "shape pin points");
        eq(pin.getPin().get(0).toString(), "(32.0, 8.0)", "shape pin p0");
        eq(pin.getPin().get(3).toString(), "(46.0, 22.0)", "shape pin p3");
        ok(pin.getLeg().isEmpty() && pin.getArm() == null
                && pin.getHead() == null && pin.getCircle() == null,
           "shape pin nulls");
        TurnIcon.Shape ut = ti.shape(ManeuverType.UTURN, TurnSide.LEFT);
        ok(ut.getKind() == TurnIcon.Kind.UTURN, "shape uturn kind");
        eq(ut.getLeg().size(), 4, "shape uturn leg");
        eq(ut.getLeg().get(0).toString(), "(42.0, 58.0)", "shape uturn leg0");
        eq(ut.getHead().size(), 3, "shape uturn head");
        ok(ut.getArm() == null && ut.getCircle() == null
                && ut.getPin() == null, "shape uturn nulls");
        TurnIcon.Shape rb = ti.shape(ManeuverType.ROUNDABOUT, TurnSide.RIGHT);
        ok(rb.getKind() == TurnIcon.Kind.ROUNDABOUT, "shape rb kind");
        eq(rb.getLeg().size(), 2, "shape rb leg");
        eq(rb.getCircle().toString(), "(32.0, 40.0, 10.0)", "shape rb circle");
        ok(rb.getPin() == null, "shape rb pin null");
        TurnIcon.Shape ar = ti.shape(ManeuverType.TURN, TurnSide.RIGHT);
        ok(ar.getKind() == TurnIcon.Kind.ARROW, "shape arrow kind");
        eq(ar.getLeg().get(0).toString(), "(32.0, 60.0)", "shape arrow leg0");
        eq(ar.getArm().size(), 2, "shape arrow arm");
        eq(ar.getHead().size(), 3, "shape arrow head");
        ok(ar.getCircle() == null && ar.getPin() == null, "shape arrow nulls");

        // NewOrderAlert: ثابت وتوقيعات
        eq(NewOrderAlert.RING_EVERY_MS, 4000L, "RING_EVERY_MS");
        ok(NewOrderAlert.class.getMethod("start", boolean.class) != null,
           "alert start sig");
        ok(NewOrderAlert.class.getMethod("stop", String.class) != null,
           "alert stop sig");
        ok(NewOrderAlertSource.class.getMethod("access$getHandler$p",
                NewOrderAlert.class).getReturnType()
                == android.os.Handler.class, "access handler sig");
        ok(NewOrderAlertSource.class.getMethod("access$getRinging$p",
                NewOrderAlert.class).getReturnType() == boolean.class,
           "access ringing sig");
        ok(NewOrderAlertSource.class.getMethod("access$play",
                NewOrderAlert.class) != null, "access play sig");
        ok(NewOrderAlertSource.class.getMethod("access$vibrate",
                NewOrderAlert.class) != null, "access vibrate sig");

        // NavStyle: ثوابت ومقاسات compact والسلوكان الأصليان
        NavStyle ns = NavStyle.INSTANCE;
        ok(NavStyle.ALT_PILL_GAP_DP == 8.0f, "ALT_PILL_GAP_DP");
        ok(NavStyle.BANNER_HEIGHT_DP == 100.0f, "BANNER_HEIGHT_DP");
        ok(NavStyle.BANNER_MARGIN_TOP_DP == 10.0f, "BANNER_MARGIN_TOP_DP");
        eq(NavStyle.BANNER_BG, -15785416, "BANNER_BG");
        eq(NavStyle.NAVY, -15785416, "NAVY");
        eq(NavStyle.ORANGE, -890341, "ORANGE");
        eq(NavStyle.ARRIVED, -15368131, "ARRIVED");
        eq(NavStyle.CLOSE_DISC, 536870911, "CLOSE_DISC");
        ok(NavStyle.CAMERA_PITCH == 40.0d, "CAMERA_PITCH");
        ok(NavStyle.PADDING_TOP_FRACTION == 0.4d, "PADDING_TOP_FRACTION");
        eq(NavStyle.PILL_ICON_BG, 587202559, "PILL_ICON_BG");
        eq(NavStyle.PILL_NAVY, -435215816, "PILL_NAVY");
        eq(NavStyle.STATUS_AMBER, -4959479, "STATUS_AMBER");
        eq(NavStyle.INSTRUCTION_TEXT, -2761240, "INSTRUCTION_TEXT");
        eq(NavStyle.MUTED_RED, -4645860, "MUTED_RED");
        eq(NavStyle.TRIP_LINE, -7035976, "TRIP_LINE");
        ok(NavStyle.INSTRUCTION_LINE_DP == 22.4f, "INSTRUCTION_LINE_DP");
        ok(NavStyle.STREET_PILL_MAX_WIDTH_VW == 0.56f, "STREET_PILL_MAX");
        ok(ns.isCompact(), "compact initially true");
        ns.setCompact(false);
        ok(ns.isCompact(), "setCompact ignores arg (original)");
        ok(ns.bannerMarginTopDp() == 6.0f, "bannerMarginTopDp 6 original");
        ok(ns.distanceTextSp() == 26.0f, "distanceTextSp compact");
        ok(ns.instructionTextSp() == 14.5f, "instructionTextSp compact");
        ok(ns.instructionLineDp() == 14.5f * 1.3f, "instructionLineDp");
        ok(ns.bannerIconDp() == 54.0f, "bannerIconDp compact");
        ok(ns.bannerIconRadiusDp() == 14.0f, "bannerIconRadiusDp compact");
        ok(ns.bannerPadVDp() == 8.0f, "bannerPadVDp compact");
        ok(ns.bannerHeightDp() == 70.0f, "bannerHeightDp compact");
        ok(ns.bannerRadiusDp() == 18.0f, "bannerRadiusDp compact");
        ok(ns.bannerPadHDp() == 10.0f, "bannerPadHDp compact");
        ok(ns.bannerGapDp() == 10.0f, "bannerGapDp compact");
        ok(ns.altPillHeightDp() == 28.0f, "altPillHeightDp compact");
        ok(ns.altPillTextSp() == 13.0f, "altPillTextSp compact");
        ok(ns.altPillPadVDp() == 2.0f, "altPillPadVDp compact");
        ok(ns.altPillPadStartDp() == 12.0f, "altPillPadStartDp compact");
        ok(ns.altPillPadEndDp() == 8.0f, "altPillPadEndDp compact");
        ok(ns.controlGapDp() == 10.0f, "controlGapDp compact");
        ok(ns.controlIconDp() == 20.0f, "controlIconDp");
        ok(ns.controlInsetDp() == 16.0f, "controlInsetDp compact");
        ok(ns.controlSizeDp() == 44.0f, "controlSizeDp");
        ns.setPeekHeightPx(111); ns.setSheetTopPx(222);
        ns.setSafeAreaBottomPx(33);
        eq(ns.getPeekHeightPx(), 111, "peekHeightPx roundtrip");
        eq(ns.getSheetTopPx(), 222, "sheetTopPx roundtrip");
        eq(ns.getSafeAreaBottomPx(), 33, "safeAreaBottomPx roundtrip");

        // ControlKind: ترتيب (كان package-private، رُفع public في
        // 18463 علم وصول فقط لأن سورس ControlView في باكدج أخرى)
        Class ck = Class.forName("dev.togo.rider.offlinemap.nav.ControlKind");
        ok(Modifier.isPublic(ck.getModifiers()), "ControlKind public 18463");
        Object[] kinds = ck.getEnumConstants();
        eq(kinds.length, 5, "ControlKind count");
        eq(kinds[0].toString(), "MUTE", "ControlKind 0");
        eq(kinds[1].toString(), "SPEED", "ControlKind 1");
        eq(kinds[2].toString(), "FOLLOW", "ControlKind 2");
        eq(kinds[3].toString(), "OVERVIEW", "ControlKind 3");
        eq(kinds[4].toString(), "RECENTER", "ControlKind 4");
        java.lang.reflect.Method entriesM = ck.getMethod("getEntries");
        entriesM.setAccessible(true);
        ok(entriesM.invoke(null) != null, "ControlKind entries");
        java.lang.reflect.Method valueOfM =
                ck.getMethod("valueOf", String.class);
        valueOfM.setAccessible(true);
        eq(valueOfM.invoke(null, "FOLLOW"), kinds[2], "ControlKind valueOf");

        // RouteStepView$Companion.of + نسخ 498
        Maneuver man = new Maneuver(ManeuverType.TURN, TurnSide.LEFT,
                Integer.valueOf(2), "شارع التحرير");
        man.type498 = "turn"; man.modifier498 = "left";
        RouteStep step0 = new RouteStep(0.0, 100.0, 10.0, man);
        RouteStepView view = RouteStepView.Companion.of(step0);
        ok(view.getType() == ManeuverType.TURN, "view type");
        ok(view.getSide() == TurnSide.LEFT, "view side");
        eq(view.getExit(), 2, "view exit");
        eq(view.getRoadName(), "شارع التحرير", "view road");
        eq(view.type498, "turn", "view type498 copied");
        eq(view.modifier498, "left", "view modifier498 copied");

        // NavState$Companion.of على مسار تجريبي
        Maneuver man2 = new Maneuver(ManeuverType.STRAIGHT, TurnSide.NONE,
                null, "طريق النصر");
        RouteStep step1 = new RouteStep(200.0, 800.0, 80.0, man2);
        BrouterRoute route = new BrouterRoute(
                Arrays.asList(new dev.togo.rider.offlinemap.routing.LatLng(
                                30.0, 31.0),
                        new dev.togo.rider.offlinemap.routing.LatLng(
                                30.01, 31.01)),
                new double[]{0.0, 1000.0}, new double[]{0.0, 100.0},
                Arrays.asList(step0, step1), 1000.0, 100.0,
                StepSource.values()[0]);
        NavState state = NavState.Companion.of(route, 0.0, 10.0, false, true);
        ok(state.getHasRoute(), "state hasRoute");
        ok(!state.getFallback(), "state fallback");
        ok(state.getDistanceToManeuver() == 200.0, "state distance");
        ok(state.getStep() != null
                && state.getStep().getType() == ManeuverType.TURN,
           "state step");
        ok(state.getFollowing() != null
                && state.getFollowing().getType() == ManeuverType.STRAIGHT,
           "state following");
        ok(state.getFollowingDistance() == 200.0, "state followingDistance");
        eq(state.getAlternative(), "ثم تابع مستقيمًا", "state alternative 200m");
        eq(state.getSpeedText(), "36", "state speed 10mps");
        ok(!state.getMuted() && state.getFollow(), "state muted/follow");
        ok(!state.getArrived(), "state not arrived");
        ok(state.getFixLat() == 30.0 && state.getFixLng() == 31.0,
           "state fix");
        ok(state.getAltLabels().isEmpty() && state.getStations().isEmpty(),
           "state empty lists default");
        eq(state.getEtaText(), null, "state eta null");
        // ثم: خطوة تالية قريبة
        RouteStep stepNear = new RouteStep(250.0, 750.0, 75.0, man2);
        BrouterRoute route2 = new BrouterRoute(
                Arrays.asList(new dev.togo.rider.offlinemap.routing.LatLng(
                                30.0, 31.0),
                        new dev.togo.rider.offlinemap.routing.LatLng(
                                30.01, 31.01)),
                new double[]{0.0, 1000.0}, new double[]{0.0, 100.0},
                Arrays.asList(step0, stepNear), 1000.0, 100.0,
                StepSource.values()[0]);
        NavState state2 = NavState.Companion.of(route2, 100.0, 0.0, true,
                false);
        ok(state2.getAlternative() != null
                && state2.getAlternative().startsWith("ثم "),
           "state alternative ثم");
        eq(state2.getSpeedText(), "0", "state speed 0");
        ok(state2.getMuted() && !state2.getFollow(), "state2 muted/follow");
        // of$default افتراضيات
        NavState state3 = NavStateCompanionSource.of$default(
                NavState.Companion, route, 0.0, 99.0, true, false,
                4 | 8 | 16, null);
        eq(state3.getSpeedText(), "0", "of$default speed default");
        ok(!state3.getMuted() && state3.getFollow(),
           "of$default muted/follow defaults");

        // NtLineSpan حساب ذهبي
        // FontMetricsInt من android.jar stub: Unsafe بلا كونستركتور
        java.lang.reflect.Field uf =
                sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        uf.setAccessible(true);
        sun.misc.Unsafe unsafe = (sun.misc.Unsafe) uf.get(null);
        android.graphics.Paint.FontMetricsInt fm =
                (android.graphics.Paint.FontMetricsInt) unsafe
                        .allocateInstance(
                                android.graphics.Paint.FontMetricsInt.class);
        fm.ascent = -100; fm.descent = 20; fm.top = -110; fm.bottom = 30;
        new NtLineSpan(1.0f).chooseHeight("x", 0, 1, 0, 0, fm);
        eq(fm.ascent, -40, "NtLineSpan ascent");
        eq(fm.top, -40, "NtLineSpan top");
        eq(fm.descent, 16, "NtLineSpan descent");
        eq(fm.bottom, 16, "NtLineSpan bottom");
        android.graphics.Paint.FontMetricsInt fm2 =
                (android.graphics.Paint.FontMetricsInt) unsafe
                        .allocateInstance(
                                android.graphics.Paint.FontMetricsInt.class);
        fm2.ascent = -100; fm2.descent = 20;
        new NtLineSpan(0.5f).chooseHeight("x", 0, 1, 0, 0, fm2);
        eq(fm2.ascent, -20, "NtLineSpan half ascent");
        eq(fm2.descent, 8, "NtLineSpan half descent");

        // AltApply/AltRunnable (كيّف في 18467: NavSession بقى
        // غلافًا final يرث NavSessionSource فلا anonymous override؛
        // جلسة مخصصة بـUnsafe بلا route: dest null وapply بلا
        // route لا يغيّر شيئًا إلا إطفاء altBusy)
        NavSession session = (NavSession) unsafe
                .allocateInstance(NavSession.class);
        java.util.List list = Collections.singletonList("alt");
        Nav053.altBusy = true;
        new Nav053AltApplyRunnable(session, list).run();
        ok(!Nav053.altBusy, "AltApply no-route clears altBusy");
        Nav053.altBusy = true;
        new Nav053AltRunnable(session).run();
        ok(!Nav053.altBusy, "AltRunnable null dest clears altBusy");

        System.out.println("Units18457Test OK " + n + " checks");
    }
}
