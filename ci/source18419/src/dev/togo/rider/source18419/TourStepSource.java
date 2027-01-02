package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Tour;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة Tour$Step (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['icon', 'title', 'text']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * Tour$Step في smali غلاف يرث TourStepSource.
 */
public class TourStepSource {
    protected final String icon;
    protected final String title;
    protected final String text;
    protected final String target;
    protected final boolean menu;

    protected TourStepSource(String icon, String title, String text, String target, boolean menu) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        this.icon = icon;
        this.title = title;
        this.text = text;
        this.target = target;
        this.menu = menu;
    }

    public final String getIcon() { return icon; }
    public final String component1() { return icon; }
    public final String getTitle() { return title; }
    public final String component2() { return title; }
    public final String getText() { return text; }
    public final String component3() { return text; }
    public final String getTarget() { return target; }
    public final String component4() { return target; }
    public final boolean getMenu() { return menu; }
    public final boolean component5() { return menu; }
    public final Tour.Step copy(String icon, String title, String text, String target, boolean menu) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Tour.Step(icon, title, text, target, menu);
    }

    public static Tour.Step copy$default(Tour.Step self, String icon, String title, String text, String target, boolean menu,
            int mask, Object marker) {
        if ((mask & 1) != 0) icon = self.icon;
        if ((mask & 2) != 0) title = self.title;
        if ((mask & 4) != 0) text = self.text;
        if ((mask & 8) != 0) target = self.target;
        if ((mask & 16) != 0) menu = self.menu;
        return self.copy(icon, title, text, target, menu);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Tour.Step)) return false;
        Tour.Step o = (Tour.Step) other;
        if (!Intrinsics.areEqual(icon, o.icon)) return false;
        if (!Intrinsics.areEqual(title, o.title)) return false;
        if (!Intrinsics.areEqual(text, o.text)) return false;
        if (!Intrinsics.areEqual(target, o.target)) return false;
        if (menu != o.menu) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = icon.hashCode();
        result = result * 31 + title.hashCode();
        result = result * 31 + text.hashCode();
        result = result * 31 + (target != null ? target.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(menu);
        return result;
    }

    @Override public String toString() {
        return "Step(icon=" + icon
            + ", title=" + title
            + ", text=" + text
            + ", target=" + target
            + ", menu=" + menu
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.Tour$Step
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ TourStepSource(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, boolean a4, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, (mask & 8) != 0 ? null : a3, (mask & 16) != 0 ? false : a4);
    }
}
