package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي في classes.dex وقت التشغيل. */
public class OrdersPage {
    public static class Adjustment
            extends dev.togo.rider.source18419.AdjustmentSource {
        public Adjustment(boolean settlement, String originalReference,
                String originalCustomer, String dateText, String amountText,
                String cashDeltaText) {
            super(settlement, originalReference, originalCustomer, dateText,
                amountText, cashDeltaText);
        }
        public Adjustment(boolean settlement, String originalReference,
                String originalCustomer, String dateText, String amountText,
                String cashDeltaText, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(settlement, originalReference, originalCustomer, dateText,
                amountText, cashDeltaText);
        }
    }
    public static class AdminAssignment extends dev.togo.rider.source18419.AdminAssignmentSource {
        public AdminAssignment(String customerName, String reference, String notice, boolean current) { super(customerName, reference, notice, current); }
    }
    public static class Order extends dev.togo.rider.source18419.OrderSource {
        public Order(String id, String name, String ref, String zone, String addr,
                     String due, String fee, boolean done, String kind,
                     Double lat, Double lng, String zc, String ls, String nb,
                     String bld, String apt, String det, String phone, Long dm,
                     String pay, Adjustment adj, boolean wh, Long ver, String last) {
            super(id, name, ref, zone, addr, due, fee, done, kind, lat, lng,
                zc, ls, nb, bld, apt, det, phone, dm, pay, adj, wh, ver, last);
        }
        public Order(String id, String name, String ref, String zone, String addr,
                     String due, String fee, boolean done, String kind,
                     Double lat, Double lng, String zc, String ls, String nb,
                     String bld, String apt, String det, String phone, Long dm,
                     String pay, Adjustment adj, boolean wh, Long ver, String last,
                     int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(id, name, ref, zone, addr, due, fee, done, kind, lat, lng,
                zc, ls, nb, bld, apt, det, phone, dm, pay, adj, wh, ver, last);
        }
    }
}
