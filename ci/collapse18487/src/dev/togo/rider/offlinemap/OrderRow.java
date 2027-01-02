package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class OrderRow {

    protected final boolean completedToday;
    protected final boolean active;

    public OrderRow(boolean completedToday, boolean active) {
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
