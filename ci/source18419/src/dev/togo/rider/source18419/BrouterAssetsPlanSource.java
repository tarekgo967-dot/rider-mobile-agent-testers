package dev.togo.rider.source18419;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة BrouterAssets$Plan (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على ['files', 'marker']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * BrouterAssets$Plan في smali غلاف يرث BrouterAssetsPlanSource.
 */
public class BrouterAssetsPlanSource {
    protected final List files;
    protected final String marker;

    protected BrouterAssetsPlanSource(List files, String marker) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(marker, "marker");
        this.files = files;
        this.marker = marker;
    }

    public final List getFiles() { return files; }
    public final List component1() { return files; }
    public final String getMarker() { return marker; }
    public final String component2() { return marker; }
    public final dev.togo.rider.offlinemap.routing.BrouterAssets.Plan copy(List files, String marker) {
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(marker, "marker");
        return new dev.togo.rider.offlinemap.routing.BrouterAssets.Plan(files, marker);
    }

    public static dev.togo.rider.offlinemap.routing.BrouterAssets.Plan copy$default(dev.togo.rider.offlinemap.routing.BrouterAssets.Plan self, List files, String marker,
            int mask, Object markerObj) {
        if ((mask & 1) != 0) files = self.files;
        if ((mask & 2) != 0) marker = self.marker;
        return self.copy(files, marker);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.BrouterAssets.Plan)) return false;
        dev.togo.rider.offlinemap.routing.BrouterAssets.Plan o = (dev.togo.rider.offlinemap.routing.BrouterAssets.Plan) other;
        if (!Intrinsics.areEqual(files, o.files)) return false;
        if (!Intrinsics.areEqual(marker, o.marker)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = files.hashCode();
        result = result * 31 + marker.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Plan(files=" + files
            + ", marker=" + marker
            + ")";
    }
}
