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
}
