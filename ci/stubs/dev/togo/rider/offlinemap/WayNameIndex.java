package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الغلافات الحقيقية ترث سورس 18451. */
public final class WayNameIndex extends dev.togo.rider.source18419.WayNameIndexSource {
    private static final Companion Companion = new Companion(null);
    public static final int CACHE_TILES = 64;
    public static final double DEFAULT_RADIUS_METERS = 40.0d;
    public static final double EARTH_CIRCUMFERENCE_METERS = 4.0075016686E7d;
    public static final String LAYER_ROADS = "transportation";
    public static final String LAYER_ROAD_NAMES = "transportation_name";
    public static final String TAG = "WayNameIndex";
    private static final int[] ZOOMS = {16, 15, 14};
    public WayNameIndex(LocalTileArchive archive) { super(archive); }
    public static final int[] access$getZOOMS$cp() { return ZOOMS; }
    public static final class Companion extends dev.togo.rider.source18419.WayNameIndexCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(); }
    }
    static final class Proto extends dev.togo.rider.source18419.WayNameIndexProtoSource {
        public Proto(byte[] bytes) { super(bytes); }
    }
    static final class NamedRoad extends dev.togo.rider.source18419.WayNameIndexNamedRoadSource {
        public NamedRoad(String name, java.util.List lines) { super(name, lines); }
    }
    static final class DecodedTile extends dev.togo.rider.source18419.WayNameIndexDecodedTileSource {
        public DecodedTile(int extent, java.util.List roads) { super(extent, roads); }
    }
}
