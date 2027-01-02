package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الغلاف الحقيقي يرث MenuStatsSource (18461). */
public class MenuStats extends dev.togo.rider.source18419.MenuStatsSource {
    public MenuStats() { super(null, null, null); }
    public MenuStats(Integer remainingOrders, Integer successTotal,
            Integer successMonth) {
        super(remainingOrders, successTotal, successMonth);
    }
    public MenuStats(Integer remainingOrders, Integer successTotal,
            Integer successMonth, int mask,
            kotlin.jvm.internal.DefaultConstructorMarker marker) {
        super((mask & 1) != 0 ? null : remainingOrders,
                (mask & 2) != 0 ? null : successTotal,
                (mask & 4) != 0 ? null : successMonth);
    }
}
