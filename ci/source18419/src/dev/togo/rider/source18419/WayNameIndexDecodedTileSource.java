package dev.togo.rider.source18419;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18451: نقل WayNameIndex$DecodedTile (package-private) من smali
 * إلى سورس Java مترجم (jadx exit 0 متقاطعًا مع smali tree150).
 * الغلاف بنفس الاسم والكونستركتور العام.
 */
public class WayNameIndexDecodedTileSource {
    private final int extent;
    private final List roads;

    public WayNameIndexDecodedTileSource(int extent, List roads) {
        Intrinsics.checkNotNullParameter(roads, "roads");
        this.extent = extent;
        this.roads = roads;
    }

    public final int getExtent() {
        return this.extent;
    }

    public final List getRoads() {
        return this.roads;
    }
}
