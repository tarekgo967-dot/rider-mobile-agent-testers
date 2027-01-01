package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftWindow;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة ShiftWindow (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftWindow في smali غلاف يرث ShiftWindowSource.
 */
public class ShiftWindowSource {
    protected final long startsAtMillis;
    protected final long endsAtMillis;
    protected final int orderCount;

    protected ShiftWindowSource(long startsAtMillis, long endsAtMillis, int orderCount) {
        this.startsAtMillis = startsAtMillis;
        this.endsAtMillis = endsAtMillis;
        this.orderCount = orderCount;
    }

    public final long getStartsAtMillis() { return startsAtMillis; }
    public final long component1() { return startsAtMillis; }
    public final long getEndsAtMillis() { return endsAtMillis; }
    public final long component2() { return endsAtMillis; }
    public final int getOrderCount() { return orderCount; }
    public final int component3() { return orderCount; }
    public final ShiftWindow copy(long startsAtMillis, long endsAtMillis, int orderCount) {
        return new ShiftWindow(startsAtMillis, endsAtMillis, orderCount);
    }

    public static ShiftWindow copy$default(ShiftWindow self, long startsAtMillis, long endsAtMillis, int orderCount,
            int mask, Object marker) {
        if ((mask & 1) != 0) startsAtMillis = self.startsAtMillis;
        if ((mask & 2) != 0) endsAtMillis = self.endsAtMillis;
        if ((mask & 4) != 0) orderCount = self.orderCount;
        return self.copy(startsAtMillis, endsAtMillis, orderCount);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftWindow)) return false;
        ShiftWindow o = (ShiftWindow) other;
        if (startsAtMillis != o.startsAtMillis) return false;
        if (endsAtMillis != o.endsAtMillis) return false;
        if (orderCount != o.orderCount) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Long.hashCode(startsAtMillis);
        result = result * 31 + Long.hashCode(endsAtMillis);
        result = result * 31 + orderCount;
        return result;
    }

    @Override public String toString() {
        return "ShiftWindow(startsAtMillis=" + startsAtMillis
            + ", endsAtMillis=" + endsAtMillis
            + ", orderCount=" + orderCount
            + ")";
    }
}
