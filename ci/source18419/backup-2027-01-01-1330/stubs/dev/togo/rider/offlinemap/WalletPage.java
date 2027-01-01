package dev.togo.rider.offlinemap;
import java.util.List;
import org.json.JSONObject;
/** Stub تجميع فقط: الكلاس الحقيقي في classes2.dex وقت التشغيل.
 * 18433: WalletPage في smali غلاف يرث WalletView؛ Companion/Summary/
 * Entry/Period باقية smali زي ما هي. */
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
    public static class Summary {
        public String getFrom() { return null; }
        public String getTo() { return null; }
        public Long getIncome() { return null; }
        public Long getBonus() { return null; }
        public Long getTotalDue() { return null; }
        public Long getPaidOut() { return null; }
        public Long getSettlement() { return null; }
        public Long getOpening() { return null; }
        public Long getClosing() { return null; }
        public Long getCustody() { return null; }
        public Long getCollection() { return null; }
        public Long getBlockAmount() { return null; }
        public Long getDeductions() { return null; }
        public Long getNet() { return null; }
        public Integer getTrips() { return null; }
        public String getPayMode() { return null; }
        public Long getPayable() { return null; }
        public List<Entry> getEntries() { return null; }
    }
}
