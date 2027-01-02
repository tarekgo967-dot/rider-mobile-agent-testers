package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftCard;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة ShiftCard$Badge (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['text']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftCard$Badge في smali غلاف يرث ShiftCardBadgeSource.
 */
public class ShiftCardBadgeSource {
    protected final String text;
    protected final int bg;
    protected final int fg;
    protected final int border;
    protected final boolean pill;

    protected ShiftCardBadgeSource(String text, int bg, int fg, int border, boolean pill) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.bg = bg;
        this.fg = fg;
        this.border = border;
        this.pill = pill;
    }

    public final String getText() { return text; }
    public final String component1() { return text; }
    public final int getBg() { return bg; }
    public final int component2() { return bg; }
    public final int getFg() { return fg; }
    public final int component3() { return fg; }
    public final int getBorder() { return border; }
    public final int component4() { return border; }
    public final boolean getPill() { return pill; }
    public final boolean component5() { return pill; }
    public final ShiftCard.Badge copy(String text, int bg, int fg, int border, boolean pill) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ShiftCard.Badge(text, bg, fg, border, pill);
    }

    public static ShiftCard.Badge copy$default(ShiftCard.Badge self, String text, int bg, int fg, int border, boolean pill,
            int mask, Object marker) {
        if ((mask & 1) != 0) text = self.text;
        if ((mask & 2) != 0) bg = self.bg;
        if ((mask & 4) != 0) fg = self.fg;
        if ((mask & 8) != 0) border = self.border;
        if ((mask & 16) != 0) pill = self.pill;
        return self.copy(text, bg, fg, border, pill);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftCard.Badge)) return false;
        ShiftCard.Badge o = (ShiftCard.Badge) other;
        if (!Intrinsics.areEqual(text, o.text)) return false;
        if (bg != o.bg) return false;
        if (fg != o.fg) return false;
        if (border != o.border) return false;
        if (pill != o.pill) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = text.hashCode();
        result = result * 31 + bg;
        result = result * 31 + fg;
        result = result * 31 + border;
        result = result * 31 + Boolean.hashCode(pill);
        return result;
    }

    @Override public String toString() {
        return "Badge(text=" + text
            + ", bg=" + bg
            + ", fg=" + fg
            + ", border=" + border
            + ", pill=" + pill
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.ShiftCard$Badge
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ ShiftCardBadgeSource(java.lang.String a0, int a1, int a2, int a3, boolean a4, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, (mask & 16) != 0 ? false : a4);
    }
}
