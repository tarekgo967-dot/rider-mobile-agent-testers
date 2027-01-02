package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: Movements الحقيقية غلاف smali يرث MovementsSource. */
public class Movements extends dev.togo.rider.source18419.MovementsSource {
    public static final Movements INSTANCE = new Movements();
    public Movements() { super(); }

    // 18482 stub تجميع: الحقول public برفع علم موثق
    public static final class MutableDelivery
            extends dev.togo.rider.source18419.MutableDeliverySource {
        public MutableDelivery(String orderId, String reference) {
            super(orderId, reference);
        }
        public String getAt() { return at; }
        public long getCollected() { return collected; }
        public String getOrderId() { return orderId; }
        public String getReference() { return reference; }
        public long getWage() { return wage; }
        public void setAt(String value) { this.at = value; }
        public void setCollected(long value) {
            this.collected = value;
        }
        public void setWage(long value) { this.wage = value; }
    }
}
