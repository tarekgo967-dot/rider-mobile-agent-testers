package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapDownload;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة MapDownload$Result (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 7 حقلًا بترتيبها، فحوص
 * Intrinsics على ['sha256', 'reason']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * MapDownload$Result في smali غلاف يرث MapDownloadResultSource.
 */
public class MapDownloadResultSource {
    protected final boolean ok;
    protected final long bytes;
    protected final String sha256;
    protected final int fetchedParts;
    protected final int keptParts;
    protected final int rounds;
    protected final String reason;

    protected MapDownloadResultSource(boolean ok, long bytes, String sha256, int fetchedParts, int keptParts, int rounds, String reason) {
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.ok = ok;
        this.bytes = bytes;
        this.sha256 = sha256;
        this.fetchedParts = fetchedParts;
        this.keptParts = keptParts;
        this.rounds = rounds;
        this.reason = reason;
    }

    public final boolean getOk() { return ok; }
    public final boolean component1() { return ok; }
    public final long getBytes() { return bytes; }
    public final long component2() { return bytes; }
    public final String getSha256() { return sha256; }
    public final String component3() { return sha256; }
    public final int getFetchedParts() { return fetchedParts; }
    public final int component4() { return fetchedParts; }
    public final int getKeptParts() { return keptParts; }
    public final int component5() { return keptParts; }
    public final int getRounds() { return rounds; }
    public final int component6() { return rounds; }
    public final String getReason() { return reason; }
    public final String component7() { return reason; }
    public final MapDownload.Result copy(boolean ok, long bytes, String sha256, int fetchedParts, int keptParts, int rounds, String reason) {
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new MapDownload.Result(ok, bytes, sha256, fetchedParts, keptParts, rounds, reason);
    }

    public static MapDownload.Result copy$default(MapDownload.Result self, boolean ok, long bytes, String sha256, int fetchedParts, int keptParts, int rounds, String reason,
            int mask, Object marker) {
        if ((mask & 1) != 0) ok = self.ok;
        if ((mask & 2) != 0) bytes = self.bytes;
        if ((mask & 4) != 0) sha256 = self.sha256;
        if ((mask & 8) != 0) fetchedParts = self.fetchedParts;
        if ((mask & 16) != 0) keptParts = self.keptParts;
        if ((mask & 32) != 0) rounds = self.rounds;
        if ((mask & 64) != 0) reason = self.reason;
        return self.copy(ok, bytes, sha256, fetchedParts, keptParts, rounds, reason);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MapDownload.Result)) return false;
        MapDownload.Result o = (MapDownload.Result) other;
        if (ok != o.ok) return false;
        if (bytes != o.bytes) return false;
        if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
        if (fetchedParts != o.fetchedParts) return false;
        if (keptParts != o.keptParts) return false;
        if (rounds != o.rounds) return false;
        if (!Intrinsics.areEqual(reason, o.reason)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(ok);
        result = result * 31 + Long.hashCode(bytes);
        result = result * 31 + sha256.hashCode();
        result = result * 31 + fetchedParts;
        result = result * 31 + keptParts;
        result = result * 31 + rounds;
        result = result * 31 + reason.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Result(ok=" + ok
            + ", bytes=" + bytes
            + ", sha256=" + sha256
            + ", fetchedParts=" + fetchedParts
            + ", keptParts=" + keptParts
            + ", rounds=" + rounds
            + ", reason=" + reason
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.MapDownload.Result
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ MapDownloadResultSource(boolean a0, long a1, java.lang.String a2, int a3, int a4, int a5, java.lang.String a6, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, a4, a5, (mask & 64) != 0 ? "" : a6);
    }
}
