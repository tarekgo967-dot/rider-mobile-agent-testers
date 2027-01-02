import dev.togo.rider.offlinemap.EtaFmt;
import dev.togo.rider.offlinemap.LocalTileArchive;
import dev.togo.rider.offlinemap.NavBgService;
import dev.togo.rider.offlinemap.WayNameIndex;
import dev.togo.rider.offlinemap.nav.NavCamera;
import dev.togo.rider.offlinemap.nav.NavDestination;
import dev.togo.rider.offlinemap.nav.NavRunner;
import dev.togo.rider.offlinemap.nav.RouteWindow;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** اختبار وحدات 18451: NavRunner+Failure+Companion وWayNameIndex
 * وNavBgService وRouteWindow وEtaFmt وNavCamera. قيم ذهبية من
 * smali؛ NavRunner/NavBgService لا يُنشآن هنا (Handler/Service
 * في android.jar stub) — توقيعاتهما هنا وبوابة Revyl للحي. */
public class Units18451Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static void close(double a, double b, String name) {
        ok(Math.abs(a - b) < 1e-9, name + " expected=" + b + " actual=" + a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(NavRunner.class.getSuperclass() == java.lang.Object.class, "NavRunner wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.nav.NavRunner$Companion").getSuperclass() == java.lang.Object.class, "NavRunner Companion wrapper");
        ok(NavRunner.Failure.class.getSuperclass() == java.lang.Object.class, "Failure wrapper");
        ok(NavRunner.Failure.Busy.class.getSuperclass() == dev.togo.rider.offlinemap.nav.NavRunner.Failure.class, "Busy wrapper");
        ok(NavRunner.Failure.NoDestination.class.getSuperclass() == dev.togo.rider.offlinemap.nav.NavRunner.Failure.class, "NoDestination wrapper");
        ok(NavRunner.Failure.NoFix.class.getSuperclass() == dev.togo.rider.offlinemap.nav.NavRunner.Failure.class, "NoFix wrapper");
        ok(NavRunner.Failure.NoRoute.class.getSuperclass() == dev.togo.rider.offlinemap.nav.NavRunner.Failure.class, "NoRoute wrapper");
        ok(WayNameIndex.class.getSuperclass() == java.lang.Object.class, "WayNameIndex wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.WayNameIndex$Companion").getSuperclass() == java.lang.Object.class, "WayName Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.WayNameIndex$Proto").getSuperclass() == java.lang.Object.class, "Proto wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.WayNameIndex$NamedRoad").getSuperclass() == java.lang.Object.class, "NamedRoad wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.WayNameIndex$DecodedTile").getSuperclass() == java.lang.Object.class, "DecodedTile wrapper");
        ok(NavBgService.class.getSuperclass() == android.app.Service.class, "NavBgService wrapper");
        ok(dev.togo.rider.offlinemap.NavBgService.class.getSuperclass() == android.app.Service.class, "NavBgService Service");
        ok(android.location.LocationListener.class.isAssignableFrom(NavBgService.class), "NavBgService LocationListener");
        ok(RouteWindow.class.getSuperclass() == java.lang.Object.class, "RouteWindow wrapper");
        ok(EtaFmt.class.getSuperclass() == java.lang.Object.class, "EtaFmt wrapper");
        ok(NavCamera.class.getSuperclass() == java.lang.Object.class, "NavCamera wrapper");

        // ثوابت وINSTANCE
        eq(NavRunner.TAG, "NavRunner", "NavRunner TAG");
        ok(NavRunner.OSRM_SLOW_MS == 4000L, "OSRM_SLOW_MS");
        eq(WayNameIndex.TAG, "WayNameIndex", "WayName TAG");
        ok(WayNameIndex.CACHE_TILES == 64, "CACHE_TILES");
        close(WayNameIndex.DEFAULT_RADIUS_METERS, 40.0, "DEFAULT_RADIUS");
        close(WayNameIndex.EARTH_CIRCUMFERENCE_METERS, 4.0075016686E7, "EARTH");
        eq(WayNameIndex.LAYER_ROADS, "transportation", "LAYER_ROADS");
        eq(WayNameIndex.LAYER_ROAD_NAMES, "transportation_name", "LAYER_ROAD_NAMES");
        eq(Arrays.toString(WayNameIndex.access$getZOOMS$cp()), "[16, 15, 14]", "ZOOMS");
        close(RouteWindow.AHEAD_METERS, 3000.0, "AHEAD_METERS");
        ok(RouteWindow.INSTANCE != null && RouteWindow.INSTANCE.getClass() == RouteWindow.class, "RouteWindow INSTANCE");
        ok(NavCamera.INSTANCE != null && NavCamera.INSTANCE.getClass() == NavCamera.class, "NavCamera INSTANCE");
        ok(Modifier.isPublic(RouteWindow.class.getDeclaredConstructor().getModifiers()), "RouteWindow public ctor (18483 raise)");
        ok(Modifier.isPublic(NavCamera.class.getDeclaredConstructor().getModifiers()), "NavCamera public ctor (18483 raise)");
        ok(Modifier.isPublic(NavBgService.class.getDeclaredConstructor().getModifiers()), "NavBgService public ctor");
        ok(Modifier.isPublic(EtaFmt.class.getDeclaredConstructor().getModifiers()), "EtaFmt public ctor");
        ok(Modifier.isPublic(WayNameIndex.class.getDeclaredConstructor(LocalTileArchive.class).getModifiers()), "WayNameIndex public ctor");
        ok(Modifier.isAbstract(NavRunner.Failure.class.getModifiers()), "Failure abstract");
        ok(Modifier.isPrivate(NavRunner.Failure.class.getDeclaredConstructor(String.class, String.class).getModifiers()), "Failure private ctor");

        // توقيعات مكشوفة حرفية
        ok(NavRunner.class.getMethod("start", NavDestination.class).getReturnType() == boolean.class, "start sig");
        ok(NavRunner.class.getMethod("release") != null, "release sig");
        ok(NavRunner.class.getMethod("access$getOnStarted$p", NavRunner.class).getReturnType() == kotlin.jvm.functions.Function4.class, "access onStarted sig");
        ok(NavRunner.class.getMethod("access$getOnFailed$p", NavRunner.class).getReturnType() == kotlin.jvm.functions.Function2.class, "access onFailed sig");
        ok(WayNameIndex.class.getMethod("nameAt", double.class, double.class, double.class).getReturnType() == String.class, "nameAt sig");
        ok(WayNameIndex.class.getMethod("nameAt$default", WayNameIndex.class, double.class, double.class, double.class, int.class, Object.class).getReturnType() == String.class, "nameAt$default sig");
        ok(NavBgService.class.getMethod("setUiPaused", boolean.class) != null, "setUiPaused sig");
        ok(NavBgService.class.getMethod("onBind", android.content.Intent.class).getReturnType() == android.os.IBinder.class, "onBind sig");
        ok(NavBgService.class.getMethod("onStartCommand", android.content.Intent.class, int.class, int.class).getReturnType() == int.class, "onStartCommand sig");
        ok(NavBgService.class.getMethod("onLocationChanged$orig112", android.location.Location.class) != null, "orig112 sig");
        ok(NavBgService.class.getField("instance").getType() == NavBgService.class, "instance field");
        ok(RouteWindow.class.getMethod("ahead", BrouterRoute.class, double.class, double.class).getReturnType() == List.class, "ahead sig");
        ok(RouteWindow.class.getMethod("ahead$default", RouteWindow.class, BrouterRoute.class, double.class, double.class, int.class, Object.class).getReturnType() == List.class, "ahead$default sig");
        ok(RouteWindow.class.getMethod("pointAt", BrouterRoute.class, double.class).getReturnType() == LatLng.class, "pointAt sig");
        ok(RouteWindow.class.getMethod("lengthMeters", List.class).getReturnType() == double.class, "lengthMeters sig");
        ok(NavCamera.class.getMethod("paddingFor", int.class, int.class, float.class).getReturnType() == NavCamera.Padding.class, "paddingFor sig");
        ok(NavCamera.class.getMethod("bearing", double.class, double.class, double.class, double.class).getReturnType() == double.class, "bearing sig");

        // Failure سلوك ذهبي
        eq(new NavRunner.Failure.Busy().getCode(), "busy", "Busy code");
        eq(new NavRunner.Failure.Busy().getMessage(), "فيه توجيه شغال بالفعل", "Busy message");
        eq(new NavRunner.Failure.NoDestination().getCode(), "no-destination", "NoDestination code");
        eq(new NavRunner.Failure.NoDestination().getMessage(), "مفيش محطة للتوجيه", "NoDestination message");
        eq(new NavRunner.Failure.NoFix().getCode(), "no-fix", "NoFix code");
        eq(new NavRunner.Failure.NoFix().getMessage(), "بانتظار إشارة GPS", "NoFix message");
        NavRunner.Failure.NoRoute noRoute = new NavRunner.Failure.NoRoute("crash");
        eq(noRoute.getCode(), "no-route", "NoRoute code");
        eq(noRoute.getMessage(), "مفيش مسار للعنوان ده", "NoRoute message");
        eq(noRoute.getDetail(), "crash", "NoRoute detail");
        ok(noRoute instanceof NavRunner.Failure, "NoRoute instanceof Failure");

        // EtaFmt ذهبي
        eq(EtaFmt.durTxt(0), "1 د", "durTxt 0");
        eq(EtaFmt.durTxt(3600), "1 س", "durTxt hour");
        eq(EtaFmt.durTxt(3660), "1 س 1 د", "durTxt hour min");
        eq(EtaFmt.humanMin(1), "1 دقيقة", "humanMin 1");
        eq(EtaFmt.humanMin(2), "2 دقيقة", "humanMin 2");
        eq(EtaFmt.humanMin(5), "5 دقائق", "humanMin 5");
        eq(EtaFmt.humanMin(60), "ساعة", "humanMin 60");
        eq(EtaFmt.humanMin(120), "ساعتين", "humanMin 120");
        eq(EtaFmt.humanMin(180), "3 ساعات", "humanMin 180");
        eq(EtaFmt.humanMin(660), "11 ساعة", "humanMin 660");
        eq(EtaFmt.humanMin(61), "ساعة ودقيقة", "humanMin 61");
        eq(EtaFmt.kmTxt(500), "500 م", "kmTxt m");
        eq(EtaFmt.kmTxt(1500), "1.5 كم", "kmTxt km");
        eq(EtaFmt.sheetTxt(3600, 1500), "ساعة · 1.5 كم", "sheetTxt");
        eq(EtaFmt.sheetTxt(0, 100), "", "sheetTxt empty");

        // NavCamera ذهبي
        close(NavCamera.INSTANCE.zoomFor(0, 0), 17.5, "zoomFor slow near");
        close(NavCamera.INSTANCE.zoomFor(20, 200), 16.0, "zoomFor fast far");
        close(NavCamera.INSTANCE.zoomFor(Double.NaN, Double.NaN), 17.2, "zoomFor nan");
        close(NavCamera.INSTANCE.smoothZoom(16, 17, 1), 17.0, "smoothZoom");
        close(NavCamera.INSTANCE.bearing(30, 31, 31, 31), 0.0, "bearing north");
        ok(Math.abs(NavCamera.INSTANCE.bearing(30, 31, 30, 32) - 89.75) < 0.01, "bearing east");
        close(NavCamera.INSTANCE.smoothBearing(350, 10, 1, 5), 10.0, "smoothBearing wrap");
        close(NavCamera.INSTANCE.smoothBearing(350, 10, 1, 0.5), 350.0, "smoothBearing slow");
        NavCamera.Padding padding = NavCamera.INSTANCE.paddingFor(1000, 600, 2.0f);
        ok(padding.getTop() == 400 && padding.getBottom() == 420
           && padding.getLeft() == 0 && padding.getRight() == 0, "paddingFor values");

        // RouteWindow ذهبي
        BrouterRoute route = new BrouterRoute(
            Arrays.asList(new LatLng(30, 31), new LatLng(30.01, 31)),
            new double[]{0, 1000}, new double[]{0, 100},
            Collections.singletonList(new RouteStep(0, 1000, 100,
                new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null, null))),
            1000, 100, StepSource.HINTS);
        LatLng mid = RouteWindow.INSTANCE.pointAt(route, 500);
        close(mid.getLat(), 30.005, "pointAt lat");
        close(mid.getLng(), 31.0, "pointAt lng");
        List ahead = RouteWindow.ahead$default(RouteWindow.INSTANCE, route, 0, 0, 4, null);
        ok(ahead.size() == 2, "ahead$default size");
        ok(RouteWindow.INSTANCE.ahead(route, 0, 500).size() == 2, "ahead 500 size");
        ok(RouteWindow.INSTANCE.lengthMeters(Arrays.asList(
            new LatLng(30, 31), new LatLng(30, 31))) == 0.0, "lengthMeters zero");

        // WayNameIndex: بلا بلاطة يرجع null، وProto/NamedRoad ذهبي
        WayNameIndex index = new WayNameIndex(new LocalTileArchive(minimalArchiveFile()));
        eq(index.nameAt(30, 31, 40), null, "nameAt no tile");
        eq(WayNameIndex.nameAt$default(index, 30, 31, 0, 4, null), null, "nameAt$default no tile");
        Class protoClass = Class.forName("dev.togo.rider.offlinemap.WayNameIndex$Proto");
        Constructor protoCtor = protoClass.getDeclaredConstructor(byte[].class);
        protoCtor.setAccessible(true);
        Object proto = protoCtor.newInstance(new byte[]{(byte) 0x96, 0x01});
        Method varint = protoClass.getMethod("varint");
        eq(varint.invoke(proto), Long.valueOf(150), "Proto varint 150");
        Class roadClass = Class.forName("dev.togo.rider.offlinemap.WayNameIndex$NamedRoad");
        Constructor roadCtor = roadClass.getDeclaredConstructor(String.class, List.class);
        roadCtor.setAccessible(true);
        Object road = roadCtor.newInstance("شارع", Collections.singletonList(new double[]{0, 0, 10, 0}));
        eq(roadClass.getMethod("getName").invoke(road), "شارع", "NamedRoad name");
        close(((Double) roadClass.getMethod("distanceUnitsTo", double.class, double.class)
            .invoke(road, 5.0, 3.0)).doubleValue(), 3.0, "NamedRoad distance");
        Class companionClass = Class.forName("dev.togo.rider.offlinemap.WayNameIndex$Companion");
        Constructor companionCtor = companionClass.getDeclaredConstructor(
            kotlin.jvm.internal.DefaultConstructorMarker.class);
        companionCtor.setAccessible(true);
        Object companion = companionCtor.newInstance(new Object[]{null});
        eq(Arrays.toString((int[]) companionClass.getMethod("getZOOMS").invoke(companion)),
           "[16, 15, 14]", "Companion getZOOMS");

        // setUiPaused بلا instance لا يفعل شيئًا
        NavBgService.setUiPaused(false);
        NavBgService.setUiPaused(true);
        ok(NavBgService.instance == null, "NavBgService instance null");

        System.out.println("Units18451Test OK " + n + " checks");
    }

    // 18485: كان في stub LocalTileArchive لاختبار فقط
    static java.io.File minimalArchiveFile() {
        try {
            java.io.ByteArrayOutputStream dir =
                    new java.io.ByteArrayOutputStream();
            java.util.zip.GZIPOutputStream gzip =
                    new java.util.zip.GZIPOutputStream(dir);
            gzip.write(new byte[]{1, 0, 1, 1, 1});
            gzip.close();
            byte[] directory = dir.toByteArray();
            byte[] header = new byte[127];
            System.arraycopy("PMTiles".getBytes("UTF-8"), 0,
                    header, 0, 7);
            header[7] = 3;
            java.nio.ByteBuffer buffer =
                    java.nio.ByteBuffer.wrap(header)
                    .order(java.nio.ByteOrder.LITTLE_ENDIAN);
            buffer.putLong(8, 127L);
            buffer.putLong(16, directory.length);
            buffer.putLong(40, 127L + directory.length);
            buffer.putLong(48, 1L);
            buffer.putLong(56, 127L + directory.length);
            buffer.putLong(64, 1L);
            header[97] = 2; header[98] = 2; header[99] = 1;
            java.io.File file = java.io.File.createTempFile(
                    "stub-archive", ".pmtiles");
            java.io.FileOutputStream out =
                    new java.io.FileOutputStream(file);
            out.write(header); out.write(directory);
            out.write(0); out.close();
            return file;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
