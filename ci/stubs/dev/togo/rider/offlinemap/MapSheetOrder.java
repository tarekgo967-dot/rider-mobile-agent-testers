package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.MapSheetFactsSource;
import dev.togo.rider.source18419.MapSheetOrderSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث MapSheetOrderSource،
 * وFacts غلاف يرث MapSheetFactsSource، وCard باقية smali. */
public class MapSheetOrder extends MapSheetOrderSource {
    public static final MapSheetOrder INSTANCE = new MapSheetOrder();
    private MapSheetOrder() { super(); }
    public enum Card {
        BREAK, NO_SHIFT_ASSIGNED, NONE, SHIFT, PREPARING, NO_LOCATION,
        ORDER_LOCK_GAP, RETURN_POINT, DONE, NO_NEXT_ORDER, NEXT_STOP
    }
    public static class Facts extends MapSheetFactsSource {
        public Facts(boolean work, boolean brk, boolean shiftKnown,
                boolean hasData, boolean booting, boolean loadError,
                boolean membershipLag, boolean hasNextStop, int left,
                int done, boolean navReturn, boolean routeLockGap,
                boolean noLocationAll) {
            super(work, brk, shiftKnown, hasData, booting, loadError,
                membershipLag, hasNextStop, left, done, navReturn,
                routeLockGap, noLocationAll);
        }
        public Facts(boolean work, boolean brk, boolean shiftKnown,
                boolean hasData, boolean booting, boolean loadError,
                boolean membershipLag, boolean hasNextStop, int left,
                int done, boolean navReturn, boolean routeLockGap,
                boolean noLocationAll, int mask,
                DefaultConstructorMarker marker) {
            super(work, brk, shiftKnown, hasData, booting, loadError,
                membershipLag, hasNextStop, left, done, navReturn,
                routeLockGap, noLocationAll);
        }
    }
}
