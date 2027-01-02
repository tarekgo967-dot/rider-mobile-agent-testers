import dev.togo.rider.offlinemap.routing.AndroidAssetSource;
import dev.togo.rider.offlinemap.routing.BrouterAssets;
import dev.togo.rider.offlinemap.routing.BrouterEngine;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.OsrmEngine;
import dev.togo.rider.offlinemap.routing.RouteAlternatives;
import dev.togo.rider.offlinemap.routing.RouteBuilder;
import dev.togo.rider.offlinemap.routing.RouteNamer;
import dev.togo.rider.offlinemap.routing.RouteProjector;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.AndroidAssetSourceSource;
import dev.togo.rider.source18419.AssetSourceSource;
import dev.togo.rider.source18419.BrouterAssetsSource;
import dev.togo.rider.source18419.BrouterEngineSource;
import dev.togo.rider.source18419.BrouterResultSource;
import dev.togo.rider.source18419.BrouterRouteSource;
import dev.togo.rider.source18419.OsrmCompanionSource;
import dev.togo.rider.source18419.OsrmOutcomeSource;
import dev.togo.rider.source18419.RouteAlternativesSource;
import dev.togo.rider.source18419.RouteBuilderSource;
import dev.togo.rider.source18419.RouteNamerSource;
import dev.togo.rider.source18419.RouteProjectorSource;
import dev.togo.rider.source18419.SpeedModelView;
import org.maplibre.android.geometry.LatLng;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.routing.*;
import dev.togo.rider.source18419.*;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/** اختبار وحدات 18445: عنقود Routing (RouteBuilder/BrouterAssets/
 * BrouterEngine/RouteAlternatives/RouteProjector/BrouterRoute/
 * RouteNamer/AndroidAssetSource/enums/SpeedModel/بقايا OsrmEngine).
 * قيم ذهبية محسوبة من صيغ smali بمدخلات ثابتة. */
