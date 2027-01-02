package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.UpdateCardContent;
import dev.togo.rider.offlinemap.UpdateCardState;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة UpdateCardContent (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 7 حقلًا بترتيبها، فحوص
 * Intrinsics على ['state', 'title']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * UpdateCardContent في smali غلاف يرث UpdateCardContentSource.
 */
public class UpdateCardContentSource {
    protected final UpdateCardState state;
    protected final String title;
    protected final String detail;
    protected final boolean detailIsError;
    protected final String button;
    protected final boolean primary;
    protected final Float progress;

    protected UpdateCardContentSource(UpdateCardState state, String title, String detail, boolean detailIsError, String button, boolean primary, Float progress) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(title, "title");
        this.state = state;
        this.title = title;
        this.detail = detail;
        this.detailIsError = detailIsError;
        this.button = button;
        this.primary = primary;
        this.progress = progress;
    }

    public final UpdateCardState getState() { return state; }
    public final UpdateCardState component1() { return state; }
    public final String getTitle() { return title; }
    public final String component2() { return title; }
    public final String getDetail() { return detail; }
    public final String component3() { return detail; }
    public final boolean getDetailIsError() { return detailIsError; }
    public final boolean component4() { return detailIsError; }
    public final String getButton() { return button; }
    public final String component5() { return button; }
    public final boolean getPrimary() { return primary; }
    public final boolean component6() { return primary; }
    public final Float getProgress() { return progress; }
    public final Float component7() { return progress; }
    public final UpdateCardContent copy(UpdateCardState state, String title, String detail, boolean detailIsError, String button, boolean primary, Float progress) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(title, "title");
        return new UpdateCardContent(state, title, detail, detailIsError, button, primary, progress);
    }

    public static UpdateCardContent copy$default(UpdateCardContent self, UpdateCardState state, String title, String detail, boolean detailIsError, String button, boolean primary, Float progress,
            int mask, Object marker) {
        if ((mask & 1) != 0) state = self.state;
        if ((mask & 2) != 0) title = self.title;
        if ((mask & 4) != 0) detail = self.detail;
        if ((mask & 8) != 0) detailIsError = self.detailIsError;
        if ((mask & 16) != 0) button = self.button;
        if ((mask & 32) != 0) primary = self.primary;
        if ((mask & 64) != 0) progress = self.progress;
        return self.copy(state, title, detail, detailIsError, button, primary, progress);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateCardContent)) return false;
        UpdateCardContent o = (UpdateCardContent) other;
        if (!Intrinsics.areEqual(state, o.state)) return false;
        if (!Intrinsics.areEqual(title, o.title)) return false;
        if (!Intrinsics.areEqual(detail, o.detail)) return false;
        if (detailIsError != o.detailIsError) return false;
        if (!Intrinsics.areEqual(button, o.button)) return false;
        if (primary != o.primary) return false;
        if (!Intrinsics.areEqual(progress, o.progress)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = state.hashCode();
        result = result * 31 + title.hashCode();
        result = result * 31 + (detail != null ? detail.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(detailIsError);
        result = result * 31 + (button != null ? button.hashCode() : 0);
        result = result * 31 + Boolean.hashCode(primary);
        result = result * 31 + (progress != null ? progress.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "UpdateCardContent(state=" + state
            + ", title=" + title
            + ", detail=" + detail
            + ", detailIsError=" + detailIsError
            + ", button=" + button
            + ", primary=" + primary
            + ", progress=" + progress
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.UpdateCardContent
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ UpdateCardContentSource(dev.togo.rider.offlinemap.UpdateCardState a0, java.lang.String a1, java.lang.String a2, boolean a3, java.lang.String a4, boolean a5, java.lang.Float a6, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? false : a3, (mask & 16) != 0 ? null : a4, (mask & 32) != 0 ? true : a5, (mask & 64) != 0 ? null : a6);
    }
}
