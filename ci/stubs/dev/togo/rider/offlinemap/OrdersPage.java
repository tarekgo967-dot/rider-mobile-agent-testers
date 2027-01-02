package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث OrdersPageSource،
 * وFilter enum سورس بنفس الاسم الكامل في classes5 (18455). */
public class OrdersPage extends dev.togo.rider.source18419.OrdersPageSource {
    public OrdersPage(android.content.Context context) { super(context); }
    public enum Filter {
        ACTIVE("المتبقي"), DONE("سجل التسليم");
        private final String label;
        Filter(String label) { this.label = label; }
        public String getLabel() { return label; }
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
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
                amountText, cashDeltaText, mask, marker);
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
                zc, ls, nb, bld, apt, det, phone, dm, pay, adj, wh, ver, last, mask, marker);
        }
    }

    // 18472 stub تجميع: render$default الحقيقية في غلاف smali
    public static void render$default(OrdersPage p, java.util.List orders,
            Filter filter, String q, java.util.Calendar date,
            java.util.Map counts, String error, java.util.List admin,
            int page, java.util.List a, java.util.Map b,
            java.util.Map c, java.util.List log, int mask, Object o) {}
}
