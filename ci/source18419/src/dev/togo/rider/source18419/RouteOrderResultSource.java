package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة RouteOrder$Result (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['ids', 'basis']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * RouteOrder$Result في smali غلاف يرث RouteOrderResultSource.
 */
public class RouteOrderResultSource {
    protected final List ids;
    protected final String basis;
    protected final int withoutPosition;

    protected RouteOrderResultSource(List ids, String basis, int withoutPosition) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(basis, "basis");
        this.ids = ids;
        this.basis = basis;
        this.withoutPosition = withoutPosition;
    }

    public final List getIds() { return ids; }
    public final List component1() { return ids; }
    public final String getBasis() { return basis; }
    public final String component2() { return basis; }
    public final int getWithoutPosition() { return withoutPosition; }
    public final int component3() { return withoutPosition; }
    public final RouteOrder.Result copy(List ids, String basis, int withoutPosition) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(basis, "basis");
        return new RouteOrder.Result(ids, basis, withoutPosition);
    }

    public static RouteOrder.Result copy$default(RouteOrder.Result self, List ids, String basis, int withoutPosition,
            int mask, Object marker) {
        if ((mask & 1) != 0) ids = self.ids;
        if ((mask & 2) != 0) basis = self.basis;
        if ((mask & 4) != 0) withoutPosition = self.withoutPosition;
        return self.copy(ids, basis, withoutPosition);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof RouteOrder.Result)) return false;
        RouteOrder.Result o = (RouteOrder.Result) other;
        if (!Intrinsics.areEqual(ids, o.ids)) return false;
        if (!Intrinsics.areEqual(basis, o.basis)) return false;
        if (withoutPosition != o.withoutPosition) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = ids.hashCode();
        result = result * 31 + basis.hashCode();
        result = result * 31 + withoutPosition;
        return result;
    }

    @Override public String toString() {
        return "Result(ids=" + ids
            + ", basis=" + basis
            + ", withoutPosition=" + withoutPosition
            + ")";
    }
}
