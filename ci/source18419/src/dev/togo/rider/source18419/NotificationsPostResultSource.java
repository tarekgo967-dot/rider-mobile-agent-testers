package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Notifications;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة Notifications$PostResult (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * Notifications$PostResult في smali غلاف يرث NotificationsPostResultSource.
 */
public class NotificationsPostResultSource {
    protected final boolean posted;
    protected final String reason;

    protected NotificationsPostResultSource(boolean posted, String reason) {
        this.posted = posted;
        this.reason = reason;
    }

    public final boolean getPosted() { return posted; }
    public final boolean component1() { return posted; }
    public final String getReason() { return reason; }
    public final String component2() { return reason; }
    public final Notifications.PostResult copy(boolean posted, String reason) {
        return new Notifications.PostResult(posted, reason);
    }

    public static Notifications.PostResult copy$default(Notifications.PostResult self, boolean posted, String reason,
            int mask, Object marker) {
        if ((mask & 1) != 0) posted = self.posted;
        if ((mask & 2) != 0) reason = self.reason;
        return self.copy(posted, reason);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Notifications.PostResult)) return false;
        Notifications.PostResult o = (Notifications.PostResult) other;
        if (posted != o.posted) return false;
        if (!Intrinsics.areEqual(reason, o.reason)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(posted);
        result = result * 31 + (reason != null ? reason.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "PostResult(posted=" + posted
            + ", reason=" + reason
            + ")";
    }
}
