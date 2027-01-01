import dev.togo.rider.helper.BreakHelper;
import dev.togo.rider.helper.BreakReminderReceiver;

public class BreakHelperTest {
    static void eq(long a, long b, String m) {
        if (a != b) throw new AssertionError(m + " " + a + " != " + b);
    }
    static void is(boolean v, String m) { if (!v) throw new AssertionError(m); }
    public static void main(String[] args) {
        eq(BreakHelper.reminderAt(1_000_000L), 1_000_000L + 30L * 60L * 1000L, "30min");
        long start = 1_000_000L;
        long after = start + 30L * 60L * 1000L;
        is(BreakReminderReceiver.stillOnBreak("{\"paused\":true}", start, after), "on break");
        is(!BreakReminderReceiver.stillOnBreak("{\"paused\":false}", start, after), "ended");
        is(!BreakReminderReceiver.stillOnBreak("{\"paused\":true}", start, start + 60_000L), "early");
        is(!BreakReminderReceiver.stillOnBreak(null, start, after), "no state");
        is(!BreakReminderReceiver.stillOnBreak("bad", start, after), "bad json");
        is(!BreakReminderReceiver.stillOnBreak("{\"paused\":true}", 0L, after), "no start");
        System.out.println("BreakHelperTest OK");
    }
}
