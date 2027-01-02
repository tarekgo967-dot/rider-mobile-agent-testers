package dev.togo.rider.offlinemap.routing;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة OsrmEngine$Outcome$Failed (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 1 حقلًا بترتيبها، فحوص
 * Intrinsics على ['reason']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * OsrmEngine$Outcome$Failed في smali غلاف يرث OsrmEngine$Outcome$Failed.
 */
public final class OsrmEngine$Outcome$Failed extends dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome {
    protected final String reason;

    public OsrmEngine$Outcome$Failed(String reason) {
        super((kotlin.jvm.internal.DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public final String getReason() { return reason; }
    public final String component1() { return reason; }
    public final dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed copy(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed(reason);
    }

    public static dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed copy$default(dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed self, String reason,
            int mask, Object marker) {
        if ((mask & 1) != 0) reason = self.reason;
        return self.copy(reason);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed)) return false;
        dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed o = (dev.togo.rider.offlinemap.routing.OsrmEngine$Outcome$Failed) other;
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
