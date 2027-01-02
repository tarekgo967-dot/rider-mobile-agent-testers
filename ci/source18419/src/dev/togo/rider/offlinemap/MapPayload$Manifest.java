package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MapPayload;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة MapPayload$Manifest (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على ['version', 'sha256', 'partsBase', 'parts']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * MapPayload$Manifest في smali غلاف يرث MapPayload$Manifest.
 */
public final class MapPayload$Manifest {
    protected final String version;
    protected final long size;
    protected final String sha256;
    protected final String partsBase;
    protected final List parts;

    public MapPayload$Manifest(String version, long size, String sha256, String partsBase, List parts) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(partsBase, "partsBase");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.version = version;
        this.size = size;
        this.sha256 = sha256;
        this.partsBase = partsBase;
        this.parts = parts;
    }

    public final String getVersion() { return version; }
    public final String component1() { return version; }
    public final long getSize() { return size; }
    public final long component2() { return size; }
    public final String getSha256() { return sha256; }
    public final String component3() { return sha256; }
    public final String getPartsBase() { return partsBase; }
    public final String component4() { return partsBase; }
    public final List getParts() { return parts; }
    public final List component5() { return parts; }

    public final boolean getChunked() {
        return !kotlin.text.StringsKt.isBlank(partsBase)
            && !parts.isEmpty();
    }

    public final MapPayload$Manifest copy(String version, long size, String sha256, String partsBase, List parts) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(partsBase, "partsBase");
        Intrinsics.checkNotNullParameter(parts, "parts");
        return new MapPayload$Manifest(version, size, sha256, partsBase, parts);
    }

    public static MapPayload$Manifest copy$default(MapPayload$Manifest self, String version, long size, String sha256, String partsBase, List parts,
            int mask, Object marker) {
        if ((mask & 1) != 0) version = self.version;
        if ((mask & 2) != 0) size = self.size;
        if ((mask & 4) != 0) sha256 = self.sha256;
        if ((mask & 8) != 0) partsBase = self.partsBase;
        if ((mask & 16) != 0) parts = self.parts;
        return self.copy(version, size, sha256, partsBase, parts);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof MapPayload$Manifest)) return false;
        MapPayload$Manifest o = (MapPayload$Manifest) other;
        if (!Intrinsics.areEqual(version, o.version)) return false;
        if (size != o.size) return false;
        if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
        if (!Intrinsics.areEqual(partsBase, o.partsBase)) return false;
        if (!Intrinsics.areEqual(parts, o.parts)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = version.hashCode();
        result = result * 31 + Long.hashCode(size);
        result = result * 31 + sha256.hashCode();
        result = result * 31 + partsBase.hashCode();
        result = result * 31 + parts.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Manifest(version=" + version
            + ", size=" + size
            + ", sha256=" + sha256
            + ", partsBase=" + partsBase
            + ", parts=" + parts
            + ")";
    }
}
