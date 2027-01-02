package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Assignments;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة Assignments$Result (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على ['orders', 'heldReturns', 'warehouse']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * Assignments$Result في smali غلاف يرث AssignmentsResultSource.
 */
public class AssignmentsResultSource {
    protected final List orders;
    protected final int dropped;
    protected final int held;
    protected final int pending;
    protected final List heldReturns;
    protected final List warehouse;

    protected AssignmentsResultSource(List orders, int dropped, int held, int pending, List heldReturns, List warehouse) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        Intrinsics.checkNotNullParameter(heldReturns, "heldReturns");
        Intrinsics.checkNotNullParameter(warehouse, "warehouse");
        this.orders = orders;
        this.dropped = dropped;
        this.held = held;
        this.pending = pending;
        this.heldReturns = heldReturns;
        this.warehouse = warehouse;
    }

    public final List getOrders() { return orders; }
    public final List component1() { return orders; }
    public final int getDropped() { return dropped; }
    public final int component2() { return dropped; }
    public final int getHeld() { return held; }
    public final int component3() { return held; }
    public final int getPending() { return pending; }
    public final int component4() { return pending; }
    public final List getHeldReturns() { return heldReturns; }
    public final List component5() { return heldReturns; }
    public final List getWarehouse() { return warehouse; }
    public final List component6() { return warehouse; }
    public final Assignments.Result copy(List orders, int dropped, int held, int pending, List heldReturns, List warehouse) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        Intrinsics.checkNotNullParameter(heldReturns, "heldReturns");
        Intrinsics.checkNotNullParameter(warehouse, "warehouse");
        return new Assignments.Result(orders, dropped, held, pending, heldReturns, warehouse);
    }

    public static Assignments.Result copy$default(Assignments.Result self, List orders, int dropped, int held, int pending, List heldReturns, List warehouse,
            int mask, Object marker) {
        if ((mask & 1) != 0) orders = self.orders;
        if ((mask & 2) != 0) dropped = self.dropped;
        if ((mask & 4) != 0) held = self.held;
        if ((mask & 8) != 0) pending = self.pending;
        if ((mask & 16) != 0) heldReturns = self.heldReturns;
        if ((mask & 32) != 0) warehouse = self.warehouse;
        return self.copy(orders, dropped, held, pending, heldReturns, warehouse);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Assignments.Result)) return false;
        Assignments.Result o = (Assignments.Result) other;
        if (!Intrinsics.areEqual(orders, o.orders)) return false;
        if (dropped != o.dropped) return false;
        if (held != o.held) return false;
        if (pending != o.pending) return false;
        if (!Intrinsics.areEqual(heldReturns, o.heldReturns)) return false;
        if (!Intrinsics.areEqual(warehouse, o.warehouse)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = orders.hashCode();
        result = result * 31 + dropped;
        result = result * 31 + held;
        result = result * 31 + pending;
        result = result * 31 + heldReturns.hashCode();
        result = result * 31 + warehouse.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Result(orders=" + orders
            + ", dropped=" + dropped
            + ", held=" + held
            + ", pending=" + pending
            + ", heldReturns=" + heldReturns
            + ", warehouse=" + warehouse
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.Assignments.Result
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ AssignmentsResultSource(java.util.List a0, int a1, int a2, int a3, java.util.List a4, java.util.List a5, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, (mask & 16) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a4, (mask & 32) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a5);
    }
}
