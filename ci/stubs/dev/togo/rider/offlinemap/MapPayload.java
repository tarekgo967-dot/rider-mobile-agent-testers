package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: MapPayload الحقيقية غلاف smali يرث MapPayloadSource. */
public class MapPayload extends dev.togo.rider.source18419.MapPayloadSource {
    public static final MapPayload INSTANCE = new MapPayload();
    private MapPayload() { super(); }
    public static class Manifest extends dev.togo.rider.source18419.MapManifestSource {
        public Manifest(String version, long size, String sha256, String partsBase, java.util.List parts) { super(version, size, sha256, partsBase, parts); }
    }
}
