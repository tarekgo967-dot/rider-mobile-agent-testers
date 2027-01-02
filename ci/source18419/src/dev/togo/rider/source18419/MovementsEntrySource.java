package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة Movements$Entry (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['dateKey', 'order']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * Movements$Entry في smali غلاف يرث MovementsEntrySource.
 */
public class MovementsEntrySource {
    protected final String dateKey;
    protected final OrdersPage.Order order;
    protected final long wageMinor;

    protected MovementsEntrySource(String dateKey, OrdersPage.Order order, long wageMinor) {
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        Intrinsics.checkNotNullParameter(order, "order");
        this.dateKey = dateKey;
        this.order = order;
        this.wageMinor = wageMinor;
    }

    public final String getDateKey() { return dateKey; }
    public final String component1() { return dateKey; }
    public final OrdersPage.Order getOrder() { return order; }
    public final OrdersPage.Order component2() { return order; }
    public final long getWageMinor() { return wageMinor; }
    public final long component3() { return wageMinor; }
    public final Movements.Entry copy(String dateKey, OrdersPage.Order order, long wageMinor) {
        Intrinsics.checkNotNullParameter(dateKey, "dateKey");
        Intrinsics.checkNotNullParameter(order, "order");
        return new Movements.Entry(dateKey, order, wageMinor);
    }

    public static Movements.Entry copy$default(Movements.Entry self, String dateKey, OrdersPage.Order order, long wageMinor,
            int mask, Object marker) {
        if ((mask & 1) != 0) dateKey = self.dateKey;
        if ((mask & 2) != 0) order = self.order;
        if ((mask & 4) != 0) wageMinor = self.wageMinor;
        return self.copy(dateKey, order, wageMinor);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Movements.Entry)) return false;
        Movements.Entry o = (Movements.Entry) other;
        if (!Intrinsics.areEqual(dateKey, o.dateKey)) return false;
        if (!Intrinsics.areEqual(order, o.order)) return false;
        if (wageMinor != o.wageMinor) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = dateKey.hashCode();
        result = result * 31 + order.hashCode();
        result = result * 31 + Long.hashCode(wageMinor);
        return result;
    }

    @Override public String toString() {
        return "Entry(dateKey=" + dateKey
            + ", order=" + order
            + ", wageMinor=" + wageMinor
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.Movements$Entry
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ MovementsEntrySource(java.lang.String a0, dev.togo.rider.offlinemap.OrdersPage.Order a1, long a2, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, (mask & 4) != 0 ? 0L : a2);
    }
}
