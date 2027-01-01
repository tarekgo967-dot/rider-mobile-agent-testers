package dev.togo.rider.offlinemap;
import java.util.List;
import org.json.JSONObject;
/** Stub تجميع فقط: الكلاس الحقيقي في classes2.dex وقت التشغيل.
 * 18433: WalletPage في smali غلاف يرث WalletView؛ Companion/Entry/Period
 * باقية smali، وSummary من 18439 غلاف يرث WalletSummarySource. */
public class WalletPage {
    public static final Companion Companion = new Companion();
    public static final class Companion {
        public Summary parse(JSONObject a, JSONObject b) { return null; }
    }
    public enum Period {
        TODAY, YESTERDAY, DAY, WEEK, MONTH;
        public String getKey() { return null; }
        public String getLabel() { return null; }
    }
    public static class Entry {
        public String getDay() { return null; }
        public boolean getHistorical() { return false; }
        public String getKind() { return null; }
        public long getAmount() { return 0L; }
        public long getBalance() { return 0L; }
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
            super(from, to, income, bonus, paidOut, settlement, collection,
                custody, net, opening, closing, totalDue, payable, trips,
                blockAmount, payMode, deductions,
                entries != null ? entries : java.util.Collections.emptyList());
        }
        public Summary() {
            super(null, null, null, null, null, null, null, null, null, null,
                null, null, null, null, null, null, null,
                java.util.Collections.emptyList());
        }
    }
}
