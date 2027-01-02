package dev.togo.rider.offlinemap.routing;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة BrouterEngine$Result$Failed (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 1 حقلًا بترتيبها، فحوص
 * Intrinsics على ['reason']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * BrouterEngine$Result$Failed في smali غلاف يرث BrouterEngine$Result$Failed.
 */
public final class BrouterEngine$Result$Failed extends dev.togo.rider.offlinemap.routing.BrouterEngine.Result {
    protected final String reason;

    public BrouterEngine$Result$Failed(String reason) {
        super((kotlin.jvm.internal.DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public final String getReason() { return reason; }
    public final String component1() { return reason; }
    public final dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed copy(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed(reason);
    }

    public static dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed copy$default(dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed self, String reason,
            int mask, Object marker) {
        if ((mask & 1) != 0) reason = self.reason;
        return self.copy(reason);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed)) return false;
        dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed o = (dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Failed) other;
        if (!Intrinsics.areEqual(reason, o.reason)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = reason.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Failed(reason=" + reason
            + ")";
    }
}
