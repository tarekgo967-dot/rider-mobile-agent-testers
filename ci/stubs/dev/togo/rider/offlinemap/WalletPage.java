package dev.togo.rider.offlinemap;
import java.util.List;
import org.json.JSONObject;
/** Stub تجميع فقط: الكلاس الحقيقي في classes2.dex وقت التشغيل.
 * 18433: WalletPage في smali غلاف يرث WalletView؛ Companion/Entry/Period
 * باقية smali، وSummary من 18439 غلاف يرث WalletSummarySource. */
public class WalletPage extends dev.togo.rider.source18419.WalletView {
    // 18477 stub تجميع: الغلاف الحقيقي يرث WalletView
    public WalletPage(android.content.Context context) { super(context); }
    // 18472 stub تجميع: الجسم الحقيقي في WalletView والغلاف
    public void close() {}
    // 18474 stub تجميع
    public boolean isSheetOpen() { return false; }
    public boolean dismissSheet(String source) { return false; }
    public boolean isPageOpen() { return false; }
    public Period getCurrentPeriod() { return Period.TODAY; }
    public static final Companion Companion = new Companion(null);
    /** Stub تجميع: الغلاف الحقيقي يرث WalletPageCompanionSource (18454). */
    public static final class Companion
            extends dev.togo.rider.source18419.WalletPageCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    /** Period enum سورس بنفس الاسم الكامل (يُdex صراحة، 18454). */
    public enum Period {
        TODAY("today", "اليوم"),
        YESTERDAY("yesterday", "أمس"),
        WEEK("week", "هذا الأسبوع"),
        MONTH("month", "هذا الشهر"),
        DAY("day", "يوم محدد");
        private final String key;
        private final String label;
        Period(String key, String label) {
            this.key = key;
            this.label = label;
        }
        public final String getKey() { return key; }
        public final String getLabel() { return label; }
        private static final kotlin.enums.EnumEntries $ENTRIES =
            kotlin.enums.EnumEntriesKt.enumEntries(values());
        public static kotlin.enums.EnumEntries getEntries() {
            return $ENTRIES;
        }
    }
    public static class Entry extends dev.togo.rider.source18419.WalletEntrySource {
        public Entry(String kind, boolean historical, String day, long amount, long balance) { super(kind, historical, day, amount, balance); }
    }
    public static class Summary
            extends dev.togo.rider.source18419.WalletSummarySource {
        public Summary(String from, String to, Long income, Long bonus,
                Long paidOut, Long settlement, Long collection, Long custody,
                Long net, Long opening, Long closing, Long totalDue,
                Long payable, Integer trips, Long blockAmount, String payMode,
                Long deductions, List entries) {
            super(from, to, income, bonus, paidOut, settlement, collection,
                custody, net, opening, closing, totalDue, payable, trips,
                blockAmount, payMode, deductions, entries);
        }
        public Summary(String from, String to, Long income, Long bonus,
                Long paidOut, Long settlement, Long collection, Long custody,
                Long net, Long opening, Long closing, Long totalDue,
                Long payable, Integer trips, Long blockAmount, String payMode,
                Long deductions, List entries, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(from, to, income, bonus, paidOut, settlement, collection, custody, net, opening, closing, totalDue, payable, trips, blockAmount, payMode, deductions, entries, mask, marker);
        }
        public Summary() {
            super(null, null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null,
                java.util.Collections.emptyList());
        }
    }

    public static void render$default(WalletPage p, Summary s, Period per, String a, java.util.Calendar b, int mask, Object marker) { }

}
