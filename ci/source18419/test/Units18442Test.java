import dev.togo.rider.offlinemap.ArrivalStamp;
import dev.togo.rider.offlinemap.MapPayload;
import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.offlinemap.RiderIdentity;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.ShiftAlarmPlan;
import dev.togo.rider.offlinemap.ShiftCardText;
import dev.togo.rider.offlinemap.ShiftSheetView;
import dev.togo.rider.offlinemap.nav.NavFormat;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import dev.togo.rider.offlinemap.nav.voice.VoiceCatalog;
import dev.togo.rider.offlinemap.routing.BrouterEngine;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.TurnSide;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.maplibre.android.geometry.LatLng;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.offlinemap.nav.*;
import dev.togo.rider.offlinemap.nav.voice.*;
import dev.togo.rider.offlinemap.routing.*;
import java.io.File;
import java.nio.file.Files;
import java.util.*;
import org.json.*;

/** اختبار وحدات 18442: 12 object منطق/حساب منقولة كاملة. */
public class Units18442Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b), name + " expected=" + b + " actual=" + a);
    }
    public static void main(String[] args) throws Exception {
        // Movements
        Movements mv = Movements.INSTANCE;
        eq(mv.egp(123456), "1,234.56 ج.م", "egp");
        eq(mv.egp(-50), "−0.50 ج.م", "egp negative");
        eq(mv.signedEgp(500), "\u202a+5.00 ج.م\u202c", "signedEgp plus");
        eq(mv.signedEgp(-500), "\u202a-5.00 ج.م\u202c", "signedEgp minus");
        eq(mv.isoMillis("2027-01-01T00:00:00Z"), Long.valueOf(1798761600000L), "isoMillis Z");
        eq(mv.isoMillis("2027-01-01 02:00:00+02:00"), Long.valueOf(1798761600000L), "isoMillis offset");
        eq(mv.isoMillis("2027-01-01T00:00:00.5Z"), Long.valueOf(1798761600500L), "isoMillis fraction");
        eq(mv.isoMillis("bad"), null, "isoMillis bad");
        eq(mv.cairoDateTime("2027-01-01T00:00:00Z"), "\u202a01/01/2027، 02:00\u202c", "cairoDateTime");
        eq(mv.cairoDateTime("bad"), "", "cairoDateTime bad");
        JSONObject state = new JSONObject();
        JSONArray orders = new JSONArray();
        orders.put(new JSONObject().put("id", "o1").put("reference", "REF1"));
        orders.put(new JSONObject().put("id", "o2"));
        state.put("orders", orders);
        JSONArray movements = new JSONArray();
        movements.put(new JSONObject().put("at", "2027-01-01T10:00:00Z")
            .put("order_id", "o1").put("custody_change_minor", 10000)
            .put("wage_change_minor", 4000));
        movements.put(new JSONObject().put("at", "2027-01-01T11:00:00Z")
            .put("order_id", "o1").put("custody_change_minor", "500")
            .put("wage_change_minor", 1000));
        movements.put(new JSONObject().put("at", "2027-01-02T09:00:00Z")
            .put("entry_kind", "settlement").put("id", "adj9")
            .put("customer_name", "عميل").put("order_ref", "R9")
            .put("custody_change_minor", -2000).put("wage_change_minor", 3000));
        movements.put(new JSONObject().put("at", "2026-12-31T09:00:00Z")
            .put("order_id", "unknown").put("original_ref", "OLD")
            .put("original_customer", "قديم").put("wage_change_minor", 700));
        state.put("movements", movements);
        List entries = mv.of(state);
        eq(Integer.valueOf(entries.size()), Integer.valueOf(3), "movements size");
        Movements.Entry first = (Movements.Entry) entries.get(0);
        ok(first.getOrder().getAdjustment() != null
            && first.getOrder().getAdjustment().getSettlement(), "settlement first");
        eq(first.getOrder().getAdjustment().getAmountText(), "\u202a+30.00 ج.م\u202c", "settlement amount");
        eq(first.getOrder().getAdjustment().getCashDeltaText(), "\u202a-20.00 ج.م\u202c", "settlement cash");
        Movements.Entry delivery = (Movements.Entry) entries.get(1);
        eq(delivery.getOrder().getReference(), "REF1", "delivery reference");
        eq(delivery.getOrder().getCustomerDue(), "105.00 ج.م", "delivery collected");
        eq(delivery.getOrder().getCourierFee(), "50.00 ج.م", "delivery wage");
        Movements.Entry old = (Movements.Entry) entries.get(2);
        eq(old.getOrder().getAdjustment().getOriginalReference(), "OLD", "adjustment original ref");
        eq(old.getOrder().getAdjustment().getOriginalCustomer(), "قديم", "adjustment original customer");
        eq(Integer.valueOf(mv.counts(entries).size()), Integer.valueOf(1), "counts keys");
        ok(mv.of(null).isEmpty(), "movements null state");
        ok(mv.of(new JSONObject()).isEmpty(), "movements no array");

        // NavFormat
        NavFormat nf = NavFormat.INSTANCE;
        eq(nf.instr498("arrive", "left", "شارع", null), "وجهتك على يسارك", "instr arrive left");
        eq(nf.instr498("roundabout", "straight", "شارع", Integer.valueOf(2)),
            "عند الدوّار، اسلك المخرج الثاني إلى شارع", "instr roundabout exit");
        eq(nf.instr498("rotary", null, null, null), "ادخل الدوّار", "instr rotary");
        eq(nf.instr498("exit rotary", "right", "شارع", null), "اخرج من الدوّار إلى شارع", "instr exit rotary");
        eq(nf.instr498("turn", "uturn", "شارع", null), "استدر للخلف على شارع", "instr uturn modifier");
        eq(nf.instr498("merge", "right", "شارع", null), "اندمج مع الطريق يمينًا على شارع", "instr merge");
        eq(nf.instr498("on ramp", "slight left", "شارع", null),
            "اسلك المدخل قليلًا إلى اليسار على شارع", "instr on ramp");
        eq(nf.instr498("off ramp", "sharp right", null, null),
            "اسلك المخرج بحدّة إلى اليمين", "instr off ramp");
        eq(nf.instr498("fork", "straight", "شارع", null),
            "عند التفرّع، تابع مستقيمًا على شارع", "instr fork straight");
        eq(nf.instr498("fork", "left", "شارع", null),
            "عند التفرّع، اتجه يسارًا على شارع", "instr fork left");
        eq(nf.instr498("end of road", "left", "شارع", null),
            "في نهاية الطريق، انعطف يسارًا إلى شارع", "instr end of road");
        eq(nf.instr498("turn", "slight right", "شارع", null),
            "انحرف قليلًا إلى اليمين إلى شارع", "instr turn slight");
        eq(nf.instr498("unknown", "right", "شارع", null), "اتجه يمينًا على شارع", "instr unknown");
        eq(nf.instr498(null, null, "شارع", null), "تابع مستقيمًا على شارع", "instr null type");
        eq(nf.instruction(ManeuverType.TURN, TurnSide.LEFT, null), "انعطف يسارًا", "instruction turn");
        eq(nf.instruction(ManeuverType.SLIGHT, TurnSide.NONE, null),
            "انحرف قليلًا إلى اليمين", "instruction slight none");
        eq(nf.instruction(ManeuverType.ROUNDABOUT, TurnSide.NONE, Integer.valueOf(11)),
            "عند الدوّار، اسلك المخرج 11", "instruction roundabout 11");
        RouteStepView step = new RouteStepView(ManeuverType.MERGE, TurnSide.RIGHT, null, "طريق");
        eq(nf.instructionWithRoad(step), "اندمج مع الطريق يمينًا على طريق", "instructionWithRoad merge");
        step.type498 = "fork"; step.modifier498 = "left";
        eq(nf.instructionWithRoad(step), "عند التفرّع، اتجه يسارًا على طريق", "instructionWithRoad 498");
        eq(nf.distance(-1), "—", "distance negative");
        eq(nf.distance(10), "الآن", "distance now");
        eq(nf.distance(254), "250 م", "distance meters");
        eq(nf.distance(1500), "1.5 كم", "distance km decimal");
        eq(nf.distance(12345), "12 كم", "distance km int");
        eq(nf.shortDistance(500), "500 م", "shortDistance");
        eq(nf.speed(0), "0", "speed zero");
        eq(nf.speed(10), "36", "speed kmh");
        eq(nf.exitNumber(1), "الأول", "exit 1");
        eq(nf.exitNumber(10), "العاشر", "exit 10");
        eq(nf.exitNumber(12), "12", "exit 12");
        ok(nf.eta(600, 1500, "10:00").endsWith(" · 1.5 كم · 10:00"), "eta suffix");
        eq(nf.eta(-1, 100, "10:00"), "—", "eta invalid");

        // VoiceCatalog
        VoiceCatalog vc = VoiceCatalog.INSTANCE;
        eq(vc.sanitize(Arrays.asList("ord_6", "progress_m", "progress_and", "x")),
            Arrays.asList("progress_n6", "progress_mplural", "x"), "sanitize");
        eq(vc.distanceClip(50), "d050", "distanceClip 50");
        eq(vc.distanceClip(500), "d500", "distanceClip 500");
        eq(vc.distanceClip(51), null, "distanceClip miss");
        eq(Integer.valueOf(vc.clipMeters(47)), Integer.valueOf(50), "clipMeters 47");
        eq(Integer.valueOf(vc.clipMeters(124)), Integer.valueOf(100), "clipMeters 124");
        eq(Integer.valueOf(vc.clipMeters(0)), Integer.valueOf(0), "clipMeters 0");
        ok(vc.isManeuverClip("turn_left") && !vc.isManeuverClip("merge"), "isManeuverClip");
        Maneuver turn = new Maneuver(ManeuverType.TURN, TurnSide.LEFT, null, null);
        eq(vc.maneuverClip(turn), "turn_left", "maneuverClip turn");
        eq(vc.maneuverPrompt(turn, 200, true), Arrays.asList("d200", "turn_left"), "maneuverPrompt");
        eq(vc.maneuverPrompt(turn, 200, false), Arrays.asList("turn_left"), "maneuverPrompt no distance");
        Maneuver rb = new Maneuver(ManeuverType.ROUNDABOUT, TurnSide.NONE, Integer.valueOf(6), null);
        eq(vc.roundaboutPrompt(rb, 100),
            Arrays.asList("d100", "rb_base", "progress_n6", "rb_exit"), "roundaboutPrompt ord6");
        eq(vc.arrivalPrompt(TurnSide.RIGHT), Arrays.asList("arrive_right", "arrived"), "arrivalPrompt");
        eq(vc.maneuverClip(new Maneuver(ManeuverType.ARRIVE, TurnSide.NONE, null, null)),
            null, "maneuverClip arrive");
        eq(vc.maneuverClip(new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null, null)),
            "start_nav", "maneuverClip depart");
        eq(Integer.valueOf(vc.distanceClips().size()), Integer.valueOf(14), "distanceClips size");

        // RouteOrder
        RouteOrder ro = RouteOrder.INSTANCE;
        JSONObject lockedState = new JSONObject().put("route_locked", true)
            .put("route_order_ids", new JSONArray().put("b").put("a").put("x"));
        eq(ro.locked(lockedState, Arrays.asList("a", "b")), Arrays.asList("b", "a"), "locked");
        eq(ro.locked(new JSONObject().put("work_permission", lockedState),
            Arrays.asList("a", "b")), Arrays.asList("b", "a"), "locked work_permission");
        eq(ro.locked(lockedState, Arrays.asList("a", "b", "c")), null, "locked incomplete");
        eq(ro.locked(null, Arrays.asList("a")), null, "locked null");
        List stops = Arrays.asList(
            new RouteOrder.Stop("c", Double.valueOf(30.0), Double.valueOf(31.0)),
            new RouteOrder.Stop("a", Double.valueOf(30.0), Double.valueOf(31.0)),
            new RouteOrder.Stop("b", Double.valueOf(30.0), Double.valueOf(31.0)),
            new RouteOrder.Stop("z", null, null));
        RouteOrder.Result ordered = ro.order(stops, null, null,
            new kotlin.jvm.functions.Function2() {
                public Object invoke(Object a, Object b) {
                    String from = ((RouteOrder.Stop) a).getId();
                    String to = ((RouteOrder.Stop) b).getId();
                    if (from.equals("a")) return Double.valueOf(to.equals("c") ? 5 : 9);
                    if (from.equals("c")) return Double.valueOf(1);
                    return Double.valueOf(2);
                }
            });
        eq(ordered.getIds(), Arrays.asList("a", "c", "b"), "order nearest");
        eq(ordered.getBasis(), "road", "order basis");
        eq(Integer.valueOf(ordered.getWithoutPosition()), Integer.valueOf(1), "order withoutPosition");
        RouteOrder.Result lockedOrder = ro.order(stops, "a", Arrays.asList("b"), null);
        eq(lockedOrder.getIds(), Arrays.asList("b", "c", "a"), "order locked");
        eq(lockedOrder.getBasis(), "locked", "order locked basis");
        RouteOrder.Result empty = ro.order(
            Arrays.asList(new RouteOrder.Stop("z", null, null)), null, null, null);
        eq(empty.getBasis(), "empty", "order empty");
        RouteOrder.Result firstOrder = ro.order(stops, "b", null,
            new kotlin.jvm.functions.Function2() {
                public Object invoke(Object a, Object b) { return Double.valueOf(1); }
            });
        eq(firstOrder.getIds(), Arrays.asList("b", "a", "c"), "order first tie by id");

        // RouteLegs
        RouteLegs rl = RouteLegs.INSTANCE;
        eq(rl.timeText(null), "—", "timeText null");
        eq(rl.timeText(Double.valueOf(30)), "1 د", "timeText min");
        eq(rl.timeText(Double.valueOf(3600)), "1 س", "timeText hour");
        eq(rl.timeText(Double.valueOf(3900)), "1 س 5 د", "timeText hour minutes");
        eq(rl.distanceText(Double.valueOf(999.6)), "1.0 كم", "distanceText rounded to km");
        eq(rl.distanceText(Double.valueOf(1500)), "1.5 كم", "distanceText km");
        eq(rl.distanceText(null), "—", "distanceText null");
        RouteLegs.Plan emptyPlan = rl.build(new BrouterEngine(new File("/tmp")),
            Arrays.asList(new LatLng(30, 31)));
        ok(emptyPlan.getDistances().isEmpty() && !emptyPlan.getOk(), "legs empty plan");
        eq(rl.engineFor(new File("/tmp/base")).getClass(), BrouterEngine.class, "engineFor");

        // MapPayload
        MapPayload mp = MapPayload.INSTANCE;
        eq(MapPayload.ARCHIVE_NAME, "egypt.pmtiles", "archive name");
        ok(mp.needsDownload(false) && !mp.needsDownload(true), "needsDownload");
        eq(mp.sourceLine(true, 12, "v1"), "map-source from=files bytes=12 version=v1", "sourceLine file");
        eq(mp.sourceLine(false, 0, " "), "map-source from=assets bytes=0 version=-", "sourceLine blank");
        MapPayload.Manifest manifest = new MapPayload.Manifest("v2", 99, "abc",
            "base", Arrays.asList(new PartPlan.Part("p1", 10, "s1")));
        eq(mp.markerText(manifest), "v2 99 abc", "markerText");
        ok(mp.needsRefresh(true, "v1", manifest), "needsRefresh true");
        ok(!mp.needsRefresh(true, "v2", manifest), "needsRefresh same");
        ok(!mp.needsRefresh(false, "v1", manifest), "needsRefresh invalid archive");
        File dir = Files.createTempDirectory("map18442").toFile();
        File archive = new File(dir, "egypt.pmtiles");
        byte[] bytes = new byte[200];
        System.arraycopy("PMTiles".getBytes("UTF-8"), 0, bytes, 0, 7);
        bytes[7] = 3;
        Files.write(archive.toPath(), bytes);
        ok(mp.valid(archive), "valid pmtiles");
        bytes[7] = 2; Files.write(archive.toPath(), bytes);
        ok(!mp.valid(archive), "valid wrong version");
        File marker = new File(dir, "egypt.pmtiles.ok");
        Files.write(marker.toPath(), "v9 123 abc".getBytes("UTF-8"));
        eq(mp.installedVersion(marker), "v9", "installedVersion");
        eq(mp.installedVersion(new File(dir, "missing")), "", "installedVersion missing");
        eq(mp.parse("not json"), null, "parse invalid json");

        // ArrivalStamp
        ArrivalStamp as = ArrivalStamp.INSTANCE;
        ok(Math.abs(as.meters(30, 31, 30, 31)) < 0.001, "meters same point");
        ok(as.meters(30, 31, 30.001, 31) > 100 && as.meters(30, 31, 30.001, 31) < 120,
            "meters 0.001 lat");
        eq(as.isoFromMillis(0), "1970-01-01T00:00:00.000Z", "isoFromMillis epoch");
        eq(Long.valueOf(ArrivalStamp.DWELL_MS), Long.valueOf(20000), "dwell");
        eq(Double.valueOf(ArrivalStamp.LIMIT_METERS), Double.valueOf(150), "limit");

        // PlaceStore parseLink (Context methods exercised in Revyl gate limits)
        PlaceStore ps = PlaceStore.INSTANCE;
        PlaceStore.Place place = ps.parseLink("https://maps.example/@30.0444,31.2357,17z");
        ok(place != null && Math.abs(place.getLat() - 30.0444) < 1e-9
            && Math.abs(place.getLng() - 31.2357) < 1e-9, "parseLink at");
        place = ps.parseLink("https://maps.example/?q=29.9773,30.9498");
        ok(place != null && Math.abs(place.getLat() - 29.9773) < 1e-9, "parseLink q");
        place = ps.parseLink(" 30.1 , 31.2 ");
        ok(place != null && Math.abs(place.getLng() - 31.2) < 1e-9, "parseLink plain");
        place = ps.parseLink("x!3d30.5!4d31.5");
        ok(place != null && Math.abs(place.getLat() - 30.5) < 1e-9, "parseLink 3d4d");
        eq(ps.parseLink("91,31"), null, "parseLink out of range");
        eq(ps.parseLink(null), null, "parseLink null");
        eq(ps.parseLink(""), null, "parseLink empty");

        // ReturnPoint constants
        eq(ReturnPoint.TITLE, "مكان الرجوع", "return title");
        eq(ReturnPoint.CONTINUE, "متابعة الطلبات", "return continue");
        eq(ReturnPoint.GO_NOW, "الذهاب الآن", "return go now");
        ok(ReturnPoint.QUESTION.contains("نقطة الرجوع"), "return question");

        // RiderIdentity
        RiderIdentity ri = RiderIdentity.INSTANCE;
        JSONObject root = new JSONObject();
        JSONArray couriers = new JSONArray();
        couriers.put(new JSONObject().put("name", "غيره").put("id", "x")
            .put("phone", "0100"));
        couriers.put(new JSONObject().put("full_name", "  طارق  ")
            .put("courier_id", "me").put("mobile", "0111")
            .put("rating", "4.5"));
        root.put("couriers", couriers);
        RiderIdentity.Found found = ri.find(root, "me");
        ok(found != null, "identity found");
        eq(found.getName(), "طارق", "identity name");
        eq(found.getPhone(), "0111", "identity phone");
        eq(found.getRate(), Double.valueOf(4.5), "identity rate");
        eq(found.getWhere(), "couriers[1]", "identity where");
        eq(ri.find(root, "missing"), null, "identity missing subject");
        RiderIdentity.Found byPhone = ri.find(
            new JSONObject().put("name", "مندوب").put("phone", 12345), null);
        ok(byPhone != null && "12345".equals(byPhone.getPhone()), "identity by phone number");

        // ShiftCardText
        ShiftCardText sct = ShiftCardText.INSTANCE;
        long base = mv.isoMillis("2027-01-01T08:00:00Z").longValue(); // 10:00 Cairo
        eq(sct.clock(base), "10:00 ص", "shift clock");
        eq(sct.startText(base, base, 0), "تبدأ المناوبة الآن", "start now");
        eq(sct.startText(base, base, 1), "تبدأ المناوبة بعد دقيقة", "start 1");
        eq(sct.startText(base, base, 2), "تبدأ المناوبة بعد دقيقتين", "start 2");
        eq(sct.startText(base, base, 5), "تبدأ المناوبة بعد 5 دقائق", "start 5");
        eq(sct.startText(base, base, 30), "تبدأ المناوبة بعد 30 دقيقة", "start 30");
        eq(sct.startText(base, base, 60), "تبدأ المناوبة بعد ساعة", "start 60");
        eq(sct.startText(base, base, 65), "تبدأ المناوبة بعد ساعة و5 دقائق", "start 65");
        eq(sct.startText(base, base, 180), "تبدأ المناوبة الساعة 10:00 ص", "start same day");
        eq(sct.window(base, base + 3600000L), "10:00 ص إلى 11:00 ص", "window same day");
        eq(sct.window(0, base), "", "window invalid");
        ShiftSheetView.Model model = sct.build(base, base - 3600000L,
            base + 3600000L, true);
        eq(model.getPhase(), ShiftSheetView.Phase.RUNNING, "build running");
        eq(model.getStatus(), "المناوبة قائمة", "build running status");
        model = sct.build(base, 0, 0, false);
        eq(model.getStatus(), "لا توجد مناوبة مجدولة حاليًا", "build none");
        model = sct.build(base, base - 1800000L, base + 3600000L, false);
        eq(model.getPhase(), ShiftSheetView.Phase.LATE, "build late");
        eq(model.getStatus(), "تأخر البدء 30 دقيقة", "build late status");
        eq(Long.valueOf(sct.at(10, 0, base)), Long.valueOf(base), "at same time");

        // ShiftAlarmPlan
        ShiftAlarmPlan sap = ShiftAlarmPlan.INSTANCE;
        eq(ShiftAlarmPlan.TITLE_NOW, "حان موعد بدء الشفت", "alarm title now");
        ok(ShiftAlarmPlan.BODY.contains("إيقاف الصوت"), "alarm body");
        eq(sap.plan(null, "u", 0), null, "alarm null card");
        eq(sap.plan(new JSONObject(), " ", 0), null, "alarm blank uid");
        ShiftAlarmPlan.Plan plan = sap.plan(
            new JSONObject().put("admin_work_enabled", true), "u", 0);
        ok(plan.getCancel() && !plan.getInvalid() && plan.getJobs().isEmpty(),
            "alarm admin enabled");
        eq(sap.plan(new JSONObject(), "u", 0), null, "alarm no card_state");
        JSONObject card = new JSONObject()
            .put("card_state", "upcoming").put("card_plan_id", "p1")
            .put("plan_id", "p1")
            .put("card_starts_at", "2027-01-01T10:00:00Z")
            .put("card_ends_at", "2027-01-01T18:00:00Z")
            .put("server_now", "2027-01-01T09:00:00Z")
            .put("shift_actual_start", "");
        long wallNow = mv.isoMillis("2027-01-01T09:00:00Z").longValue();
        plan = sap.plan(card, "u1", wallNow);
        ok(plan != null && !plan.getCancel() && !plan.getInvalid(), "alarm plan ok");
        eq(Integer.valueOf(plan.getJobs().size()), Integer.valueOf(14), "alarm jobs count");
        ShiftAlarmPlan.Job job0 = (ShiftAlarmPlan.Job) plan.getJobs().get(0);
        eq(Integer.valueOf(job0.getId()), Integer.valueOf(9001), "alarm job 9001");
        eq(job0.getTitle(), ShiftAlarmPlan.TITLE_SOON, "alarm job soon title");
        ShiftAlarmPlan.Job job1 = (ShiftAlarmPlan.Job) plan.getJobs().get(1);
        eq(Integer.valueOf(job1.getId()), Integer.valueOf(9002), "alarm job 9002");
        ShiftAlarmPlan.Job last = (ShiftAlarmPlan.Job) plan.getJobs().get(13);
        eq(Integer.valueOf(last.getId()), Integer.valueOf(9112), "alarm job 9112");
        ok(plan.getBinding().startsWith("u1/plan/p1/"), "alarm binding");
        // 18443: JSONObject(String) بقى بيحلل JSON فعليًا في stub الاختبار،
        // فبنبني invalid مباشرة بدل تمرير toString الخريطة.
        JSONObject invalid = new JSONObject()
            .put("card_state", "upcoming").put("card_plan_id", "p1")
            .put("plan_id", "other")
            .put("card_starts_at", "2027-01-01T10:00:00Z")
            .put("card_ends_at", "2027-01-01T18:00:00Z")
            .put("server_now", "2027-01-01T09:00:00Z");
        plan = sap.plan(invalid, "u1", wallNow);
        ok(plan != null && plan.getInvalid() && !plan.getCancel(), "alarm invalid plan id");
        JSONObject started = new JSONObject()
            .put("card_state", "upcoming").put("card_plan_id", "p1")
            .put("plan_id", "p1")
            .put("card_starts_at", "2027-01-01T10:00:00Z")
            .put("card_ends_at", "2027-01-01T18:00:00Z")
            .put("server_now", "2027-01-01T09:00:00Z")
            .put("shift_actual_start", "2027-01-01T10:01:00Z");
        plan = sap.plan(started, "u1", wallNow);
        ok(plan != null && plan.getCancel(), "alarm already started");

        System.out.println("Units18442Test OK " + n);
    }
}
