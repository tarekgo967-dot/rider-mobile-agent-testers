package dev.togo.rider.offlinemap;
import android.content.Context;
/** Stub تجميع فقط. */
public class PendingDelivery {
    public static final PendingDelivery INSTANCE = new PendingDelivery();
    public static class Record extends dev.togo.rider.source18419.PendingRecordSource {
        public Record(String orderId, long version, long dueMinor, long atMillis) { super(orderId, version, dueMinor, atMillis); }
    }
    public Record load(Context c) { return null; }
}
