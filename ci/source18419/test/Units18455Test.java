import dev.togo.rider.offlinemap.ArchiveText;
import dev.togo.rider.offlinemap.AuthClientKt;
import dev.togo.rider.offlinemap.Boot102;
import dev.togo.rider.offlinemap.BreakStartRunnable;
import dev.togo.rider.offlinemap.CardLong;
import dev.togo.rider.offlinemap.Delete102;
import dev.togo.rider.offlinemap.Fetch92;
import dev.togo.rider.offlinemap.First102;
import dev.togo.rider.offlinemap.Home104;
import dev.togo.rider.offlinemap.MapSheetOrder;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.offlinemap.OrderStops;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.OsrmTable;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.PerformanceRating;
import dev.togo.rider.offlinemap.PeriodList;
import dev.togo.rider.offlinemap.ProfileStyle;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.offlinemap.RowTap;
import dev.togo.rider.offlinemap.Stations106;
import dev.togo.rider.offlinemap.Ui102;
import dev.togo.rider.offlinemap.UpdateController;
import dev.togo.rider.offlinemap.UpdateLog;
import dev.togo.rider.offlinemap.WalletHistoryMap;
import dev.togo.rider.source18419.ArchiveTextSource;
import dev.togo.rider.source18419.AuthClientKtSource;
import dev.togo.rider.source18419.Boot102Source;
import dev.togo.rider.source18419.BreakStartRunnableSource;
import dev.togo.rider.source18419.CardLongSource;
import dev.togo.rider.source18419.DataApiClientCompanionSource;
import dev.togo.rider.source18419.Delete102Source;
import dev.togo.rider.source18419.Fetch92Source;
import dev.togo.rider.source18419.First102Source;
import dev.togo.rider.source18419.GatewayClientCompanionSource;
import dev.togo.rider.source18419.HeadingArrowSource;
import dev.togo.rider.source18419.Home104Source;
import dev.togo.rider.source18419.LoginPageCompanionSource;
import dev.togo.rider.source18419.ManeuverTypeNamesSource;
import dev.togo.rider.source18419.Offline102Source;
import dev.togo.rider.source18419.OrderStopsSource;
import dev.togo.rider.source18419.OrdersPeekCompanionSource;
import dev.togo.rider.source18419.OsrmTableSource;
import dev.togo.rider.source18419.PerformanceRatingSource;
import dev.togo.rider.source18419.PeriodListSource;
import dev.togo.rider.source18419.ProfilePageCompanionSource;
import dev.togo.rider.source18419.RowTapSource;
import dev.togo.rider.source18419.SmallUnitsView;
import dev.togo.rider.source18419.Stations106Source;
import dev.togo.rider.source18419.Ui102Source;
import dev.togo.rider.source18419.UpdateControllerCompanionSource;
import dev.togo.rider.source18419.UpdateLogSource;
import dev.togo.rider.source18419.WalletHistoryMapSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.offlinemap.nav.HeadingArrow;
import dev.togo.rider.offlinemap.nav.ManeuverTypeNames;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/** اختبار وحدات 18455: عنقود C1 بقايا نقية (31 وحدة).
 * قيم ذهبية من smali tree154؛ ما يحتاج Android حي
 * (Log/View/Dialog) توقيعاته هنا وبوابة Revyl للحي.
 * عيب RowTap الحرفي موثق ولا يُمرَّن حيًا هنا. */
