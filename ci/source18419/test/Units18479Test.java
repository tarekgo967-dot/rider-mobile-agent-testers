import dev.togo.rider.source18419.MainActivityNavSource;
import dev.togo.rider.source18419.MainActivitySessionSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18479: جلسة/دخول/شيفت 30 + ملاحة/خريطة
 * مساعدة 31 = 61 method، خام 8,028 سطر smali في tree178.
 * انعكاس: كل method منقولة موجودة في سورسها بنفس التوقيع
 * (self أول وسيط لغير static). أجسام Log/Views/شبكة لا
 * تستدعى؛ السلوك الحي بوابة محاكي. onLocationFix أُعيد من
 * smali (فشل jadx كليًا). */
public class Units18479Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivityNavSource.class.getDeclaredMethod("applyDefaultCamera", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.MapLibreMap.class, String.class) != null, "MainActivityNavSource applyDefaultCamera");
        ok(MainActivityNavSource.class.getDeclaredMethod("applyMapCreditMargins", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource applyMapCreditMargins");
        ok(MainActivitySessionSource.class.getDeclaredMethod("attemptLogin", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LoginPage.class, String.class, String.class) != null, "MainActivitySessionSource attemptLogin");
        ok(MainActivitySessionSource.class.getDeclaredMethod("attemptLogin$lambda$62", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class, dev.togo.rider.offlinemap.LoginPage.class) != null, "MainActivitySessionSource attemptLogin$lambda$62");
        ok(MainActivitySessionSource.class.getDeclaredMethod("attemptLogin$lambda$62$lambda$61", dev.togo.rider.offlinemap.AuthClient.Result.class, dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LoginPage.class, String.class) != null, "MainActivitySessionSource attemptLogin$lambda$62$lambda$61");
        ok(MainActivityNavSource.class.getDeclaredMethod("drawPill", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource drawPill");
        ok(MainActivitySessionSource.class.getDeclaredMethod("endShift", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource endShift");
        ok(MainActivitySessionSource.class.getDeclaredMethod("endShift$lambda$90", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivitySessionSource endShift$lambda$90");
        ok(MainActivitySessionSource.class.getDeclaredMethod("endShift$lambda$90$lambda$89", dev.togo.rider.offlinemap.DataApiClient.Outcome.class, dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivitySessionSource endShift$lambda$90$lambda$89");
        ok(MainActivitySessionSource.class.getDeclaredMethod("endShiftGuard498", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource endShiftGuard498");
        ok(MainActivityNavSource.class.getDeclaredMethod("locate", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource locate");
        ok(MainActivityNavSource.class.getDeclaredMethod("mapRegionPadding", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource mapRegionPadding");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053DestinationFor", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Order.class, String.class) != null, "MainActivityNavSource nav053DestinationFor");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053EnsureStartButton", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.OrdersPage.Order.class) != null, "MainActivityNavSource nav053EnsureStartButton");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053ShiftChanged", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityNavSource nav053ShiftChanged");
        ok(MainActivitySessionSource.class.getDeclaredMethod("onAuthExpired", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivitySessionSource onAuthExpired");
        ok(MainActivitySessionSource.class.getDeclaredMethod("onAuthExpired$orig112", dev.togo.rider.offlinemap.MainActivity.class, String.class, String.class) != null, "MainActivitySessionSource onAuthExpired$orig112");
        ok(MainActivityNavSource.class.getDeclaredMethod("onLocationFix", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LocationSource.Fix.class) != null, "MainActivityNavSource onLocationFix");
        ok(MainActivityNavSource.class.getDeclaredMethod("onMapLongPress", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.geometry.LatLng.class) != null, "MainActivityNavSource onMapLongPress");
        ok(MainActivityNavSource.class.getDeclaredMethod("onMapLongPress$lambda$269", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.geometry.LatLng.class, android.content.DialogInterface.class, int.class) != null, "MainActivityNavSource onMapLongPress$lambda$269");
        ok(MainActivityNavSource.class.getDeclaredMethod("onMapLongPress$lambda$270", android.content.DialogInterface.class, int.class) != null, "MainActivityNavSource onMapLongPress$lambda$270");
        ok(MainActivitySessionSource.class.getDeclaredMethod("openLoginDoor", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivitySessionSource openLoginDoor");
        ok(MainActivitySessionSource.class.getDeclaredMethod("performSignOut", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource performSignOut");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce", dev.togo.rider.offlinemap.MainActivity.class, String.class, boolean.class) != null, "MainActivitySessionSource readStateOnce");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$default", dev.togo.rider.offlinemap.MainActivity.class, String.class, boolean.class, int.class, Object.class) != null, "MainActivitySessionSource readStateOnce$default");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73", dev.togo.rider.offlinemap.MainActivity.class, boolean.class) != null, "MainActivitySessionSource readStateOnce$lambda$73");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73$lambda$63", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource readStateOnce$lambda$73$lambda$63");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73$lambda$69", dev.togo.rider.offlinemap.MainActivity.class, boolean.class) != null, "MainActivitySessionSource readStateOnce$lambda$73$lambda$69");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73$lambda$70", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource readStateOnce$lambda$73$lambda$70");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73$lambda$71", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource readStateOnce$lambda$73$lambda$71");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73$lambda$72", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource readStateOnce$lambda$73$lambda$72");
        ok(MainActivitySessionSource.class.getDeclaredMethod("readStateOnce$lambda$73$orig110", dev.togo.rider.offlinemap.MainActivity.class, boolean.class) != null, "MainActivitySessionSource readStateOnce$lambda$73$orig110");
        ok(MainActivityNavSource.class.getDeclaredMethod("rebuildRouteLegs", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource rebuildRouteLegs");
        ok(MainActivityNavSource.class.getDeclaredMethod("rebuildRouteLegs$lambda$145", dev.togo.rider.offlinemap.MainActivity.class, java.util.ArrayList.class, String.class) != null, "MainActivityNavSource rebuildRouteLegs$lambda$145");
        ok(MainActivityNavSource.class.getDeclaredMethod("rebuildRouteLegs$lambda$145$lambda$144", dev.togo.rider.offlinemap.MainActivity.class, String.class, dev.togo.rider.offlinemap.RouteLegs.Plan.class) != null, "MainActivityNavSource rebuildRouteLegs$lambda$145$lambda$144");
        ok(MainActivityNavSource.class.getDeclaredMethod("rebuildRouteLegs$lambda$145$orig110", dev.togo.rider.offlinemap.MainActivity.class, java.util.ArrayList.class, String.class) != null, "MainActivityNavSource rebuildRouteLegs$lambda$145$orig110");
        ok(MainActivityNavSource.class.getDeclaredMethod("rebuildRouteLegs$orig110", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource rebuildRouteLegs$orig110");
        ok(MainActivityNavSource.class.getDeclaredMethod("refreshMapMarkers", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource refreshMapMarkers");
        ok(MainActivityNavSource.class.getDeclaredMethod("requireFreshFix", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityNavSource requireFreshFix");
        ok(MainActivityNavSource.class.getDeclaredMethod("revealMap", dev.togo.rider.offlinemap.MainActivity.class, org.maplibre.android.maps.MapView.class) != null, "MainActivityNavSource revealMap");
        ok(MainActivityNavSource.class.getDeclaredMethod("routeLockGap", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource routeLockGap");
        ok(MainActivitySessionSource.class.getDeclaredMethod("sessionGone", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivitySessionSource sessionGone");
        ok(MainActivitySessionSource.class.getDeclaredMethod("sessionGone$orig112", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivitySessionSource sessionGone$orig112");
        ok(MainActivitySessionSource.class.getDeclaredMethod("showLoginIfNeeded", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource showLoginIfNeeded");
        ok(MainActivitySessionSource.class.getDeclaredMethod("signOut", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivitySessionSource signOut");
        ok(MainActivitySessionSource.class.getDeclaredMethod("signOut", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivitySessionSource signOut");
        ok(MainActivitySessionSource.class.getDeclaredMethod("signOut$lambda$255", android.content.DialogInterface.class, int.class) != null, "MainActivitySessionSource signOut$lambda$255");
        ok(MainActivitySessionSource.class.getDeclaredMethod("signOut$lambda$256", dev.togo.rider.offlinemap.MainActivity.class, android.content.DialogInterface.class, int.class) != null, "MainActivitySessionSource signOut$lambda$256");
        ok(MainActivitySessionSource.class.getDeclaredMethod("touchSession", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivitySessionSource touchSession");
        ok(MainActivitySessionSource.class.getDeclaredMethod("touchSession$lambda$250", dev.togo.rider.offlinemap.MainActivity.class, String.class, android.content.SharedPreferences.class, String.class) != null, "MainActivitySessionSource touchSession$lambda$250");
        ok(MainActivitySessionSource.class.getDeclaredMethod("touchSession$lambda$250$orig110", dev.togo.rider.offlinemap.MainActivity.class, String.class, android.content.SharedPreferences.class, String.class) != null, "MainActivitySessionSource touchSession$lambda$250$orig110");
        ok(MainActivityNavSource.class.getDeclaredMethod("updateCoverageLine", dev.togo.rider.offlinemap.MainActivity.class, double.class, double.class) != null, "MainActivityNavSource updateCoverageLine");
        ok(MainActivityNavSource.class.getDeclaredMethod("updateNearButton", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LocationSource.Fix.class, dev.togo.rider.offlinemap.OrdersPage.Order.class) != null, "MainActivityNavSource updateNearButton");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053AfterDelivery", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityNavSource nav053AfterDelivery");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053NavNext", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityNavSource nav053NavNext");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053Restore", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource nav053Restore");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053SetDestFrom", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.nav.NavDestination.class) != null, "MainActivityNavSource nav053SetDestFrom");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053StampOthers", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.LocationSource.Fix.class) != null, "MainActivityNavSource nav053StampOthers");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053StartButton", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource nav053StartButton");
        ok(MainActivityNavSource.class.getDeclaredMethod("nav053StopBack", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityNavSource nav053StopBack");
        ok(MainActivityNavSource.class.getDeclaredMethod("startNavigationTo", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.nav.NavDestination.class) != null, "MainActivityNavSource startNavigationTo");

        System.out.println("Units18479Test OK " + n + " checks");
    }
}
