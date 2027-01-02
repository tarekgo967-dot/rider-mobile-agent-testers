package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة OrdersPage$Adjustment (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على ['dateText', 'amountText']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * OrdersPage$Adjustment في smali غلاف يرث OrdersPage$Adjustment.
 */
public final class OrdersPage$Adjustment {
    protected final boolean settlement;
    protected final String originalReference;
    protected final String originalCustomer;
    protected final String dateText;
    protected final String amountText;
    protected final String cashDeltaText;

    public OrdersPage$Adjustment(boolean settlement, String originalReference, String originalCustomer, String dateText, String amountText, String cashDeltaText) {
        Intrinsics.checkNotNullParameter(dateText, "dateText");
        Intrinsics.checkNotNullParameter(amountText, "amountText");
        this.settlement = settlement;
        this.originalReference = originalReference;
        this.originalCustomer = originalCustomer;
        this.dateText = dateText;
        this.amountText = amountText;
        this.cashDeltaText = cashDeltaText;
    }

    public final boolean getSettlement() { return settlement; }
    public final boolean component1() { return settlement; }
    public final String getOriginalReference() { return originalReference; }
    public final String component2() { return originalReference; }
    public final String getOriginalCustomer() { return originalCustomer; }
    public final String component3() { return originalCustomer; }
    public final String getDateText() { return dateText; }
    public final String component4() { return dateText; }
    public final String getAmountText() { return amountText; }
    public final String component5() { return amountText; }
    public final String getCashDeltaText() { return cashDeltaText; }
    public final String component6() { return cashDeltaText; }
    public final OrdersPage$Adjustment copy(boolean settlement, String originalReference, String originalCustomer, String dateText, String amountText, String cashDeltaText) {
        Intrinsics.checkNotNullParameter(dateText, "dateText");
        Intrinsics.checkNotNullParameter(amountText, "amountText");
        return new OrdersPage$Adjustment(settlement, originalReference, originalCustomer, dateText, amountText, cashDeltaText);
    }

    public static OrdersPage$Adjustment copy$default(OrdersPage$Adjustment self, boolean settlement, String originalReference, String originalCustomer, String dateText, String amountText, String cashDeltaText,
            int mask, Object marker) {
        if ((mask & 1) != 0) settlement = self.settlement;
        if ((mask & 2) != 0) originalReference = self.originalReference;
        if ((mask & 4) != 0) originalCustomer = self.originalCustomer;
        if ((mask & 8) != 0) dateText = self.dateText;
        if ((mask & 16) != 0) amountText = self.amountText;
        if ((mask & 32) != 0) cashDeltaText = self.cashDeltaText;
        return self.copy(settlement, originalReference, originalCustomer, dateText, amountText, cashDeltaText);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof OrdersPage$Adjustment)) return false;
        OrdersPage$Adjustment o = (OrdersPage$Adjustment) other;
        if (settlement != o.settlement) return false;
        if (!Intrinsics.areEqual(originalReference, o.originalReference)) return false;
        if (!Intrinsics.areEqual(originalCustomer, o.originalCustomer)) return false;
        if (!Intrinsics.areEqual(dateText, o.dateText)) return false;
        if (!Intrinsics.areEqual(amountText, o.amountText)) return false;
        if (!Intrinsics.areEqual(cashDeltaText, o.cashDeltaText)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(settlement);
        result = result * 31 + (originalReference != null ? originalReference.hashCode() : 0);
        result = result * 31 + (originalCustomer != null ? originalCustomer.hashCode() : 0);
        result = result * 31 + dateText.hashCode();
        result = result * 31 + amountText.hashCode();
        result = result * 31 + (cashDeltaText != null ? cashDeltaText.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Adjustment(settlement=" + settlement
            + ", originalReference=" + originalReference
            + ", originalCustomer=" + originalCustomer
            + ", dateText=" + dateText
            + ", amountText=" + amountText
            + ", cashDeltaText=" + cashDeltaText
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.OrdersPage$Adjustment
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ OrdersPage$Adjustment(boolean a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, a4, (mask & 32) != 0 ? null : a5);
    }
}