public class Units18455Test {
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
        ok(OsrmTable.class.getSuperclass() == OsrmTableSource.class, "OsrmTable wrapper");
        ok(OrderStops.class.getSuperclass() == OrderStopsSource.class, "OrderStops wrapper");
        ok(PeriodList.class.getSuperclass() == PeriodListSource.class, "PeriodList wrapper");
        ok(ArchiveText.class.getSuperclass() == ArchiveTextSource.class, "ArchiveText wrapper");
        ok(WalletHistoryMap.class.getSuperclass() == WalletHistoryMapSource.class, "WalletHistoryMap wrapper");
        ok(Ui102.class.getSuperclass() == Ui102Source.class, "Ui102 wrapper");
        ok(UpdateLog.class.getSuperclass() == UpdateLogSource.class, "UpdateLog wrapper");
        ok(Delete102.class.getSuperclass() == Delete102Source.class, "Delete102 wrapper");
        ok(PerformanceRating.class.getSuperclass() == PerformanceRatingSource.class, "PerformanceRating wrapper");
        ok(Offline102.class.getSuperclass() == Offline102Source.class, "Offline102 wrapper");
        ok(First102.class.getSuperclass() == First102Source.class, "First102 wrapper");
        ok(Boot102.class.getSuperclass() == Boot102Source.class, "Boot102 wrapper");
        ok(Fetch92.class.getSuperclass() == Fetch92Source.class, "Fetch92 wrapper");
        ok(AuthClientKt.class.getSuperclass() == AuthClientKtSource.class, "AuthClientKt wrapper");
        ok(BreakStartRunnable.class.getSuperclass() == BreakStartRunnableSource.class, "BreakStartRunnable wrapper");
        ok(Stations106.class.getSuperclass() == Stations106Source.class, "Stations106 wrapper");
        ok(Home104.class.getSuperclass() == Home104Source.class, "Home104 wrapper");
        ok(CardLong.class.getSuperclass() == CardLongSource.class, "CardLong wrapper");
        ok(RowTap.class.getSuperclass() == RowTapSource.class, "RowTap wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.DataApiClient.Companion").getSuperclass() == DataApiClientCompanionSource.class, "DataApiClient Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.GatewayClient.Companion").getSuperclass() == GatewayClientCompanionSource.class, "GatewayClient Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.UpdateController.Companion").getSuperclass() == UpdateControllerCompanionSource.class, "UpdateController Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.OrdersPeek.Companion").getSuperclass() == OrdersPeekCompanionSource.class, "OrdersPeek Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.LoginPage.Companion").getSuperclass() == LoginPageCompanionSource.class, "LoginPage Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.ProfilePage.Companion").getSuperclass() == ProfilePageCompanionSource.class, "ProfilePage Companion wrapper");
        ok(HeadingArrow.class.getSuperclass() == HeadingArrowSource.class, "HeadingArrow wrapper");
        ok(ManeuverTypeNames.class.getSuperclass() == ManeuverTypeNamesSource.class, "ManeuverTypeNames wrapper");
        ok(OrderStops.INSTANCE.getClass() == OrderStops.class
                && UpdateLog.INSTANCE.getClass() == UpdateLog.class
                && PerformanceRating.INSTANCE.getClass() == PerformanceRating.class
                && HeadingArrow.INSTANCE.getClass() == HeadingArrow.class
                && ManeuverTypeNames.INSTANCE.getClass() == ManeuverTypeNames.class,
           "INSTANCE singletons");

        // enums: ترتيب clinit وقيم وgetEntries
        eq(PartPlan.Action.values().length, 2, "Action count");
        ok(PartPlan.Action.KEEP.ordinal() == 0 && PartPlan.Action.FETCH.ordinal() == 1, "Action order KEEP FETCH");
        ok(PartPlan.Action.valueOf("KEEP") == PartPlan.Action.KEEP, "Action valueOf");
        ok(PartPlan.Action.getEntries() != null, "Action entries");
        ok(ProfileStyle.MINIMAL.ordinal() == 0 && ProfileStyle.HERO.ordinal() == 1
                && ProfileStyle.STRUCTURED.ordinal() == 2, "ProfileStyle order");
        ok(ProfileStyle.getEntries() != null, "ProfileStyle entries");
        eq(OrdersPage.Filter.ACTIVE.getLabel(), "المتبقي", "Filter ACTIVE label");
        eq(OrdersPage.Filter.DONE.getLabel(), "سجل التسليم", "Filter DONE label");
        ok(OrdersPage.Filter.ACTIVE.ordinal() == 0 && OrdersPage.Filter.DONE.ordinal() == 1, "Filter order");
        ok(OrdersPage.Filter.getEntries() != null, "Filter entries");
        String[] cards = {"BREAK","NO_SHIFT_ASSIGNED","NONE","SHIFT","PREPARING",
            "NO_LOCATION","ORDER_LOCK_GAP","RETURN_POINT","DONE","NO_NEXT_ORDER","NEXT_STOP"};
        eq(MapSheetOrder.Card.values().length, cards.length, "Card count");
        for (int i = 0; i < cards.length; i++) {
            eq(MapSheetOrder.Card.values()[i].name(), cards[i], "Card order " + i);
        }
        ok(MapSheetOrder.Card.getEntries() != null, "Card entries");

        // PeriodList / ArchiveText ذهبي
        eq(PeriodList.day("2027-01-02", false), "02/01/2027", "day plain");
        eq(PeriodList.day("2027-01-02", true), "01/01/2027", "day minus");
        eq(PeriodList.day(null, false), "", "day null");
        eq(PeriodList.day("2027", false), "", "day short");
        eq(PeriodList.day("not-a-date!", false), "", "day bad");
        JSONArray periods = new JSONArray()
            .put(new JSONObject().put("current", true)
                .put("starts_at", "2027-01-01").put("ends_at", "2027-02-01"))
            .put(new JSONObject().put("current", false).put("archived", true)
                .put("id", "p9")
                .put("starts_at", "2026-12-01").put("ends_at", "2027-01-01"));
        eq(PeriodList.text(periods),
           "الفترة الحالية · 01/01/2027 - 31/01/2027\nأرشيف · 01/12/2026 - 31/12/2026",
           "period text");
        eq(PeriodList.firstArchivedId(periods), "p9", "first archived");
        ok(PeriodList.text(null) == null && PeriodList.firstArchivedId(null) == null, "period nulls");
        PeriodList.setText("t"); PeriodList.setDetail("d");
        eq(PeriodList.getText(), "t", "period text field");
        eq(PeriodList.getDetail(), "d", "period detail field");
        PeriodList.setText(null); PeriodList.setDetail(null);
        eq(ArchiveText.egp(123456), "1,234.56 ج.م", "egp positive");
        eq(ArchiveText.egp(-505), "−5.05 ج.م", "egp negative");
        eq(ArchiveText.egp(0), "0.00 ج.م", "egp zero");
        JSONObject archive = new JSONObject()
            .put("starts_at", "2026-12-01").put("ends_at", "2027-01-01")
            .put("accounts", new JSONArray()
                .put(new JSONObject().put("kind", "asset")
                    .put("code", "courier_cash:x").put("carry_minor", 10000))
                .put(new JSONObject().put("kind", "liability")
                    .put("code", "courier_payable:x").put("carry_minor", 2500))
                .put(new JSONObject().put("kind", "asset")
                    .put("code", "other").put("carry_minor", 0))
                .put(new JSONObject().put("kind", "equity")
                    .put("code", "courier_cash:x").put("carry_minor", 999)));
        eq(ArchiveText.text(archive),
           "01/12/2026 - 31/12/2026\nنقدية في عهدتك · 100.00 ج.م\nمستحق لك غير مسدد · −25.00 ج.م",
           "archive text");
        ok(ArchiveText.text(null) == null, "archive null");

        // WalletHistoryMap ذهبي
        JSONArray history = new JSONArray()
            .put(new JSONObject().put("account_code", "courier_cash")
                .put("debit_minor", 1000).put("credit_minor", 200)
                .put("effective_at", "2027-01-01").put("memo", "m"))
            .put(new JSONObject().put("account_code", "courier_payable")
                .put("debit_minor", 500).put("credit_minor", 100)
                .put("effective_at", "2027-01-02"))
            .put(new JSONObject().put("account_code", "courier_debt")
                .put("debit_minor", 0).put("credit_minor", 300)
                .put("effective_at", "2027-01-03"))
            .put(new JSONObject().put("account_code", "other")
                .put("debit_minor", 0).put("credit_minor", 0)
                .put("effective_at", "2027-01-04"));
        JSONObject mapped = WalletHistoryMap.map(history);
        JSONArray entries = mapped.optJSONArray("entries");
        eq(entries.length(), 4, "history entries");
        eq(entries.optJSONObject(0).optString("kind"), "نقدية استلمتها · m", "history cash kind");
        eq(entries.optJSONObject(0).optLong("amount_minor"), 800L, "history cash amount");
        eq(entries.optJSONObject(1).optString("kind"), "انخفاض المستحق", "history payable kind");
        eq(entries.optJSONObject(1).optLong("amount_minor"), -400L, "history payable amount");
        eq(entries.optJSONObject(2).optString("kind"), "زيادة مديونية مسجلة", "history debt kind");
        eq(entries.optJSONObject(3).optString("kind"), "حركة حساب مع الشركة", "history other kind");
        ok(!entries.optJSONObject(0).optBoolean("historical", true), "history historical false");
        eq(WalletHistoryMap.map(null).optJSONArray("entries").length(), 0, "history null");

        // OrderStops / PerformanceRating ذهبي
        kotlin.Triple read = OrderStops.INSTANCE.read(new JSONObject()
            .put("latitude", 29.9).put("lng", 30.9).put("zone_color", " #abc "));
        eq(read.getFirst(), Double.valueOf(29.9), "read lat fallback");
        eq(read.getSecond(), Double.valueOf(30.9), "read lng");
        eq(read.getThird(), "#abc", "read zone trim");
        kotlin.Triple empty = OrderStops.INSTANCE.read(new JSONObject());
        ok(empty.getFirst() == null && empty.getSecond() == null && empty.getThird() == null, "read empty");
        ok(OrderStops.INSTANCE.of(new ArrayList()).isEmpty(), "of empty");
        eq(PerformanceRating.INSTANCE.read(new JSONObject().put("performance_rating",
                new JSONObject().put("score_pct", 87.6))), Integer.valueOf(88), "rating score");
        eq(PerformanceRating.INSTANCE.read(new JSONObject().put("performance_rating",
                new JSONObject().put("percent", 50))), Integer.valueOf(50), "rating percent");
        eq(PerformanceRating.INSTANCE.read(new JSONObject().put("performance_rating",
                new JSONObject().put("state", "fresh"))), Integer.valueOf(100), "rating fresh");
        ok(PerformanceRating.INSTANCE.read(null) == null, "rating null state");
        ok(PerformanceRating.INSTANCE.read(new JSONObject().put("performance_rating",
                new JSONObject().put("score_pct", 101))) == null, "rating over");
        ok(PerformanceRating.INSTANCE.read(new JSONObject().put("performance_rating",
                new JSONObject().put("score_pct", "90"))) == null, "rating string ignored");

        // HeadingArrow / ManeuverTypeNames ذهبي
        ok(HeadingArrow.INSTANCE.headingUsable(Double.valueOf(10), 1.0), "heading usable edge");
        ok(!HeadingArrow.INSTANCE.headingUsable(Double.valueOf(10), 0.99), "heading slow");
        ok(!HeadingArrow.INSTANCE.headingUsable(null, 5), "heading null");
        ok(!HeadingArrow.INSTANCE.headingUsable(Double.valueOf(Double.NaN), 5), "heading nan");
        eq(HeadingArrow.INSTANCE.rotationNorthUp(-90), Double.valueOf(270), "north -90");
        eq(HeadingArrow.INSTANCE.rotationNorthUp(720), Double.valueOf(0), "north 720");
        eq(HeadingArrow.INSTANCE.rotationNorthUp(Double.NaN), Double.valueOf(0), "north nan");
        eq(HeadingArrow.INSTANCE.rotationHeadingUp(10, 350), Double.valueOf(20), "heading up wrap");
        eq(HeadingArrow.INSTANCE.rotationHeadingUp(10, Double.NaN), Double.valueOf(10), "heading up nan bearing");
        eq(HeadingArrow.INSTANCE.rotationHeadingUp(Double.POSITIVE_INFINITY, 0), Double.valueOf(0), "heading up inf");
        ok(ManeuverTypeNames.INSTANCE.getSTRAIGHT() == ManeuverType.STRAIGHT, "names straight");
        ok(ManeuverTypeNames.INSTANCE.getTURN() == ManeuverType.TURN, "names turn");
        ok(ManeuverTypeNames.INSTANCE.getSLIGHT() == ManeuverType.SLIGHT, "names slight");
        ok(ManeuverTypeNames.INSTANCE.getSHARP() == ManeuverType.SHARP, "names sharp");
        ok(ManeuverTypeNames.INSTANCE.getUTURN() == ManeuverType.UTURN, "names uturn");
        ok(ManeuverTypeNames.INSTANCE.getFORK() == ManeuverType.FORK, "names fork");
        ok(ManeuverTypeNames.INSTANCE.getEND_OF_ROAD() == ManeuverType.END_OF_ROAD, "names end");
        ok(ManeuverTypeNames.INSTANCE.getROUNDABOUT() == ManeuverType.ROUNDABOUT, "names roundabout");
        ok(ManeuverTypeNames.INSTANCE.getEXIT_ROUNDABOUT() == ManeuverType.EXIT_ROUNDABOUT, "names exit");

        // Companions: قيم عبر access$get*$cp
        // LoginView/ProfileView clinit يستخدم Color.rgb (Stub في JVM)
        // فتوقيعات الـCompanion بالانعكاس بلا تهيئة الكلاس الخارجي
        Class loginCompanion = Class.forName(
                "dev.togo.rider.offlinemap.LoginPage.Companion");
        ok(loginCompanion.getMethod("getAUTH_BG") != null, "login AUTH_BG sig");
        ok(loginCompanion.getMethod("getINK") != null, "login INK sig");
        ok(loginCompanion.getMethod("getBAD") != null, "login BAD sig");
        Class profileCompanion = Class.forName(
                "dev.togo.rider.offlinemap.ProfilePage.Companion");
        ok(profileCompanion.getMethod("getBG") != null, "profile BG sig");
        ok(profileCompanion.getMethod("getORANGE") != null, "profile ORANGE sig");
        ok(profileCompanion.getMethod("getSUCCESS_INK") != null, "profile SUCCESS_INK sig");
        eq(UpdateController.Companion.getCHANNEL(),
           UpdateController.access$getCHANNEL$cp(), "update CHANNEL");
        ok(Class.forName("dev.togo.rider.offlinemap.DataApiClient.Companion") != null, "data companion class");
        ok(AuthClientKt.access$getJSON_MEDIA$p() != null, "json media");

        // UpdateLog: حد 50 وtail بلا سياق
        for (int i = 0; i < 55; i++) UpdateLog.INSTANCE.write(null, "line" + i);
        eq(UpdateLog.INSTANCE.tail().size(), 50, "update log keep 50");
        eq(UpdateLog.INSTANCE.tail().get(0), "line5", "update log first kept");
        eq(UpdateLog.INSTANCE.tail().get(49), "line54", "update log last");

        // توقيعات الباقي
        ok(OsrmTable.class.getMethod("plan", java.util.List.class).getReturnType() == RouteLegs.Plan.class, "osrm plan sig");
        ok(OsrmTable.class.getMethod("geometry", java.util.List.class).getReturnType() == java.util.List.class, "osrm geometry sig");
        ok(OsrmTable.class.getField("body").getType() == String.class, "osrm body field");
        ok(Ui102.class.getConstructor(int.class) != null, "ui102 ctor");
        eq(new Ui102(7).action, 7, "ui102 action field");
        ok(Ui102.class.getMethod("sheet", android.content.Context.class, String.class,
                android.view.View.class, String.class,
                android.content.DialogInterface.OnClickListener.class, String.class,
                android.content.DialogInterface.OnClickListener.class,
                int.class, int.class) != null, "ui102 sheet sig");
        Ui102.noop(); ok(true, "ui102 noop");
        ok(Delete102.class.getField("deleting").getType() == boolean.class, "delete deleting field");
        ok(Offline102.class.getField("fresh") != null && Offline102.class.getField("stale") != null
                && Offline102.class.getField("restored") != null, "offline static fields");
        ok(First102.class.getField("planIds").getType() == java.util.HashSet.class, "first planIds field");
        eq(new Boot102(3).action, 3, "boot action field");
        ok(Fetch92.class.getMethod("cacheTime", android.content.Context.class) != null, "fetch cacheTime sig");
        ok(Stations106.class.getMethod("confirm", android.content.Context.class, String.class,
                String.class, android.content.DialogInterface.OnClickListener.class) != null, "stations confirm sig");
        eq(Home104.clean("  x  "), SmallUnitsView.homeClean("  x  "), "home clean delegate");
        ok(CardLongSource.class.getInterfaces()[0] == android.view.View.OnLongClickListener.class, "cardlong interface");
        ok(RowTapSource.class.getInterfaces()[0] == android.view.View.OnClickListener.class, "rowtap interface");
        ok(BreakStartRunnableSource.class.getInterfaces()[0] == Runnable.class, "break runnable interface");
        ok(Arrays.asList(Delete102Source.class.getInterfaces()).contains(Runnable.class), "delete runnable interface");

        System.out.println("Units18455Test OK " + n + " checks");
    }
}
