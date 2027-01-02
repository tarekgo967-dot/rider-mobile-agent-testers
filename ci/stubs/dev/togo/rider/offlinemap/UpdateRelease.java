package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.UpdateReleaseSource;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث UpdateReleaseSource. */
public class UpdateRelease extends UpdateReleaseSource {
    public UpdateRelease(int versionCode, String version, String apkUrl,
            String sha256, long size, String partsBase, List parts,
            List patches) {
        super(versionCode, version, apkUrl, sha256, size, partsBase, parts,
            patches);
    }
    public UpdateRelease(int versionCode, String version, String apkUrl,
            String sha256, long size, String partsBase, List parts,
            List patches, int mask, DefaultConstructorMarker marker) {
        super(versionCode, version, apkUrl, sha256, size, partsBase, parts,
            patches, mask, marker);
    }
}
