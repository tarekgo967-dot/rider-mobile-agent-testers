package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.MapSheetFactsSource;
import dev.togo.rider.source18419.MapSheetOrderSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث MapSheetOrderSource،
 * وFacts غلاف يرث MapSheetFactsSource، وCard enum سورس
 * بنفس الاسم الكامل في classes5 (18455). */
public class MapSheetOrder extends MapSheetOrderSource {
    public static final MapSheetOrder INSTANCE = new MapSheetOrder();
    public MapSheetOrder() { super(); }
    public enum Card {
        BREAK, NO_SHIFT_ASSIGNED, NONE, SHIFT, PREPARING, NO_LOCATION,
        ORDER_LOCK_GAP, RETURN_POINT, DONE, NO_NEXT_ORDER, NEXT_STOP;
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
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
                routeLockGap, noLocationAll, mask, marker);
        }
    }
}
