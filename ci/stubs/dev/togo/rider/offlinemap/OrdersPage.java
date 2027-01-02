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

    // 18472 stub تجميع: render$default الحقيقية في غلاف smali
    public static void render$default(OrdersPage p, java.util.List orders,
            Filter filter, String q, java.util.Calendar date,
            java.util.Map counts, String error, java.util.List admin,
            int page, java.util.List a, java.util.Map b,
            java.util.Map c, java.util.List log, int mask, Object o) {}
}
