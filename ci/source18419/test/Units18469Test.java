import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MapSheet;
import dev.togo.rider.offlinemap.OrdersPeek;
import dev.togo.rider.source18419.HomeOverlayCompanionSource;
import dev.togo.rider.source18419.HomeOverlayProgressBarSource;
import dev.togo.rider.source18419.HomeOverlaySource;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18469: HomeOverlay الرئيسي (9,747 سطر smali في
 * tree168، 176 method؛ الممنوعات قائمة/كبسولة/إشعارات/رفريش
 * داخله نقل حرفي). قيم ذهبية من smali: وراثة الغلاف، الثوابت،
 * 79 حقل سورس بأعلامها (Companion في الغلاف وحده)،
 * أسماء الدوال القانونية 168 (منها 10 $r8 قانونية
 * وaccess$ الأربعة و$default الستة)، و6 $r8 ذات شرطة في غلاف
 * smali لا في السورس. لا يُنشأ HomeOverlay هنا (View أندرويد)؛
 * السلوك الحي بوابة Revyl. */
public class Units18469Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        Class<?> src = HomeOverlaySource.class;
        ok(HomeOverlay.class.getSuperclass() == src, "wrapper extends source");
        ok(Modifier.isPublic(HomeOverlay.class.getModifiers())
           && Modifier.isFinal(HomeOverlay.class.getModifiers()),
           "wrapper public final");
        ok(src.getSuperclass() == android.widget.FrameLayout.class,
           "source extends FrameLayout");
        ok(HomeOverlay.class.getDeclaredConstructors().length == 1,
           "wrapper ctor count");
        Constructor<?> ctor = HomeOverlay.class
            .getDeclaredConstructor(android.content.Context.class);
        ok(Modifier.isPublic(ctor.getModifiers()), "wrapper ctor public");
        // ثوابت ذهبية
        ok(HomeOverlay.CIRCLE == 44, "CIRCLE 44");
        ok(HomeOverlay.ICON_CIRCLE_DP == 36, "ICON_CIRCLE_DP 36");
        ok(HomeOverlay.PILL_DP == 167, "PILL_DP 167");
        ok(HomeOverlay.PILL_H_DP == 48, "PILL_H_DP 48");
        ok(HomeOverlay.PILL_MIN_DP == 96, "PILL_MIN_DP 96");
        ok(HomeOverlay.SHEET_APPROX == 190, "SHEET_APPROX 190");
        ok(HomeOverlay.TOP == 48, "TOP 48");
        ok(HomeOverlay.Companion != null, "Companion present");
        ok(HomeOverlay.Companion.class.getSuperclass()
           == HomeOverlayCompanionSource.class, "Companion wrapper");
        ok(HomeOverlay.ProgressBar.class.getSuperclass()
           == HomeOverlayProgressBarSource.class, "ProgressBar wrapper");
        ok(HomeOverlay.Strip.FAILED.ordinal() == 0
           && HomeOverlay.Strip.AUTH.ordinal() == 1, "Strip order");
        // حقول السورس بأعلام final/public
        Object[][] fields = {
            { "CIRCLE", true, true },
            { "ICON_CIRCLE_DP", true, true },
            { "INK", true, false },
            { "PILL_DP", true, true },
            { "PILL_H_DP", true, true },
            { "PILL_MIN_DP", true, true },
            { "SHEET_APPROX", true, true },
            { "TOP", true, true },
            { "CARD_STACK", true, false },
            { "alexandria900$delegate", true, false },
            { "bellBadge", true, false },
            { "bellView", false, false },
            { "bottomInset", false, false },
            { "clockTick", true, false },
            { "coverageLine", true, false },
            { "density", true, false },
            { "endShiftButton", true, false },
            { "hasActiveOrders", false, true },
            { "heldCard", true, false },
            { "heldNote", true, false },
            { "heldTitle", true, false },
            { "locateView", false, false },
            { "menuView", false, false },
            { "navMode", false, false },
            { "onBellClick", false, false },
            { "onBreakEndClick", false, false },
            { "onBreakStartClick", false, false },
            { "onCallClick", false, false },
            { "onDeliverClick", false, false },
            { "onEndShift", false, false },
            { "onHeldClick", false, false },
            { "onLocateClick", false, false },
            { "onMenuClick", false, false },
            { "onPeekCall", false, false },
            { "onPeekNumber", false, false },
            { "onPeekRow", false, false },
            { "onPeekWhatsApp", false, false },
            { "onPillClick", false, false },
            { "onPillLongClick", false, false },
            { "onRefreshClick", false, false },
            { "onShareClick", false, false },
            { "onStartNavClick", false, false },
            { "onStartWork", false, false },
            { "onSupportClick", false, false },
            { "ordersArabic500$delegate", true, false },
            { "peek", true, false },
            { "peekAutoOpened", false, true },
            { "pill", false, false },
            { "pillArrowBox", false, false },
            { "pillArrowView", false, false },
            { "pillBar", true, false },
            { "pillDone", true, false },
            { "pillHandler", true, false },
            { "pillOf", true, false },
            { "pillRow", true, false },
            { "pillText", true, false },
            { "pillTotal", true, false },
            { "pillView", false, false },
            { "pillWidthPx", false, false },
            { "refreshIcon", false, false },
            { "refreshView", false, false },
            { "restorePillBackground", true, false },
            { "serverShiftOpen", false, false },
            { "sheet", true, false },
            { "shiftEndsAtMillis", false, false },
            { "shiftModel", false, false },
            { "shiftOpen", false, false },
            { "shiftStartsAtMillis", false, false },
            { "startNav", true, false },
            { "state", false, false },
            { "stateStrip", true, false },
            { "stripButton", true, false },
            { "stripText", true, false },
            { "toastHide", false, false },
            { "toastLabelAction", false, false },
            { "toastView", true, false },
            { "topInset", false, false },
            { "topRow", true, false },
            { "working", false, false }};
        ok(fields.length == 79, "field count");
        for (Object[] row : fields) {
            Field f = src.getDeclaredField((String) row[0]);
            ok(Modifier.isFinal(f.getModifiers()) == (Boolean) row[1],
               "field final " + row[0]);
            ok(Modifier.isPublic(f.getModifiers()) == (Boolean) row[2],
               "field public " + row[0]);
        }
        boolean companionInSrc = true;
        try { src.getDeclaredField("Companion"); }
        catch (NoSuchFieldException e) { companionInSrc = false; }
        ok(!companionInSrc, "Companion only in wrapper");
        // أسماء الدوال القانونية كلها في السورس
        Set<String> names = new HashSet<String>();
        for (Method m : src.getDeclaredMethods()) names.add(m.getName());
        String[] expected = { "$r8$lambda$6hbZoekHZN4BURZvXy3fkvQUiqU", "$r8$lambda$6xxi_WMsjqpYuiRaMrz1XVkOM3E", "$r8$lambda$CGM_y6W92kSdpzR_gglESMHt6Uo", "$r8$lambda$Wmw3jrptAAqi6CmTIICXUUfotCE", "$r8$lambda$cObVgxCNAd0vguaZR_I410vJYa4", "$r8$lambda$duSU1wetJya_bsMKsXtzzdVNimU", "$r8$lambda$kRR7spwmG0stcaYiaiRrzMReClg", "$r8$lambda$lC0Tu3dVotxZfbKzOtSETGUdMx8", "$r8$lambda$oIRKqOp5NimPGGwJqZGpbFQzI5E", "$r8$lambda$zIPnDQNIXkSmOIWbNXGe57eoeNw", "_init_$lambda$45", "_init_$lambda$54", "access$getPeek$p", "access$getSheet$p", "access$placeLocate", "access$updateLocate", "applyInsets", "applyNavCap", "applyPillSurface", "bellBadgeForShots$app_release", "bellCentreX", "buildLocate", "buildLocate$lambda$78$lambda$77", "buildPill", "buildPill$lambda$74", "buildPill$lambda$75", "buildTopRow", "cardBoxesForShots$app_release", "circle", "clearStateStrip", "closeOrdersPeek", "closeOrdersPeek$default", "closePeek", "dispatchDraw", "dp", "endShiftButton$lambda$23$lambda$22", "fitPillToScreen", "foldSheet", "getAlexandria900", "getOnBellClick", "getOnBreakEndClick", "getOnBreakStartClick", "getOnCallClick", "getOnDeliverClick", "getOnEndShift", "getOnHeldClick", "getOnLocateClick", "getOnMenuClick", "getOnPeekCall", "getOnPeekNumber", "getOnPeekRow", "getOnPeekWhatsApp", "getOnPillClick", "getOnPillLongClick", "getOnRefreshClick", "getOnShareClick", "getOnStartNavClick", "getOnStartWork", "getOnSupportClick", "getOrdersArabic500", "heldCard$lambda$29$lambda$28", "hideMapSheet", "hideMapSheet$lambda$11", "hideToast", "hideToastForShots$app_release", "iconButton", "iconButton$default", "iconButton$lambda$58$lambda$57", "isNavMode", "isOrdersPeekOpen", "isWorking", "locateForShots$app_release", "onAttachedToWindow", "onDetachedFromWindow", "onLayout", "onMeasure", "peekNamesForShots$app_release", "peekNotesForShots$app_release", "peekOutside", "peekRowsForShots$app_release", "pillArrow", "pillClosedBackground", "pillCountsForShots$app_release", "pillForShots$app_release", "placeLocate", "refreshEndShift", "refreshForShots$app_release", "refreshOrdersPeek", "render", "renderShiftNow", "restorePillBackground$lambda$10", "setBellActive", "setBellBadge", "setBellBadge$lambda$7", "setCapsuleError", "setCoverageLine", "setDeliverVisible", "setDeliverVisible$default", "setEndShiftVisible", "setHasActiveOrders", "setHeldReturns", "setNavMode", "setOnBellClick", "setOnBreakEndClick", "setOnBreakStartClick", "setOnCallClick", "setOnDeliverClick", "setOnEndShift", "setOnHeldClick", "setOnLocateClick", "setOnMenuClick", "setOnPeekCall", "setOnPeekNumber", "setOnPeekRow", "setOnPeekWhatsApp", "setOnPillClick", "setOnPillLongClick", "setOnRefreshClick", "setOnShareClick", "setOnStartNavClick", "setOnStartWork", "setOnSupportClick", "setRefreshSpinning", "setRefreshSpinning$lambda$4", "setShiftFacts", "setShiftOpen", "setStartNavVisible", "setStartWorkBusy", "setStateStrip", "setStateStrip$default", "setStateStrip$lambda$38", "setTopBarVisible", "setWorking", "shakeBell", "sheetForShots$app_release", "sheetState", "sheetTopDp", "showBreakCard", "showDoneCard", "showLockGapCard", "showNextShiftCard", "showNextStop", "showNextStop$default", "showNoLocationCard", "showNoNextOrder", "showNoShiftCard", "showPreparingCard", "showReturnPointCard", "showShiftCard", "startNav$lambda$26$lambda$25", "stateStripForShots$app_release", "stripButtonForShots$app_release", "stripTextForShots$app_release", "toast", "toast$default", "toast$lambda$18", "toastBoxForShots$app_release", "toastEndNav", "toastTop", "toastView$lambda$15$lambda$14", "toastVisibleForShots$app_release", "toggleOrdersPeek", "toggleOrdersPeek$default", "topBarIconsForShots$app_release", "topInsetPx", "tourBounds", "turnPillArrow", "updateLocate" };
        for (String name : expected) {
            ok(names.contains(name), "method present " + name);
        }
        // توقيعات مفتاحية
        Method showNextStop = src.getDeclaredMethod("showNextStop",
            String.class, String.class, String.class, String.class,
            String.class, String.class, String.class, String.class,
            boolean.class, String.class, boolean.class, boolean.class,
            boolean.class, String.class, String.class, String.class,
            String.class);
        ok(Modifier.isPublic(showNextStop.getModifiers())
           && Modifier.isFinal(showNextStop.getModifiers()),
           "showNextStop flags");
        Method accessSheet = src.getDeclaredMethod("access$getSheet$p",
            HomeOverlay.class);
        ok(accessSheet.getReturnType() == MapSheet.class,
           "access$getSheet$p returns MapSheet");
        Method accessPeek = src.getDeclaredMethod("access$getPeek$p",
            HomeOverlay.class);
        ok(accessPeek.getReturnType() == OrdersPeek.class,
           "access$getPeek$p returns OrdersPeek");
        Method r8 = src.getDeclaredMethod(
            "$r8$lambda$kRR7spwmG0stcaYiaiRrzMReClg",
            HomeOverlay.class, android.view.View.class);
        ok(r8.getReturnType() == boolean.class, "r8 long-click boolean");
        Method updateLocate = src.getDeclaredMethod("updateLocate");
        ok(Modifier.isPrivate(updateLocate.getModifiers()),
           "updateLocate private");
        Method dp = src.getDeclaredMethod("dp", int.class);
        ok(Modifier.isPrivate(dp.getModifiers()), "dp private");
        System.out.println("Units18469Test OK " + n + " checks");
    }
}
