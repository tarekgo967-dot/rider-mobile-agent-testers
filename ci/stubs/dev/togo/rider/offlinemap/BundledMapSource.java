package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الغلاف الحقيقي يرث BundledMapSourceSource (18452). */
public final class BundledMapSource
        extends dev.togo.rider.source18419.BundledMapSourceSource {
    public BundledMapSource(android.content.res.AssetManager assets, java.io.File file)
            throws java.io.IOException {
        super(assets, file);
    }
    public BundledMapSource(android.content.res.AssetManager assets, java.io.File file,
            int mask, kotlin.jvm.internal.DefaultConstructorMarker marker)
            throws java.io.IOException {
        super(assets, file, mask, marker);
    }
    public static final class Companion
            extends dev.togo.rider.source18419.BundledMapSourceCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(); }
        public static final java.util.List access$initialTiles(Companion companion) {
            return companion.initialTiles();
        }
    }
}
