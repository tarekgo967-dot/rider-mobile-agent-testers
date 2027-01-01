package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: Movements الحقيقية غلاف smali يرث MovementsSource. */
public class Movements extends dev.togo.rider.source18419.MovementsSource {
    public static final Movements INSTANCE = new Movements();
    private Movements() { super(); }
    public static class Entry extends dev.togo.rider.source18419.MovementsEntrySource {
        public Entry(String dateKey, dev.togo.rider.offlinemap.OrdersPage.Order order, long wageMinor) { super(dateKey, order, wageMinor); }
        public Entry(String dateKey, dev.togo.rider.offlinemap.OrdersPage.Order order, long wageMinor, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(dateKey, order, (mask & 4) != 0 ? 0L : wageMinor);
        }
    }
}
