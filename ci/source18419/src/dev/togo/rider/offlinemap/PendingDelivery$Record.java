package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.PendingDelivery;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة PendingDelivery$Record (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['orderId']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * PendingDelivery$Record في smali غلاف يرث PendingDelivery$Record.
 */
public final class PendingDelivery$Record {
    protected final String orderId;
    protected final long version;
    protected final long dueMinor;
    protected final long atMillis;

    public PendingDelivery$Record(String orderId, long version, long dueMinor, long atMillis) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.orderId = orderId;
        this.version = version;
        this.dueMinor = dueMinor;
        this.atMillis = atMillis;
    }

    public final String getOrderId() { return orderId; }
    public final String component1() { return orderId; }
    public final long getVersion() { return version; }
    public final long component2() { return version; }
    public final long getDueMinor() { return dueMinor; }
    public final long component3() { return dueMinor; }
    public final long getAtMillis() { return atMillis; }
    public final long component4() { return atMillis; }
    public final PendingDelivery$Record copy(String orderId, long version, long dueMinor, long atMillis) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        return new PendingDelivery$Record(orderId, version, dueMinor, atMillis);
    }

    public static PendingDelivery$Record copy$default(PendingDelivery$Record self, String orderId, long version, long dueMinor, long atMillis,
            int mask, Object marker) {
        if ((mask & 1) != 0) orderId = self.orderId;
        if ((mask & 2) != 0) version = self.version;
        if ((mask & 4) != 0) dueMinor = self.dueMinor;
        if ((mask & 8) != 0) atMillis = self.atMillis;
        return self.copy(orderId, version, dueMinor, atMillis);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof PendingDelivery$Record)) return false;
        PendingDelivery$Record o = (PendingDelivery$Record) other;
        if (!Intrinsics.areEqual(orderId, o.orderId)) return false;
        if (version != o.version) return false;
        if (dueMinor != o.dueMinor) return false;
        if (atMillis != o.atMillis) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = orderId.hashCode();
        result = result * 31 + Long.hashCode(version);
        result = result * 31 + Long.hashCode(dueMinor);
        result = result * 31 + Long.hashCode(atMillis);
        return result;
    }

    @Override public String toString() {
        return "Record(orderId=" + orderId
            + ", version=" + version
            + ", dueMinor=" + dueMinor
            + ", atMillis=" + atMillis
            + ")";
    }
}
