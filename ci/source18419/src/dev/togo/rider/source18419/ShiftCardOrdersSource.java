package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftCard;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة ShiftCard$Orders (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على ['rows']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftCard$Orders في smali غلاف يرث ShiftCardOrdersSource.
 */
public class ShiftCardOrdersSource {
    protected final int count;
    protected final List rows;

    protected ShiftCardOrdersSource(int count, List rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.count = count;
        this.rows = rows;
    }

    public final int getCount() { return count; }
    public final int component1() { return count; }
    public final List getRows() { return rows; }
    public final List component2() { return rows; }
    public final ShiftCard.Orders copy(int count, List rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        return new ShiftCard.Orders(count, rows);
    }

    public static ShiftCard.Orders copy$default(ShiftCard.Orders self, int count, List rows,
            int mask, Object marker) {
        if ((mask & 1) != 0) count = self.count;
        if ((mask & 2) != 0) rows = self.rows;
        return self.copy(count, rows);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftCard.Orders)) return false;
        ShiftCard.Orders o = (ShiftCard.Orders) other;
        if (count != o.count) return false;
        if (!Intrinsics.areEqual(rows, o.rows)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = count;
        result = result * 31 + rows.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Orders(count=" + count
            + ", rows=" + rows
            + ")";
    }
}
