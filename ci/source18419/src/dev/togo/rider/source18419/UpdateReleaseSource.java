package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.UpdatePatch;
import dev.togo.rider.offlinemap.UpdateRelease;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة UpdateRelease (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 8 حقلًا بترتيبها، فحوص
 * Intrinsics على ['version', 'apkUrl', 'sha256', 'parts', 'patches']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * UpdateRelease في smali غلاف يرث UpdateReleaseSource.
 */
public class UpdateReleaseSource {
    protected final int versionCode;
    protected final String version;
    protected final String apkUrl;
    protected final String sha256;
    protected final long size;
    protected final String partsBase;
    protected final List parts;
    protected final List patches;

    protected UpdateReleaseSource(int versionCode, String version, String apkUrl, String sha256, long size, String partsBase, List parts, List patches) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(patches, "patches");
        this.versionCode = versionCode;
        this.version = version;
        this.apkUrl = apkUrl;
        this.sha256 = sha256;
        this.size = size;
        this.partsBase = partsBase;
        this.parts = parts;
        this.patches = patches;
    }

    public final int getVersionCode() { return versionCode; }
    public final int component1() { return versionCode; }
    public final String getVersion() { return version; }
    public final String component2() { return version; }
    public final String getApkUrl() { return apkUrl; }
    public final String component3() { return apkUrl; }
    public final String getSha256() { return sha256; }
    public final String component4() { return sha256; }
    public final long getSize() { return size; }
    public final long component5() { return size; }
    public final String getPartsBase() { return partsBase; }
    public final String component6() { return partsBase; }
    public final List getParts() { return parts; }
    public final List component7() { return parts; }
    public final List getPatches() { return patches; }
    public final List component8() { return patches; }

    public final boolean getChunked() {
        return partsBase != null && !parts.isEmpty();
    }

    public final UpdatePatch.Plan patchFrom(int from) {
        for (Object item : patches) {
            UpdatePatch.Plan plan = (UpdatePatch.Plan) item;
            if (plan.getFrom() == from) return plan;
        }
        return null;
    }

    public final UpdateRelease copy(int versionCode, String version, String apkUrl, String sha256, long size, String partsBase, List parts, List patches) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(patches, "patches");
        return new UpdateRelease(versionCode, version, apkUrl, sha256, size, partsBase, parts, patches);
    }

    public static UpdateRelease copy$default(UpdateRelease self, int versionCode, String version, String apkUrl, String sha256, long size, String partsBase, List parts, List patches,
            int mask, Object marker) {
        if ((mask & 1) != 0) versionCode = self.versionCode;
        if ((mask & 2) != 0) version = self.version;
        if ((mask & 4) != 0) apkUrl = self.apkUrl;
        if ((mask & 8) != 0) sha256 = self.sha256;
        if ((mask & 16) != 0) size = self.size;
        if ((mask & 32) != 0) partsBase = self.partsBase;
        if ((mask & 64) != 0) parts = self.parts;
        if ((mask & 128) != 0) patches = self.patches;
        return self.copy(versionCode, version, apkUrl, sha256, size, partsBase, parts, patches);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof UpdateRelease)) return false;
        UpdateRelease o = (UpdateRelease) other;
        if (versionCode != o.versionCode) return false;
        if (!Intrinsics.areEqual(version, o.version)) return false;
        if (!Intrinsics.areEqual(apkUrl, o.apkUrl)) return false;
        if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
        if (size != o.size) return false;
        if (!Intrinsics.areEqual(partsBase, o.partsBase)) return false;
        if (!Intrinsics.areEqual(parts, o.parts)) return false;
        if (!Intrinsics.areEqual(patches, o.patches)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = versionCode;
        result = result * 31 + version.hashCode();
        result = result * 31 + apkUrl.hashCode();
        result = result * 31 + sha256.hashCode();
        result = result * 31 + Long.hashCode(size);
        result = result * 31 + (partsBase != null ? partsBase.hashCode() : 0);
        result = result * 31 + parts.hashCode();
        result = result * 31 + patches.hashCode();
        return result;
    }

    @Override public String toString() {
        return "UpdateRelease(versionCode=" + versionCode
            + ", version=" + version
            + ", apkUrl=" + apkUrl
            + ", sha256=" + sha256
            + ", size=" + size
            + ", partsBase=" + partsBase
            + ", parts=" + parts
            + ", patches=" + patches
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.UpdateRelease
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ UpdateReleaseSource(int a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, long a4, java.lang.String a5, java.util.List a6, java.util.List a7, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, a4, (mask & 32) != 0 ? null : a5, (mask & 64) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a6, (mask & 128) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a7);
    }
}
