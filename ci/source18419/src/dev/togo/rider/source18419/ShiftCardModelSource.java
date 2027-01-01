package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftCard;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة ShiftCard$Model (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 7 حقلًا بترتيبها، فحوص
 * Intrinsics على ['title']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftCard$Model في smali غلاف يرث ShiftCardModelSource.
 */
public class ShiftCardModelSource {
    protected final String title;
    protected final int titleColor;
    protected final String subtitle;
    protected final ShiftCard.Badge badge;
    protected final ShiftCard.Orders orders;
    protected final String footer;
    protected final boolean centred;

    protected ShiftCardModelSource(String title, int titleColor, String subtitle, ShiftCard.Badge badge, ShiftCard.Orders orders, String footer, boolean centred) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.titleColor = titleColor;
        this.subtitle = subtitle;
        this.badge = badge;
        this.orders = orders;
        this.footer = footer;
        this.centred = centred;
    }

    public final String getTitle() { return title; }
    public final String component1() { return title; }
    public final int getTitleColor() { return titleColor; }
    public final int component2() { return titleColor; }
    public final String getSubtitle() { return subtitle; }
    public final String component3() { return subtitle; }
    public final ShiftCard.Badge getBadge() { return badge; }
    public final ShiftCard.Badge component4() { return badge; }
    public final ShiftCard.Orders getOrders() { return orders; }
    public final ShiftCard.Orders component5() { return orders; }
    public final String getFooter() { return footer; }
    public final String component6() { return footer; }
    public final boolean getCentred() { return centred; }
    public final boolean component7() { return centred; }
    public final ShiftCard.Model copy(String title, int titleColor, String subtitle, ShiftCard.Badge badge, ShiftCard.Orders orders, String footer, boolean centred) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ShiftCard.Model(title, titleColor, subtitle, badge, orders, footer, centred);
    }

    public static ShiftCard.Model copy$default(ShiftCard.Model self, String title, int titleColor, String subtitle, ShiftCard.Badge badge, ShiftCard.Orders orders, String footer, boolean centred,
            int mask, Object marker) {
        if ((mask & 1) != 0) title = self.title;
        if ((mask & 2) != 0) titleColor = self.titleColor;
        if ((mask & 4) != 0) subtitle = self.subtitle;
        if ((mask & 8) != 0) badge = self.badge;
        if ((mask & 16) != 0) orders = self.orders;
        if ((mask & 32) != 0) footer = self.footer;
        if ((mask & 64) != 0) centred = self.centred;
        return self.copy(title, titleColor, subtitle, badge, orders, footer, centred);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftCard.Model)) return false;
        ShiftCard.Model o = (ShiftCard.Model) other;
        if (!Intrinsics.areEqual(title, o.title)) return false;
        if (titleColor != o.titleColor) return false;
        if (!Intrinsics.areEqual(subtitle, o.subtitle)) return false;
        if (!Intrinsics.areEqual(badge, o.badge)) return false;
        if (!Intrinsics.areEqual(orders, o.orders)) return false;
        if (!Intrinsics.areEqual(footer, o.footer)) return false;
        if (centred != o.centred) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = title.hashCode();
        result = result * 31 + titleColor;
        result = result * 31 + (subtitle != null ? subtitle.hashCode() : 0);
        result = result * 31 + (badge != null ? badge.hashCode() : 0);
        result = result * 31 + (orders != null ? orders.hashCode() : 0);
        result = result * 31 + (footer != null ? footer.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(centred);
        return result;
    }

    @Override public String toString() {
        return "Model(title=" + title
            + ", titleColor=" + titleColor
            + ", subtitle=" + subtitle
            + ", badge=" + badge
            + ", orders=" + orders
            + ", footer=" + footer
            + ", centred=" + centred
            + ")";
    }
}
