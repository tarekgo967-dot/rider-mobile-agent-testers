import dev.togo.rider.source18419.MainActivityHelpersSource;
import dev.togo.rider.source18419.MainActivityPagesSource;
import java.util.Calendar;
import java.util.Collections;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18477: أول مجموعتي methods الرئيسي
 * MainActivity (مساعدات نقية 30 + صفحات 29 = 59 method، خام
 * 6,146 سطر smali في tree176). انعكاس: كل method منقولة
 * موجودة في سورسها بنفس التوقيع (self أول وسيط لغير static).
 * قيم ذهبية من smali للمساعدات النقية بلا Log/Views (self
 * null حيث لا يُلمس). أجسام الصفحات/Log لا تستدعى؛ السلوك
 * الحي بوابة محاكي. عيبا ratingPage/shiftCounts الأصليان
 * محفوظان في السورس وقرارهما لطارق. */
public class Units18477Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivityPagesSource.class.getDeclaredMethod("aboutPage", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource aboutPage");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("clockText", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource clockText");
        ok(MainActivityPagesSource.class.getDeclaredMethod("closeOtherPopovers", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityPagesSource closeOtherPopovers");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("deliveryCounts", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource deliveryCounts");
        ok(MainActivityPagesSource.class.getDeclaredMethod("destSheet", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource destSheet");
        ok(MainActivityPagesSource.class.getDeclaredMethod("drawer", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource drawer");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("dueText", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Order.class) != null, "MainActivityHelpersSource dueText");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("emptyReason", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource emptyReason");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("exactAlarmAllowed", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource exactAlarmAllowed");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("existingInstallReason", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource existingInstallReason");
        ok(MainActivityPagesSource.class.getDeclaredMethod("goHomeForTour", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource goHomeForTour");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("installedBuild", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource installedBuild");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("isOutsideDeliverySquare", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource isOutsideDeliverySquare");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("isReplayConflict", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource isReplayConflict");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("layoutFlags", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource layoutFlags");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("legsSignature", dev.togo.rider.offlinemap.MainActivity.class, java.util.List.class) != null, "MainActivityHelpersSource legsSignature");
        ok(MainActivityPagesSource.class.getDeclaredMethod("logPageEmpty", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivityPagesSource logPageEmpty");
        ok(MainActivityPagesSource.class.getDeclaredMethod("logPageOpen", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class, String.class, Integer.class) != null, "MainActivityPagesSource logPageOpen");
        ok(MainActivityPagesSource.class.getDeclaredMethod("logPageOpen$default", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class, String.class, Integer.class, int.class, Object.class) != null, "MainActivityPagesSource logPageOpen$default");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("mapKeptBytes", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource mapKeptBytes");
        ok(MainActivityPagesSource.class.getDeclaredMethod("maybeTour", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource maybeTour");
        ok(MainActivityPagesSource.class.getDeclaredMethod("maybeTour$lambda$51", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource maybeTour$lambda$51");
        ok(MainActivityPagesSource.class.getDeclaredMethod("maybeTour$lambda$51$orig111", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource maybeTour$lambda$51$orig111");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("money", dev.togo.rider.offlinemap.MainActivity.class, long.class) != null, "MainActivityHelpersSource money");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openAccount", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource openAccount");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openAssignments", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource openAssignments");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openOrders", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource openOrders");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openProfile", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource openProfile");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openSettings", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource openSettings");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openSystemScreen", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivityPagesSource openSystemScreen");
        ok(MainActivityPagesSource.class.getDeclaredMethod("openWallet", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource openWallet");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("ordersDayKey", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource ordersDayKey");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("ordersDayKeyOf", dev.togo.rider.offlinemap.MainActivity.class, java.util.Calendar.class) != null, "MainActivityHelpersSource ordersDayKeyOf");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("ordersReason", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource ordersReason");
        ok(MainActivityPagesSource.class.getDeclaredMethod("pageOrders", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Filter.class) != null, "MainActivityPagesSource pageOrders");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("parseActiveIds", dev.togo.rider.offlinemap.MainActivity.class, org.json.JSONObject.class) != null, "MainActivityHelpersSource parseActiveIds");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("parseWhen", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource parseWhen");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("pastNotBefore", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityHelpersSource pastNotBefore");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("profileData", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource profileData");
        ok(MainActivityPagesSource.class.getDeclaredMethod("ratingPage", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource ratingPage");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("ratingPercent", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource ratingPercent");
        ok(MainActivityPagesSource.class.getDeclaredMethod("renderPlaces", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.SettingsPage.class) != null, "MainActivityPagesSource renderPlaces");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("rootKeys", dev.togo.rider.offlinemap.MainActivity.class, org.json.JSONObject.class) != null, "MainActivityHelpersSource rootKeys");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("routeNumbers", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource routeNumbers");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("routeTravel", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource routeTravel");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("shiftCounts", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityHelpersSource shiftCounts");
        ok(MainActivityPagesSource.class.getDeclaredMethod("showAttribution", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource showAttribution");
        ok(MainActivityPagesSource.class.getDeclaredMethod("showMapPending", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.MapInstaller.class) != null, "MainActivityPagesSource showMapPending");
        ok(MainActivityPagesSource.class.getDeclaredMethod("showMapPending$start", dev.togo.rider.offlinemap.MapInstaller.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.MapPendingView.class) != null, "MainActivityPagesSource showMapPending$start");
        ok(MainActivityPagesSource.class.getDeclaredMethod("showMapPending$start$lambda$17", dev.togo.rider.offlinemap.MapInstaller.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.MapPendingView.class) != null, "MainActivityPagesSource showMapPending$start$lambda$17");
        ok(MainActivityPagesSource.class.getDeclaredMethod("showMapPending$start$lambda$17$lambda$16", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.MapInstaller.class, boolean.class, dev.togo.rider.offlinemap.MapPendingView.class) != null, "MainActivityPagesSource showMapPending$start$lambda$17$lambda$16");
        ok(MainActivityPagesSource.class.getDeclaredMethod("startTour", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource startTour");
        ok(MainActivityPagesSource.class.getDeclaredMethod("startTourAuto", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource startTourAuto");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("stationsFor", dev.togo.rider.offlinemap.MainActivity.class, String.class, double.class, double.class) != null, "MainActivityHelpersSource stationsFor");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("text", dev.togo.rider.offlinemap.MainActivity.class, org.json.JSONObject.class, String.class) != null, "MainActivityHelpersSource text");
        ok(MainActivityPagesSource.class.getDeclaredMethod("tour", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityPagesSource tour");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("walletReason", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivityHelpersSource walletReason");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("walletReason$default", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class, int.class, Object.class) != null, "MainActivityHelpersSource walletReason$default");
        ok(MainActivityHelpersSource.class.getDeclaredMethod("withinDeliverySquare", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Order.class, String.class, String.class) != null, "MainActivityHelpersSource withinDeliverySquare");

        // قيم ذهبية: مساعدات نقية
        eq(MainActivityHelpersSource.money(null, 0L), "0 ج.م", "money 0");
        eq(MainActivityHelpersSource.money(null, 123456L),
                "1,234.56 ج.م", "money 123456");
        eq(MainActivityHelpersSource.money(null, -50L), "-0.50 ج.م",
                "money -50");
        eq(MainActivityHelpersSource.money(null, 100000L), "1,000 ج.م",
                "money 100000");
        ok(MainActivityHelpersSource.parseWhen(null, "") == 0L,
                "parseWhen blank");
        ok(MainActivityHelpersSource.parseWhen(null, "1700000000")
                == 1700000000000L, "parseWhen seconds");
        ok(MainActivityHelpersSource.parseWhen(null, "1700000000000")
                == 1700000000000L, "parseWhen millis");
        eq(MainActivityHelpersSource.clockText(null, "not-a-date"),
                "not-a-date", "clockText invalid returns input");
        eq(MainActivityHelpersSource.clockText(null,
                "2027-01-02T00:00:00Z"), "2:00 ص", "clockText Cairo");
        ok(MainActivityHelpersSource.pastNotBefore(null, "bad"),
                "pastNotBefore invalid true");
        ok(MainActivityHelpersSource.pastNotBefore(null,
                "2020-01-01T00:00:00Z"), "pastNotBefore past");
        ok(!MainActivityHelpersSource.pastNotBefore(null,
                "2999-01-01T00:00:00Z"), "pastNotBefore future");
        eq(MainActivityHelpersSource.walletReason(null, "401", "حسابك"),
                "مفيش صلاحية لعرض حسابك.", "walletReason 401");
        eq(MainActivityHelpersSource.walletReason(null, "PT403", "طلباتك"),
                "مفيش صلاحية لعرض طلباتك.", "walletReason PT403");
        eq(MainActivityHelpersSource.walletReason(null, "NETWORK", "x"),
                "مفيش نت. اتأكد من الاتصال وجرب تاني.",
                "walletReason NETWORK");
        eq(MainActivityHelpersSource.walletReason(null, null, "x"),
                "حصلت مشكلة في التحميل. جرب تاني.", "walletReason null");
        eq(MainActivityHelpersSource.walletReason$default(null, "403",
                null, 2, null), "مفيش صلاحية لعرض المحفظة.",
                "walletReason$default mask");
        eq(MainActivityHelpersSource.emptyReason(null, null), "failed",
                "emptyReason null");
        eq(MainActivityHelpersSource.emptyReason(null, "x403y"),
                "no-permission", "emptyReason 403");
        eq(MainActivityHelpersSource.ordersReason(null, "NETWORK"),
                "مفيش اتصال بالإنترنت.", "ordersReason NETWORK");
        eq(MainActivityHelpersSource.ordersReason(null, null),
                "حاول تاني بعد شوية.", "ordersReason null");
        ok(MainActivityHelpersSource.isReplayConflict(null, "a409b"),
                "isReplayConflict 409");
        ok(!MainActivityHelpersSource.isReplayConflict(null, null),
                "isReplayConflict null");
        ok(MainActivityHelpersSource.isOutsideDeliverySquare(null,
                "OUTSIDE"), "isOutside OUTSIDE");
        ok(MainActivityHelpersSource.layoutFlags(null) == 1792,
                "layoutFlags 1792");
        eq(MainActivityHelpersSource.rootKeys(null, null), "-",
                "rootKeys null");
        ok(MainActivityHelpersSource.parseActiveIds(null, null) == null,
                "parseActiveIds null");
        eq(MainActivityHelpersSource.legsSignature(null,
                Collections.emptyList()), "", "legsSignature empty");
        Calendar cal = Calendar.getInstance();
        cal.set(2027, 0, 2);
        eq(MainActivityHelpersSource.ordersDayKeyOf(null, cal),
                "2027-01-02", "ordersDayKeyOf");
        boolean threw = false;
        try {
            MainActivityPagesSource.maybeTour$lambda$51$orig111(null);
        } catch (NullPointerException e) {
            threw = true;
        }
        ok(threw, "maybeTour orig111 null check");
        System.out.println("Units18477Test OK " + n + " checks");
    }
}
