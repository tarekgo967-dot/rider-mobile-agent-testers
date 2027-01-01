package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الغلاف الحقيقي يرث PendingDeliverySource
 * (18454). */
public final class PendingDelivery
        extends dev.togo.rider.source18419.PendingDeliverySource {
    public static final PendingDelivery INSTANCE = new PendingDelivery();
    private PendingDelivery() { super(); }
    public static class Record extends dev.togo.rider.source18419.PendingRecordSource {
        public Record(String orderId, long version, long dueMinor, long atMillis) { super(orderId, version, dueMinor, atMillis); }
    }
}
