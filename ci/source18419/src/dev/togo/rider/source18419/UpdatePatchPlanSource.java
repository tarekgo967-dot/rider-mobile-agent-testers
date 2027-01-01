package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.UpdatePatch;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة UpdatePatch$Plan (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['url', 'sha256']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * UpdatePatch$Plan في smali غلاف يرث UpdatePatchPlanSource.
 */
public class UpdatePatchPlanSource {
    protected final int from;
    protected final String url;
    protected final String sha256;
    protected final long size;

    protected UpdatePatchPlanSource(int from, String url, String sha256, long size) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        this.from = from;
        this.url = url;
        this.sha256 = sha256;
        this.size = size;
    }

    public final int getFrom() { return from; }
    public final int component1() { return from; }
    public final String getUrl() { return url; }
    public final String component2() { return url; }
    public final String getSha256() { return sha256; }
    public final String component3() { return sha256; }
    public final long getSize() { return size; }
    public final long component4() { return size; }
    public final UpdatePatch.Plan copy(int from, String url, String sha256, long size) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        return new UpdatePatch.Plan(from, url, sha256, size);
    }

    public static UpdatePatch.Plan copy$default(UpdatePatch.Plan self, int from, String url, String sha256, long size,
            int mask, Object marker) {
        if ((mask & 1) != 0) from = self.from;
        if ((mask & 2) != 0) url = self.url;
        if ((mask & 4) != 0) sha256 = self.sha256;
        if ((mask & 8) != 0) size = self.size;
        return self.copy(from, url, sha256, size);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdatePatch.Plan)) return false;
        UpdatePatch.Plan o = (UpdatePatch.Plan) other;
        if (from != o.from) return false;
        if (!Intrinsics.areEqual(url, o.url)) return false;
        if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
        if (size != o.size) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = from;
        result = result * 31 + url.hashCode();
        result = result * 31 + sha256.hashCode();
        result = result * 31 + Long.hashCode(size);
        return result;
    }

    @Override public String toString() {
        return "Plan(from=" + from
            + ", url=" + url
            + ", sha256=" + sha256
            + ", size=" + size
            + ")";
    }
}
