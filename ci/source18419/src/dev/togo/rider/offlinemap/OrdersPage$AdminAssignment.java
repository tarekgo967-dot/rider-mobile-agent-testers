package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة OrdersPage$AdminAssignment (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * OrdersPage$AdminAssignment في smali غلاف يرث OrdersPage$AdminAssignment.
 */
public final class OrdersPage$AdminAssignment {
    protected final String customerName;
    protected final String reference;
    protected final String notice;
    protected final boolean current;

    public OrdersPage$AdminAssignment(String customerName, String reference, String notice, boolean current) {
        this.customerName = customerName;
        this.reference = reference;
        this.notice = notice;
        this.current = current;
    }

    public final String getCustomerName() { return customerName; }
    public final String component1() { return customerName; }
    public final String getReference() { return reference; }
    public final String component2() { return reference; }
    public final String getNotice() { return notice; }
    public final String component3() { return notice; }
    public final boolean getCurrent() { return current; }
    public final boolean component4() { return current; }
    public final OrdersPage$AdminAssignment copy(String customerName, String reference, String notice, boolean current) {
        return new OrdersPage$AdminAssignment(customerName, reference, notice, current);
    }

    public static OrdersPage$AdminAssignment copy$default(OrdersPage$AdminAssignment self, String customerName, String reference, String notice, boolean current,
            int mask, Object marker) {
        if ((mask & 1) != 0) customerName = self.customerName;
        if ((mask & 2) != 0) reference = self.reference;
        if ((mask & 4) != 0) notice = self.notice;
        if ((mask & 8) != 0) current = self.current;
        return self.copy(customerName, reference, notice, current);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof OrdersPage$AdminAssignment)) return false;
        OrdersPage$AdminAssignment o = (OrdersPage$AdminAssignment) other;
        if (!Intrinsics.areEqual(customerName, o.customerName)) return false;
        if (!Intrinsics.areEqual(reference, o.reference)) return false;
        if (!Intrinsics.areEqual(notice, o.notice)) return false;
        if (current != o.current) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = (customerName != null ? customerName.hashCode() : 0);
        result = result * 31 + (reference != null ? reference.hashCode() : 0);
        result = result * 31 + (notice != null ? notice.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(current);
        return result;
    }

    @Override public String toString() {
        return "AdminAssignment(customerName=" + customerName
            + ", reference=" + reference
            + ", notice=" + notice
            + ", current=" + current
            + ")";
    }
}