public class Units18445Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void near(double a, double b, double eps, String name) {
        ok(Math.abs(a - b) <= eps, name + " expected=" + b + " actual=" + a);
    }
    static BrouterRoute route(double lngShift) {
        List points = Arrays.asList(
                new LatLng(30.0, 31.0 + lngShift),
                new LatLng(30.005, 31.0 + lngShift),
                new LatLng(30.01, 31.0 + lngShift));
        List steps = Arrays.asList(
                new RouteStep(0.0, 556.6, 20.0,
                        new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null, null)),
                new RouteStep(556.6, 556.6, 20.0,
                        new Maneuver(ManeuverType.ARRIVE, TurnSide.NONE, null, null)));
        return new BrouterRoute(points, new double[]{0.0, 556.6, 1113.2},
                new double[]{0.0, 20.0, 40.0}, steps, 1113.2, 40.0,
                StepSource.GEOMETRY);
    }

    public static void main(String[] args) throws Exception {
        // enums: ترتيب clinit الأصلي حرفيًا (ordinal بيحكم WhenMappings)
        ok(ManeuverType.DEPART.ordinal() == 0, "DEPART ordinal");
        ok(ManeuverType.TURN.ordinal() == 1, "TURN ordinal");
        ok(ManeuverType.SLIGHT.ordinal() == 2, "SLIGHT ordinal");
        ok(ManeuverType.SHARP.ordinal() == 3, "SHARP ordinal");
        ok(ManeuverType.STRAIGHT.ordinal() == 4, "STRAIGHT ordinal");
        ok(ManeuverType.UTURN.ordinal() == 5, "UTURN ordinal");
        ok(ManeuverType.ROUNDABOUT.ordinal() == 6, "ROUNDABOUT ordinal");
        ok(ManeuverType.EXIT_ROUNDABOUT.ordinal() == 7, "EXIT_ROUNDABOUT ordinal");
        ok(ManeuverType.MERGE.ordinal() == 8, "MERGE ordinal");
        ok(ManeuverType.ON_RAMP.ordinal() == 9, "ON_RAMP ordinal");
        ok(ManeuverType.OFF_RAMP.ordinal() == 10, "OFF_RAMP ordinal");
        ok(ManeuverType.FORK.ordinal() == 11, "FORK ordinal");
        ok(ManeuverType.END_OF_ROAD.ordinal() == 12, "END_OF_ROAD ordinal");
        ok(ManeuverType.ARRIVE.ordinal() == 13, "ARRIVE ordinal");
        ok(ManeuverType.values().length == 14, "ManeuverType count");
        ok(ManeuverType.valueOf("UTURN") == ManeuverType.UTURN, "valueOf");
        ok(ManeuverType.getEntries().size() == 14, "ManeuverType entries");
        ok(TurnSide.LEFT.ordinal() == 0 && TurnSide.RIGHT.ordinal() == 1
                && TurnSide.NONE.ordinal() == 2, "TurnSide order");
        ok(TurnSide.getEntries().size() == 3, "TurnSide entries");
        ok(StepSource.HINTS.ordinal() == 0 && StepSource.GEOMETRY.ordinal() == 1,
                "StepSource order");
        ok(StepSource.getEntries().size() == 2, "StepSource entries");

        // وراثة الغلافات
        ok(RouteBuilder.class.getSuperclass() == RouteBuilderSource.class, "RouteBuilder wrap");
        ok(BrouterAssets.class.getSuperclass() == BrouterAssetsSource.class, "BrouterAssets wrap");
        ok(BrouterEngine.class.getSuperclass() == BrouterEngineSource.class, "BrouterEngine wrap");
        ok(BrouterRoute.class.getSuperclass() == BrouterRouteSource.class, "BrouterRoute wrap");
        ok(RouteAlternatives.class.getSuperclass() == RouteAlternativesSource.class, "RouteAlternatives wrap");
        ok(RouteProjector.class.getSuperclass() == RouteProjectorSource.class, "RouteProjector wrap");
        ok(RouteNamer.class.getSuperclass() == RouteNamerSource.class, "RouteNamer wrap");
        ok(AndroidAssetSource.class.getSuperclass() == AndroidAssetSourceSource.class, "AndroidAssetSource wrap");
        ok(BrouterEngine.Result.class.getSuperclass() == BrouterResultSource.class, "Result wrap");
        ok(OsrmEngine.Outcome.class.getSuperclass() == OsrmOutcomeSource.class, "Outcome wrap");
        ok(OsrmEngine.Companion.class.getSuperclass() == OsrmCompanionSource.class, "Companion wrap");
        ok(SpeedModel.class.getSuperclass() == SpeedModelView.class, "SpeedModel wrap");
        ok(AssetSourceSource.class.isAssignableFrom(BrouterAssets.AssetSource.class),
                "AssetSource wrap");
        ok(BrouterAssets.AssetSource.class.isAssignableFrom(AndroidAssetSource.class),
                "AndroidAssetSource implements");
        ok(RouteBuilder.INSTANCE != null && BrouterAssets.INSTANCE != null
                && RouteAlternatives.INSTANCE != null
                && RouteProjector.INSTANCE != null
                && RouteNamer.INSTANCE != null, "INSTANCEs");
        ok(BrouterAssets.ASSETS_VERSION == 1, "ASSETS_VERSION");
        ok(RouteAlternatives.MAX_CHIPS == 2, "MAX_CHIPS");
        ok(RouteAlternatives.MIN_DETOUR_METERS == 40.0, "MIN_DETOUR");

        // RouteBuilder حسابات ذهبية
        RouteBuilder rb = RouteBuilder.INSTANCE;
        near(rb.distanceMeters(new LatLng(30, 31), new LatLng(30.01, 31)),
                1113.2, 1e-6, "distanceMeters north");
        near(rb.distanceMeters(new LatLng(30, 31), new LatLng(30, 31.01)),
                964.0594794929879, 1e-6, "distanceMeters east");
        near(rb.distanceMeters(new LatLng(30, 31), new LatLng(30, 31)),
                0.0, 1e-9, "distanceMeters zero");
        near(rb.bearing(new LatLng(30, 31), new LatLng(30.01, 31)), 0.0, 1e-9, "bearing N");
        near(rb.bearing(new LatLng(30, 31), new LatLng(30, 31.01)),
                89.9975, 1e-6, "bearing E");
        near(rb.bearing(new LatLng(30, 31), new LatLng(29.99, 31)), 180.0, 1e-9, "bearing S");
        near(rb.bearing(new LatLng(30, 31), new LatLng(30, 30.99)),
                270.0025, 1e-6, "bearing W");
        double[] secs = {0, 20, 40};
        double[] mets = {0, 100, 300};
        near(rb.metersAtSeconds(secs, mets, 10), 50.0, 1e-9, "metersAtSeconds mid1");
        near(rb.metersAtSeconds(secs, mets, 30), 200.0, 1e-9, "metersAtSeconds mid2");
        near(rb.metersAtSeconds(secs, mets, -5), 0.0, 1e-9, "metersAtSeconds before");
        near(rb.metersAtSeconds(secs, mets, 99), 300.0, 1e-9, "metersAtSeconds after");
        near(rb.metersAtSeconds(new double[0], new double[0], 5), 0.0, 1e-9,
                "metersAtSeconds empty");
        near(rb.secondsAtMeters(mets, secs, 50), 10.0, 1e-9, "secondsAtMeters mid1");
        near(rb.secondsAtMeters(mets, secs, 200), 30.0, 1e-9, "secondsAtMeters mid2");
        near(rb.secondsAtMeters(mets, secs, -1), 0.0, 1e-9, "secondsAtMeters before");
        near(rb.secondsAtMeters(mets, secs, 999), 40.0, 1e-9, "secondsAtMeters after");

        // build geometry: خط مستقيم شمالًا
        List raw = Arrays.asList(
                new RouteBuilder.RawPoint(30.0, 31.0, 0, 0),
                new RouteBuilder.RawPoint(30.001, 31.0, 100, 20),
                new RouteBuilder.RawPoint(30.002, 31.0, 200, 40));
        BrouterRoute built = RouteBuilder.build$default(rb, raw,
                Collections.emptyList(), 0.0, 4, null);
        ok(built.getStepSource() == StepSource.GEOMETRY, "build geometry source");
        near(built.getTotalMeters(), 200.0, 1e-9, "build totalMeters");
        near(built.getTotalSeconds(), 40.0, 1e-9, "build totalSeconds");
        ok(built.getPoints().size() == 3, "build points");
        ok(built.getSteps().size() == 2, "build straight steps");
        RouteStep s0 = (RouteStep) built.getSteps().get(0);
        ok(s0.getManeuver().getType() == ManeuverType.DEPART, "build depart");
        near(s0.getDistanceMeters(), 200.0, 1e-9, "build step0 distance");
        near(s0.getDurationSeconds(), 40.0, 1e-9, "build step0 duration");
        RouteStep s1 = (RouteStep) built.getSteps().get(1);
        ok(s1.getManeuver().getType() == ManeuverType.ARRIVE, "build arrive");
        near(s1.getStartMeters(), 200.0, 1e-9, "build arrive start");

        // build geometry: منعطف 90 درجة في المنتصف
        List rawTurn = Arrays.asList(
                new RouteBuilder.RawPoint(30.0, 31.0, 0, 0),
                new RouteBuilder.RawPoint(30.001, 31.0, 111.32, 20),
                new RouteBuilder.RawPoint(30.001, 31.001, 222.64, 40));
        BrouterRoute turn = rb.build(rawTurn, Collections.emptyList(), 12.0);
        ok(turn.getSteps().size() == 3, "build turn steps=" + turn.getSteps().size());
        RouteStep mid = (RouteStep) turn.getSteps().get(1);
        near(mid.getStartMeters(), 111.32, 1e-9, "build turn start");
        ok(mid.getManeuver().getType() != ManeuverType.DEPART
                && mid.getManeuver().getType() != ManeuverType.ARRIVE,
                "build turn maneuver " + mid.getManeuver().getType());

        // build hints: تلميح صالح + تلميحات مرفوضة (NaN/سالب)
        List hints = Arrays.asList(
                new RouteBuilder.RawHint(10, null, 0, 1, 90.0, "شارع الاختبار"),
                new RouteBuilder.RawHint(Double.NaN, null, 0, 1, 90.0, null),
                new RouteBuilder.RawHint(-3, null, 0, 1, 90.0, null));
        BrouterRoute hinted = rb.build(raw, hints, 12.0);
        ok(hinted.getStepSource() == StepSource.HINTS, "build hints source");
        ok(hinted.getSteps().size() == 3, "build hints steps=" + hinted.getSteps().size());
        RouteStep hs = (RouteStep) hinted.getSteps().get(1);
        near(hs.getStartMeters(), 100.0, 1e-9, "hint start nodeIndex");
        ok("شارع الاختبار".equals(hs.getManeuver().getRoadName()), "hint roadName");

        // build رفض أقل من نقطتين + ترتيب/قص meters وseconds
        try {
            rb.build(Arrays.asList(new RouteBuilder.RawPoint(30, 31, 0, 0)),
                    Collections.emptyList(), 12.0);
            ok(false, "build one point throws");
        } catch (IllegalArgumentException e) {
            ok("route needs at least two points".equals(e.getMessage()),
                    "build one point msg");
        }
        List rawMono = Arrays.asList(
                new RouteBuilder.RawPoint(30.0, 31.0, 50, 9),
                new RouteBuilder.RawPoint(30.001, 31.0, 10, 3),
                new RouteBuilder.RawPoint(30.002, 31.0, 80, 30));
        BrouterRoute mono = rb.build(rawMono, Collections.emptyList(), 12.0);
        ok(mono.getCumulativeMeters()[0] == 0.0
                && mono.getCumulativeMeters()[1] == 10.0
                && mono.getCumulativeMeters()[2] == 80.0, "build monotonic meters");
        ok(mono.getSeconds()[0] == 0.0 && mono.getSeconds()[1] == 3.0
                && mono.getSeconds()[2] == 30.0, "build monotonic seconds");

        // BrouterRoute
        BrouterRoute r = route(0.0);
        ok(r.stepIndexAt(-5) == 0 && r.stepIndexAt(0) == 0
                && r.stepIndexAt(556.5) == 0 && r.stepIndexAt(556.6) == 1
                && r.stepIndexAt(99999) == 1, "stepIndexAt");
        ok(r.segmentIndexAt(-1) == 0 && r.segmentIndexAt(0) == 0
                && r.segmentIndexAt(556.6) == 1 && r.segmentIndexAt(99999) == 1,
                "segmentIndexAt");
        near(r.remainingMeters(113.2), 1000.0, 1e-9, "remainingMeters");
        near(r.remainingMeters(99999), 0.0, 1e-9, "remainingMeters clamp");
        near(r.distanceToNextStep(0), 556.6, 1e-9, "distanceToNextStep start");
        near(r.distanceToNextStep(600), 513.2, 1e-9, "distanceToNextStep last");
        near(r.remainingSeconds(0), 40.0, 1e-9, "remainingSeconds start");
        near(r.remainingSeconds(556.6), 20.0, 1e-9, "remainingSeconds mid");
        near(r.remainingSeconds(1113.2), 0.0, 1e-9, "remainingSeconds end");
        try {
            new BrouterRoute(Arrays.asList(new LatLng(30, 31)),
                    new double[]{0}, new double[]{0}, r.getSteps(), 0, 0,
                    StepSource.HINTS);
            ok(false, "route one point throws");
        } catch (IllegalArgumentException e) {
            ok("route needs at least two points".equals(e.getMessage()), "route msg1");
        }
        try {
            new BrouterRoute(r.getPoints(), new double[]{0}, r.getSeconds(),
                    r.getSteps(), 0, 0, StepSource.HINTS);
            ok(false, "route cum mismatch throws");
        } catch (IllegalArgumentException e) {
            ok("cumulative size mismatch".equals(e.getMessage()), "route msg2");
        }
        try {
            new BrouterRoute(r.getPoints(), r.getCumulativeMeters(),
                    new double[]{0}, r.getSteps(), 0, 0, StepSource.HINTS);
            ok(false, "route sec mismatch throws");
        } catch (IllegalArgumentException e) {
            ok("seconds size mismatch".equals(e.getMessage()), "route msg3");
        }
        try {
            new BrouterRoute(r.getPoints(), r.getCumulativeMeters(),
                    r.getSeconds(), Collections.emptyList(), 0, 0, StepSource.HINTS);
            ok(false, "route no steps throws");
        } catch (IllegalArgumentException e) {
            ok("route needs at least one step".equals(e.getMessage()), "route msg4");
        }

        // RouteProjector
        RouteProjector rp = RouteProjector.INSTANCE;
        near(rp.corridorMeters(Double.NaN), 35.0, 1e-9, "corridor NaN");
        near(rp.corridorMeters(10), 35.0, 1e-9, "corridor min");
        near(rp.corridorMeters(40), 60.0, 1e-9, "corridor mid");
        near(rp.corridorMeters(1000), 80.0, 1e-9, "corridor max");
        RouteProjector.Fix onRoute = rp.project(30.005, 31.0, r, 0, 120);
        ok(onRoute != null, "project on route");
        near(onRoute.getOffRouteMeters(), 0.0, 1e-6, "project off 0");
        near(onRoute.getRouteMeters(), 556.6, 1e-6, "project routeMeters mid");
        RouteProjector.Fix shifted = RouteProjector.project$default(rp,
                30.005, 31.001, r, 0, 0, 24, null);
        ok(shifted != null, "project shifted");
        near(shifted.getOffRouteMeters(), 96.40594794928373, 0.01,
                "project off golden");
        near(shifted.getLng(), 31.0, 1e-9, "project lng snapped");
        ok(rp.project(Double.NaN, 31, r, 0, 120) == null, "project NaN null");
        ok(rp.offRoute(3, 100, 2.0, 35.0, shifted), "offRoute true");
        ok(!rp.offRoute(2, 100, 2.0, 35.0, shifted), "offRoute consecutive");
        ok(!rp.offRoute(3, 60, 2.0, 35.0, shifted), "offRoute remaining");
        ok(!rp.offRoute(3, 100, 1.4, 35.0, shifted), "offRoute speed");
        ok(!rp.offRoute(3, 100, 2.0, 200.0, shifted), "offRoute corridor");

        // RouteAlternatives
        RouteAlternatives ra = RouteAlternatives.INSTANCE;
        BrouterRoute same = route(0.0);
        BrouterRoute shiftedRoute = route(0.001);
        near(ra.deviationMeters(same, r), 0.0, 1e-6, "deviation same");
        near(ra.deviationMeters(shiftedRoute, r), 96.4, 0.5, "deviation shifted");
        ok(!ra.isDistinct(same, r), "isDistinct same");
        ok(ra.isDistinct(shiftedRoute, r), "isDistinct shifted");
        List kept = ra.keep(Arrays.asList(same, shiftedRoute, route(0.002),
                route(0.003)), r);
        ok(kept.size() == 2, "keep max chips");
        ok(kept.get(0) == shiftedRoute, "keep first distinct");
        LatLng at0 = ra.pointAt(r, 0);
        near(at0.getLat(), 30.0, 1e-9, "pointAt start lat");
        LatLng atMid = ra.pointAt(r, 556.6);
        near(atMid.getLat(), 30.005, 1e-9, "pointAt mid lat");
        LatLng atEnd = ra.pointAt(r, 99999);
        near(atEnd.getLat(), 30.01, 1e-9, "pointAt end lat");
        // minutesDelta: effSec افتراضي 5.5 م/ث
        BrouterRoute longRoute = new BrouterRoute(r.getPoints(),
                r.getCumulativeMeters(), r.getSeconds(), r.getSteps(),
                3300.0, 600.0, StepSource.GEOMETRY);
        ok(ra.minutesDelta(longRoute, 540.0) == 1, "minutesDelta +1");
        ok(ra.minutesDelta(longRoute, 600.0) == 0, "minutesDelta 0");
        ok(ra.minutesDelta(longRoute, 660.0) == -1, "minutesDelta -1");
        ok("مسار بديل · \u200e+2 د · 2 كم".equals(ra.label(2, "2 كم")), "label +");
        ok("مسار بديل · \u200e\u22122 د · 2 كم".equals(ra.label(-2, "2 كم")), "label -");
        ok("مسار بديل · نفس الوقت · 2 كم".equals(ra.label(0, "2 كم")), "label 0");

        // RouteNamer
        RouteNamer rn = RouteNamer.INSTANCE;
        LatLng namedAt = rn.pointAt(r, 278.3);
        near(namedAt.getLat(), 30.0025, 1e-9, "namer pointAt");
        final List seen = new ArrayList();
        Function2 lookup = new Function2() {
            public Object invoke(Object lat, Object lng) {
                seen.add(lat);
                return "شارع مسمى";
            }
        };
        // خطوات r: DEPART/ARRIVE بس، فلا تسمية ويرجع نفس المسار
        BrouterRoute unnamed = RouteNamer.named$default(rn, r, 0.0, lookup, 2, null);
        ok(unnamed == r, "named depart/arrive untouched");
        ok(seen.isEmpty(), "named lookup not called");
        List steps3 = Arrays.asList(
                new RouteStep(0.0, 100.0, 10.0,
                        new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null, null)),
                new RouteStep(100.0, 456.6, 10.0,
                        new Maneuver(ManeuverType.TURN, TurnSide.RIGHT, null, null)),
                new RouteStep(556.6, 556.6, 20.0,
                        new Maneuver(ManeuverType.ARRIVE, TurnSide.NONE, null, null)));
        BrouterRoute r3 = new BrouterRoute(r.getPoints(), r.getCumulativeMeters(),
                r.getSeconds(), steps3, 1113.2, 40.0, StepSource.GEOMETRY);
        BrouterRoute named = rn.named(r3, 30.0, lookup);
        ok(named != r3, "named new route");
        ok("شارع مسمى".equals(
                ((RouteStep) named.getSteps().get(1)).getManeuver().getRoadName()),
                "named roadName");
        ok(seen.size() == 1, "named lookup once");
        Function2 failing = new Function2() {
            public Object invoke(Object lat, Object lng) {
                throw new RuntimeException("boom");
            }
        };
        ok(rn.named(r3, 30.0, failing) == r3, "named failing lookup untouched");
        Function2 blank = new Function2() {
            public Object invoke(Object lat, Object lng) { return "  "; }
        };
        ok(rn.named(r3, 30.0, blank) == r3, "named blank untouched");

        // BrouterAssets plan/ensure/isReady بمصدر وهمي
        final java.util.Map assets = new java.util.HashMap();
        assets.put("brouter/segments4/E30_N30.rd5", "tile-data".getBytes("UTF-8"));
        assets.put("brouter/profiles2/car-eco.brf", "profile".getBytes("UTF-8"));
        assets.put("brouter/profiles2/lookups.dat", "lookups".getBytes("UTF-8"));
        BrouterAssets.AssetSource fake = new BrouterAssets.AssetSource() {
            public List list(String directory) {
                List out = new ArrayList();
                for (Object k : assets.keySet()) {
                    String key = (String) k;
                    if (key.startsWith(directory + "/")) {
                        out.add(key.substring(directory.length() + 1));
                    }
                }
                return out;
            }
            public InputStream open(String name) {
                byte[] data = (byte[]) assets.get(name);
                if (data == null) throw new RuntimeException("missing " + name);
                return new ByteArrayInputStream(data);
            }
        };
        File work = Files.createTempDirectory("brouter145").toFile();
        BrouterAssets.Plan plan = BrouterAssets.INSTANCE.plan(fake, work);
        ok(plan.getFiles().size() == 3, "plan files");
        ok("1:1".equals(plan.getMarker()), "plan marker");
        ok(!BrouterAssets.INSTANCE.isReady(work), "isReady before");
        final List progress = new ArrayList();
        File ensured = BrouterAssets.INSTANCE.ensure(fake, work, new Function1() {
            public Object invoke(Object v) { progress.add(v); return null; }
        });
        ok(ensured == work, "ensure returns workDir");
        ok(BrouterAssets.INSTANCE.isReady(work), "isReady after");
        ok(new File(work, "segments4/E30_N30.rd5").length() == 9, "tile copied");
        ok(new File(work, "profiles2/car-eco.brf").isFile(), "profile copied");
        ok(progress.get(progress.size() - 1).equals(100), "ensure progress 100");
        // ensure تاني: كامل فتقدم 100 بس
        progress.clear();
        BrouterAssets.ensure$default(BrouterAssets.INSTANCE, fake, work, null, 4, null);
        ok(BrouterAssets.INSTANCE.isReady(work), "ensure$default ready");
        // plan بلا بلاطات يرمي
        BrouterAssets.AssetSource empty = new BrouterAssets.AssetSource() {
            public List list(String d) { return Collections.emptyList(); }
            public InputStream open(String n) { return new ByteArrayInputStream(new byte[0]); }
        };
        try {
            BrouterAssets.INSTANCE.plan(empty, work);
            ok(false, "plan empty throws");
        } catch (IllegalArgumentException e) {
            ok(e.getMessage().contains("no routing tiles"), "plan empty msg");
        }

        // BrouterEngine: مش جاهز بأسبابه
        File emptyDir = Files.createTempDirectory("engine145").toFile();
        BrouterEngine engine = new BrouterEngine(emptyDir);
        ok(!engine.isReady(), "engine not ready");
        BrouterEngine.Result res = BrouterEngine.route$default(engine,
                new LatLng(30, 31), new LatLng(30.01, 31), 0L, 4, null);
        ok(res instanceof BrouterEngine.Result.Failed, "engine failed type");
        ok("no-segments-dir".equals(
                ((BrouterEngine.Result.Failed) res).getReason()),
                "engine no-segments-dir");
        new File(emptyDir, "segments4").mkdirs();
        res = engine.route(new LatLng(30, 31), new LatLng(30.01, 31), 1000L);
        ok("no-tiles".equals(((BrouterEngine.Result.Failed) res).getReason()),
                "engine no-tiles");
        Files.write(new File(emptyDir, "segments4/x.rd5").toPath(),
                new byte[]{1});
        res = engine.route(new LatLng(30, 31), new LatLng(30.01, 31), 1000L);
        ok("no-profile".equals(((BrouterEngine.Result.Failed) res).getReason()),
                "engine no-profile");

        // OsrmEngine Companion بقايا
        near(OsrmEngine.Companion.distanceMeters(new LatLng(30, 31),
                new LatLng(30.01, 31)), 1111.9492664462255, 1e-6,
                "companion haversine");
        near(OsrmEngine.Companion.distanceMeters(new LatLng(30, 31),
                new LatLng(30, 31)), 0.0, 1e-9, "companion zero");
        ok(OsrmEngine.Companion.defaultClient() != null, "companion client");

        // SpeedModel: synchronized على الدوال الـ12
        String[] sm = {"applyState", "effSec", "feedFix", "init", "roadBetween",
                "roadMeters", "roadMetersByPin", "setMatrix", "setRoadMeters",
                "setRoadMetersByPin", "setRoadProgress", "setRoadRemaining"};
        for (String name : sm) {
            boolean found = false;
            for (Method m : SpeedModelView.class.getDeclaredMethods()) {
                if (m.getName().equals(name)) {
                    found = Modifier.isSynchronized(m.getModifiers())
                            && Modifier.isStatic(m.getModifiers());
                }
            }
            ok(found, "SpeedModel synchronized " + name);
        }
        near(SpeedModel.effSec(55.0), 10.0, 1e-9, "SpeedModel effSec default");

        // توقيعات synthetic
        ok(RouteBuilderSource.class.getMethod("build$default", RouteBuilder.class,
                List.class, List.class, double.class, int.class, Object.class) != null,
                "build$default sig");
        ok(BrouterAssetsSource.class.getMethod("ensure$default", BrouterAssets.class,
                BrouterAssets.AssetSource.class, File.class, Function1.class,
                int.class, Object.class) != null, "ensure$default sig");
        ok(BrouterEngineSource.class.getMethod("route$default", BrouterEngine.class,
                LatLng.class, LatLng.class, long.class, int.class, Object.class) != null,
                "route$default sig");
        ok(RouteProjectorSource.class.getMethod("project$default", RouteProjector.class,
                double.class, double.class, BrouterRoute.class, int.class,
                int.class, int.class, Object.class) != null, "project$default sig");
        ok(RouteNamerSource.class.getMethod("named$default", RouteNamer.class,
                BrouterRoute.class, double.class, Function2.class, int.class,
                Object.class) != null, "named$default sig");

        System.out.println("Units18445Test OK " + n + " checks");
    }
}
