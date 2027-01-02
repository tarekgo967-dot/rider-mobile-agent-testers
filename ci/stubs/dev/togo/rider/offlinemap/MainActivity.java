package dev.togo.rider.offlinemap;
import java.util.List;
/** Stub تجميع فقط. */
public class MainActivity extends android.app.Activity {
    public static final String TAG = "RiderOfflineMap";
    public static OrdersPage.Order currentOrder;
    public LocationSource location;
    public void home102SetOrders(List orders) {}
    public void ntSetItems(List items) {}
    public HomeOverlay ntHome() { return null; }
    public boolean ntHomeVisible() { return false; }
    public boolean ntMenuOpen() { return false; }
    public String ntShiftKey() { return null; }
    public void ntPageShow(List items, String error) {}
    public void home102CheckUpdate() {}
    public void home102SignOut() {}
    public void home102Reload() {}
    public static HomeOverlay access$getHome$p(MainActivity a) { return null; }
    public static java.util.List access$getStopOrders$p(MainActivity a) { return null; }
    public static void access$renderMapSheet(MainActivity a) { }
    public static class ShiftStart extends dev.togo.rider.source18419.ShiftStartSource {
        public ShiftStart(boolean ok, boolean reconciled, String error, String message) { super(ok, reconciled, error, message); }
        public ShiftStart(boolean ok, boolean reconciled, String error, String message, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(ok, reconciled, error, message);
        }
    }

    // 18472: access$ مجموعة صفحات MainActivity (stub تجميع)
    public static void access$attemptLogin(MainActivity a, LoginPage p, String id, String pw) {  }
    public static void access$confirmDelivery(MainActivity a) {  }
    public static void access$confirmWarehouseReceive(MainActivity a, OrdersPage.Order o) {  }
    public static void access$decide(MainActivity a, String id, String d, String r, String s) {  }
    public static java.util.Map access$deliveryCounts(MainActivity a) { return null; }
    public static java.util.List access$getDeliveryLog$p(MainActivity a) { return null; }
    public static org.maplibre.android.maps.MapLibreMap access$getMapRef$p(MainActivity a) { return null; }
    public static NewOrderAlert access$getNewOrderAlert$p(MainActivity a) { return null; }
    public static NotificationsPage access$getNotificationsPage$p(MainActivity a) { return null; }
    public static java.util.List access$getOrdersAdmin$p(MainActivity a) { return null; }
    public static java.util.Calendar access$getOrdersDate$p(MainActivity a) { return null; }
    public static String access$getOrdersError$p(MainActivity a) { return null; }
    public static OrdersPage.Filter access$getOrdersFilter$p(MainActivity a) { return null; }
    public static int access$getOrdersPageIndex$p(MainActivity a) { return 0; }
    public static UpdateController access$getUpdates$p(MainActivity a) { return null; }
    public static void access$loadAccount(MainActivity a) {  }
    public static void access$loadNotifications(MainActivity a) {  }
    public static void access$loadOrders(MainActivity a) {  }
    public static void access$loadSupportState(MainActivity a) {  }
    public static void access$loadWallet(MainActivity a, WalletPage.Period p) {  }
    public static void access$markNotification(MainActivity a, String id, String ev) {  }
    public static void access$openOrders(MainActivity a) {  }
    public static void access$openSettings(MainActivity a) {  }
    public static void access$openSystemScreen(MainActivity a, String action, String key) {  }
    public static String access$ordersDayKeyOf(MainActivity a, java.util.Calendar c) { return null; }
    public static java.util.List access$pageOrders(MainActivity a, OrdersPage.Filter f) { return null; }
    public static void access$refreshAlarmPermissions(MainActivity a, SettingsPage p) {  }
    public static void access$renderPlaces(MainActivity a, SettingsPage p) {  }
    public static void access$requestNotificationPermissionIfNeeded(MainActivity a, boolean b) {  }
    public static void access$setCurrentDestination$p(MainActivity a, dev.togo.rider.offlinemap.nav.NavDestination d) {  }
    public static void access$setCurrentOrderId$p(MainActivity a, String id) {  }
    public static void access$setOrdersDate$p(MainActivity a, java.util.Calendar c) {  }
    public static void access$setOrdersFilter$p(MainActivity a, OrdersPage.Filter f) {  }
    public static void access$setOrdersPageIndex$p(MainActivity a, int i) {  }
    public static void access$startTour(MainActivity a) {  }
    public static java.util.List access$stationsFor(MainActivity a, String id, double lat, double lng) { return null; }
}
