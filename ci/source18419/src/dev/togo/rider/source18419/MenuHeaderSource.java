package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.CompletedGlyph;
import dev.togo.rider.offlinemap.MenuHeader;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة MenuHeader (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['name', 'completedGlyph']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * MenuHeader في smali غلاف يرث MenuHeaderSource.
 */
public class MenuHeaderSource {
    protected final String name;
    protected final String phone;
    protected final Integer ratio;
    protected final Integer completedOrders;
    protected final CompletedGlyph completedGlyph;

    protected MenuHeaderSource(String name, String phone, Integer ratio, Integer completedOrders, CompletedGlyph completedGlyph) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(completedGlyph, "completedGlyph");
        this.name = name;
        this.phone = phone;
        this.ratio = ratio;
        this.completedOrders = completedOrders;
        this.completedGlyph = completedGlyph;
    }

    public final String getName() { return name; }
    public final String component1() { return name; }
    public final String getPhone() { return phone; }
    public final String component2() { return phone; }
    public final Integer getRatio() { return ratio; }
    public final Integer component3() { return ratio; }
    public final Integer getCompletedOrders() { return completedOrders; }
    public final Integer component4() { return completedOrders; }
    public final CompletedGlyph getCompletedGlyph() { return completedGlyph; }
    public final CompletedGlyph component5() { return completedGlyph; }
    public final MenuHeader copy(String name, String phone, Integer ratio, Integer completedOrders, CompletedGlyph completedGlyph) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(completedGlyph, "completedGlyph");
        return new MenuHeader(name, phone, ratio, completedOrders, completedGlyph);
    }

    public static MenuHeader copy$default(MenuHeader self, String name, String phone, Integer ratio, Integer completedOrders, CompletedGlyph completedGlyph,
            int mask, Object marker) {
        if ((mask & 1) != 0) name = self.name;
        if ((mask & 2) != 0) phone = self.phone;
        if ((mask & 4) != 0) ratio = self.ratio;
        if ((mask & 8) != 0) completedOrders = self.completedOrders;
        if ((mask & 16) != 0) completedGlyph = self.completedGlyph;
        return self.copy(name, phone, ratio, completedOrders, completedGlyph);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MenuHeader)) return false;
        MenuHeader o = (MenuHeader) other;
        if (!Intrinsics.areEqual(name, o.name)) return false;
        if (!Intrinsics.areEqual(phone, o.phone)) return false;
        if (!Intrinsics.areEqual(ratio, o.ratio)) return false;
        if (!Intrinsics.areEqual(completedOrders, o.completedOrders)) return false;
        if (!Intrinsics.areEqual(completedGlyph, o.completedGlyph)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = name.hashCode();
        result = result * 31 + (phone != null ? phone.hashCode() : 0);
        result = result * 31 + (ratio != null ? ratio.hashCode() : 0);
        result = result * 31 + (completedOrders != null ? completedOrders.hashCode() : 0);
        result = result * 31 + completedGlyph.hashCode();
        return result;
    }

    @Override public String toString() {
        return "MenuHeader(name=" + name
            + ", phone=" + phone
            + ", ratio=" + ratio
            + ", completedOrders=" + completedOrders
            + ", completedGlyph=" + completedGlyph
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.MenuHeader
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ MenuHeaderSource(java.lang.String a0, java.lang.String a1, java.lang.Integer a2, java.lang.Integer a3, dev.togo.rider.offlinemap.CompletedGlyph a4, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? dev.togo.rider.offlinemap.CompletedGlyph.CUP : a4);
    }
}
