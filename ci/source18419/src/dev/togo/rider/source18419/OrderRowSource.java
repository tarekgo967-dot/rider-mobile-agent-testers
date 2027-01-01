package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.OrderRow;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة OrderRow (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * OrderRow في smali غلاف يرث OrderRowSource.
 */
public class OrderRowSource {
    protected final boolean completedToday;
    protected final boolean active;

    protected OrderRowSource(boolean completedToday, boolean active) {
        this.completedToday = completedToday;
        this.active = active;
    }

    public final boolean getCompletedToday() { return completedToday; }
    public final boolean component1() { return completedToday; }
    public final boolean getActive() { return active; }
    public final boolean component2() { return active; }
    public final OrderRow copy(boolean completedToday, boolean active) {
        return new OrderRow(completedToday, active);
    }

    public static OrderRow copy$default(OrderRow self, boolean completedToday, boolean active,
            int mask, Object marker) {
        if ((mask & 1) != 0) completedToday = self.completedToday;
        if ((mask & 2) != 0) active = self.active;
        return self.copy(completedToday, active);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof OrderRow)) return false;
        OrderRow o = (OrderRow) other;
        if (completedToday != o.completedToday) return false;
        if (active != o.active) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(completedToday);
        result = result * 31 + Boolean.hashCode(active);
        return result;
    }

    @Override public String toString() {
        return "OrderRow(completedToday=" + completedToday
            + ", active=" + active
            + ")";
    }
}
