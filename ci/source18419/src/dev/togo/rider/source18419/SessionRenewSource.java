package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Session;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة Session$Renew (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['basis']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * Session$Renew في smali غلاف يرث SessionRenewSource.
 */
public class SessionRenewSource {
    protected final long ttlSeconds;
    protected final long renewAtMillis;
    protected final String basis;

    protected SessionRenewSource(long ttlSeconds, long renewAtMillis, String basis) {
        Intrinsics.checkNotNullParameter(basis, "basis");
        this.ttlSeconds = ttlSeconds;
        this.renewAtMillis = renewAtMillis;
        this.basis = basis;
    }

    public final long getTtlSeconds() { return ttlSeconds; }
    public final long component1() { return ttlSeconds; }
    public final long getRenewAtMillis() { return renewAtMillis; }
    public final long component2() { return renewAtMillis; }
    public final String getBasis() { return basis; }
    public final String component3() { return basis; }

    public final String line(long nowMillis) {
        long inSeconds = renewAtMillis > 0
            ? (renewAtMillis - nowMillis) / 1000L : -1L;
        return "session-renew ttl_s=" + ttlSeconds
            + " in_s=" + inSeconds + " basis=" + basis;
    }

    public final Session.Renew copy(long ttlSeconds, long renewAtMillis, String basis) {
        Intrinsics.checkNotNullParameter(basis, "basis");
        return new Session.Renew(ttlSeconds, renewAtMillis, basis);
    }

    public static Session.Renew copy$default(Session.Renew self, long ttlSeconds, long renewAtMillis, String basis,
            int mask, Object marker) {
        if ((mask & 1) != 0) ttlSeconds = self.ttlSeconds;
        if ((mask & 2) != 0) renewAtMillis = self.renewAtMillis;
        if ((mask & 4) != 0) basis = self.basis;
        return self.copy(ttlSeconds, renewAtMillis, basis);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Session.Renew)) return false;
        Session.Renew o = (Session.Renew) other;
        if (ttlSeconds != o.ttlSeconds) return false;
        if (renewAtMillis != o.renewAtMillis) return false;
        if (!Intrinsics.areEqual(basis, o.basis)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Long.hashCode(ttlSeconds);
        result = result * 31 + Long.hashCode(renewAtMillis);
        result = result * 31 + basis.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Renew(ttlSeconds=" + ttlSeconds
            + ", renewAtMillis=" + renewAtMillis
            + ", basis=" + basis
            + ")";
    }
}
