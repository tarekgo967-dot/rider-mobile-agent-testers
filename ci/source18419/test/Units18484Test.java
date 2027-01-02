import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import kotlin.Result.Companion;
import java.lang.reflect.*;

/** اختبار وحدات 18484: هيكل MainActivity الأخير في
 * MainActivitySource (حقول 149 + ctor/clinit + Companion).
 * انعكاس بلا تهيئة كلاس (لا clinit ولا Activity في JVM):
 * الأب ComponentActivity، الحقول بأسمائها/أنواعها/أعلامها
 * (private ‏144 صارت protected موثقًا، public ‏5 كما هي)،
 * كونستركتور protected وحيد، صفر طرق معلنة، وgenerics
 * ‏heldReturns/arrivalCandidates. إنشاء Activity الحي
 * وبوابة المحاكي لاحقًا. */
public class Units18484Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }

    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName(
                "dev.togo.rider.source18419.MainActivitySource", false,
                Units18484Test.class.getClassLoader());
        ok(c.getSuperclass().getName().equals(
                "androidx.activity.ComponentActivity"), "super ComponentActivity");
        ok(!Modifier.isFinal(c.getModifiers())
                && Modifier.isPublic(c.getModifiers()), "class public non-final");
        ok(c.getDeclaredFields().length == 149, "fields 149");
        ok(c.getDeclaredMethods().length == 0, "no declared methods");
        ok(c.getDeclaredConstructors().length == 1, "one ctor");
        Constructor<?> ctor = c.getDeclaredConstructor();
        ok(Modifier.isProtected(ctor.getModifiers()), "ctor protected");
        Class<?> w = Class.forName(
                "dev.togo.rider.offlinemap.MainActivity", false,
                Units18484Test.class.getClassLoader());
        ok(w.getSuperclass() == c, "MainActivity stub extends source");
        { java.lang.reflect.Field fld = c.getDeclaredField("Companion");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MainActivity$Companion.class && java.lang.reflect.Modifier.isPublic(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field Companion"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("FOLLOW_ZOOM");
          int m = fld.getModifiers();
          ok(fld.getType() == double.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field FOLLOW_ZOOM"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("LOCATE_ZOOM");
          int m = fld.getModifiers();
          ok(fld.getType() == double.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field LOCATE_ZOOM"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("LOCATION_REQUEST");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field LOCATION_REQUEST"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("MAP_DOWNLOAD_STALL_MS");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field MAP_DOWNLOAD_STALL_MS"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("NAV_Z");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field NAV_Z"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("NOTIF_REQUEST");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field NOTIF_REQUEST"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("SCOPE_RETRY_LIMIT");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field SCOPE_RETRY_LIMIT"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("STARTUP_TIMEOUT_MS");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field STARTUP_TIMEOUT_MS"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("TAG");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isPublic(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field TAG"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("WATCHDOG_MS");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field WATCHDOG_MS"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("currentOrder");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.OrdersPage$Order.class && java.lang.reflect.Modifier.isPublic(m) && java.lang.reflect.Modifier.isStatic(m), "field currentOrder"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("DATA_TAG");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field DATA_TAG"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("MAP_REGION_LAT_MAX");
          int m = fld.getModifiers();
          ok(fld.getType() == double.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field MAP_REGION_LAT_MAX"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("MAP_REGION_LAT_MIN");
          int m = fld.getModifiers();
          ok(fld.getType() == double.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field MAP_REGION_LAT_MIN"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("MAP_REGION_LNG_MAX");
          int m = fld.getModifiers();
          ok(fld.getType() == double.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field MAP_REGION_LNG_MAX"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("MAP_REGION_LNG_MIN");
          int m = fld.getModifiers();
          ok(fld.getType() == double.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field MAP_REGION_LNG_MIN"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("about");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.AboutPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field about"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("account");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.AccountPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field account"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("activeOrderIds");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field activeOrderIds"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("activityStartMs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field activityStartMs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("adminWorkNow");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field adminWorkNow"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("archiveMs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field archiveMs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("arrivalCandidates");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.HashMap.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field arrivalCandidates"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("assignmentsPage");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.AssignmentsPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field assignmentsPage"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("authExpiredShown");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field authExpiredShown"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("backPresses");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field backPresses"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("canOperate");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field canOperate"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("canOperateNow");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.Boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field canOperateNow"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("canStartNow");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field canStartNow"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("card");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.UpdateCardView.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field card"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("coverageInside");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field coverageInside"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("currentDestination");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.nav.NavDestination.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field currentDestination"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("currentOrderId");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field currentOrderId"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("defaultCameraApplied");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field defaultCameraApplied"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("defaultCameraReapplied");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field defaultCameraReapplied"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("deliveryLog");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field deliveryLog"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("demoOrderRow");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.OrdersPage$Order.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field demoOrderRow"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("dest");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.DestinationSheet.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field dest"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("firstFullFrameNs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isVolatile(m), "field firstFullFrameNs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("followLogs");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field followLogs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("followRider");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isVolatile(m), "field followRider"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("followSkips");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field followSkips"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("heldReturns");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field heldReturns"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("home");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.HomeOverlay.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field home"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("jwtTick");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MainActivity$jwtTick$1.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field jwtTick"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("jwtTicker");
          int m = fld.getModifiers();
          ok(fld.getType() == android.os.Handler.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field jwtTicker"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("lastBackPress");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field lastBackPress"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("lastMapProgressMs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isVolatile(m), "field lastMapProgressMs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("lastNear");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.Boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field lastNear"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("lastRouteGeometry");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field lastRouteGeometry"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("lastState");
          int m = fld.getModifiers();
          ok(fld.getType() == org.json.JSONObject.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field lastState"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("legsBusy");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field legsBusy"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("legsPending");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field legsPending"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("location");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.LocationSource.class && java.lang.reflect.Modifier.isPublic(m) && !java.lang.reflect.Modifier.isStatic(m), "field location"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("locationDot");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.LocationDot.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field locationDot"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("loginPage");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.LoginPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field loginPage"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("mapDownloading");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isVolatile(m), "field mapDownloading"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("mapInstaller");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MapInstaller.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field mapInstaller"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("mapRef");
          int m = fld.getModifiers();
          ok(fld.getType() == org.maplibre.android.maps.MapLibreMap.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field mapRef"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("mapRefreshed");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.concurrent.atomic.AtomicBoolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field mapRefreshed"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("mapStarted");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field mapStarted"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("markers");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MapMarkers.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field markers"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("menu");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MenuDrawer.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field menu"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("navOverlay");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.nav.NavOverlay.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field navOverlay"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("navRunner");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.nav.NavRunner.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field navRunner"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("navSession");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.nav.NavSession.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field navSession"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("navTick");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MainActivity$navTick$1.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field navTick"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("navTicker");
          int m = fld.getModifiers();
          ok(fld.getType() == android.os.Handler.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field navTicker"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("newOrderAlert");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.NewOrderAlert.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field newOrderAlert"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("notificationItems");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field notificationItems"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("notificationPanelView");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.NotificationPanel.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field notificationPanelView"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("notificationsLoadedOnce");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.concurrent.atomic.AtomicBoolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field notificationsLoadedOnce"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("notificationsPage");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.NotificationsPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field notificationsPage"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("openShiftId");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field openShiftId"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersAdmin");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersAdmin"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersDate");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.Calendar.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersDate"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersError");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersError"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersFilter");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.OrdersPage.Filter.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersFilter"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersLoadedFrom");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersLoadedFrom"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersPage");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.OrdersPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersPage"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersPageIndex");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersPageIndex"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersReading");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersReading"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ordersRetried");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ordersRetried"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("outsideCloseAt");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field outsideCloseAt"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("outsideCloseWhich");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field outsideCloseWhich"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("performanceRating");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.Integer.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field performanceRating"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("plannedOrdersCount");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field plannedOrdersCount"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("processStartMs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field processStartMs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("profile");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.ProfilePage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field profile"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("rating");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.RatingPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field rating"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ratingJson");
          int m = fld.getModifiers();
          ok(fld.getType() == org.json.JSONObject.class && java.lang.reflect.Modifier.isPublic(m) && !java.lang.reflect.Modifier.isStatic(m), "field ratingJson"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ratingRecord");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ratingRecord"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ratingScore");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ratingScore"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ratingShift");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ratingShift"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("ratingWork");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field ratingWork"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("readPoll");
          int m = fld.getModifiers();
          ok(fld.getType() == android.os.Handler.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field readPoll"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("readPollTick");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.MainActivity$readPollTick$1.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field readPollTick"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("refreshAsked");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field refreshAsked"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("refreshBefore");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.Set.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field refreshBefore"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("rendererMs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field rendererMs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("rendererReady");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field rendererReady"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("reroutePending");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field reroutePending"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("resumed");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field resumed"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("returnPrompt");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.ReturnPointPrompt.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field returnPrompt"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("rewardDialog");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.RewardDialog.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field rewardDialog"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("rewardShownIds");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.Set.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field rewardShownIds"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("root");
          int m = fld.getModifiers();
          ok(fld.getType() == android.widget.FrameLayout.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field root"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routeHold");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routeHold"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routeHoldStatus");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routeHoldStatus"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routeOriginRetryAt");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routeOriginRetryAt"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routePlan");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.RouteLegs$Plan.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routePlan"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routePlanHasOrigin");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routePlanHasOrigin"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routePlanSig");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routePlanSig"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routeWaitReason");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routeWaitReason"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("routeWaitUntil");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field routeWaitUntil"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("scopeDeniedShown");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field scopeDeniedShown"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("scopeRetry");
          int m = fld.getModifiers();
          ok(fld.getType() == android.os.Handler.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field scopeRetry"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("scopeRetryCount");
          int m = fld.getModifiers();
          ok(fld.getType() == int.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field scopeRetryCount"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("scopeRetryPending");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field scopeRetryPending"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("settings");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.SettingsPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field settings"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("shiftCardCheckedAtMillis");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field shiftCardCheckedAtMillis"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("shiftCardEndMillis");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field shiftCardEndMillis"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("shiftCardServerNowMillis");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field shiftCardServerNowMillis"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("shiftCardStartMillis");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field shiftCardStartMillis"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("shiftStartsAtMillis");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field shiftStartsAtMillis"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("signingCert");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field signingCert"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("signingHistory");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field signingHistory"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("source");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.BundledMapSource.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field source"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("splash");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.StartupSplashView.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field splash"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("startInFlight");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isVolatile(m), "field startInFlight"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("started");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field started"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("startupFailed");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field startupFailed"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("startupHistory");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field startupHistory"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("startupInfo");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.String.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field startupInfo"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("startupTimeline");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field startupTimeline"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("stopOrders");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.List.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field stopOrders"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("styleMs");
          int m = fld.getModifiers();
          ok(fld.getType() == long.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field styleMs"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("styleReady");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field styleReady"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("successMonth");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.Integer.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field successMonth"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("successTotal");
          int m = fld.getModifiers();
          ok(fld.getType() == java.lang.Integer.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field successTotal"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("support");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.SupportPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field support"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("supportSheet");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.SupportSheet.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field supportSheet"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("tourAsked");
          int m = fld.getModifiers();
          ok(fld.getType() == boolean.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field tourAsked"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("tourView");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.Tour.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field tourView"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("updates");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.UpdateController.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field updates"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("view");
          int m = fld.getModifiers();
          ok(fld.getType() == org.maplibre.android.maps.MapView.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field view"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("wallet");
          int m = fld.getModifiers();
          ok(fld.getType() == dev.togo.rider.offlinemap.WalletPage.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m), "field wallet"); }
        { java.lang.reflect.Field fld = c.getDeclaredField("worker");
          int m = fld.getModifiers();
          ok(fld.getType() == java.util.concurrent.ExecutorService.class && java.lang.reflect.Modifier.isProtected(m) && !java.lang.reflect.Modifier.isStatic(m) && java.lang.reflect.Modifier.isFinal(m), "field worker"); }
        ok(c.getDeclaredField("heldReturns").getGenericType().toString()
                .contains("kotlin.Pair<java.lang.String, java.lang.String>"),
                "heldReturns generic");
        ok(c.getDeclaredField("arrivalCandidates").getGenericType().toString()
                .contains("java.util.HashMap<java.lang.String, java.lang.Long>"),
                "arrivalCandidates generic");
        ok(c.getDeclaredField("Companion").getType().getName().equals(
                "dev.togo.rider.offlinemap.MainActivity$Companion"),
                "Companion type");
        System.out.println("Units18484Test OK " + n);
    }
}
