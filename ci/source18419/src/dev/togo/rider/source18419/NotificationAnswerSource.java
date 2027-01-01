package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.NotificationCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة NotificationCenter$Answer (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['items']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * NotificationCenter$Answer في smali غلاف يرث NotificationAnswerSource.
 */
public class NotificationAnswerSource {
    protected final boolean ok;
    protected final List items;
    protected final String error;

    protected NotificationAnswerSource(boolean ok, List items, String error) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.ok = ok;
        this.items = items;
        this.error = error;
    }

    public final boolean getOk() { return ok; }
    public final boolean component1() { return ok; }
    public final List getItems() { return items; }
    public final List component2() { return items; }
    public final String getError() { return error; }
    public final String component3() { return error; }
    public final NotificationCenter.Answer copy(boolean ok, List items, String error) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new NotificationCenter.Answer(ok, items, error);
    }

    public static NotificationCenter.Answer copy$default(NotificationCenter.Answer self, boolean ok, List items, String error,
            int mask, Object marker) {
        if ((mask & 1) != 0) ok = self.ok;
        if ((mask & 2) != 0) items = self.items;
        if ((mask & 4) != 0) error = self.error;
        return self.copy(ok, items, error);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof NotificationCenter.Answer)) return false;
        NotificationCenter.Answer o = (NotificationCenter.Answer) other;
        if (ok != o.ok) return false;
        if (!Intrinsics.areEqual(items, o.items)) return false;
        if (!Intrinsics.areEqual(error, o.error)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(ok);
        result = result * 31 + items.hashCode();
        result = result * 31 + (error != null ? error.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Answer(ok=" + ok
            + ", items=" + items
            + ", error=" + error
            + ")";
    }
}
