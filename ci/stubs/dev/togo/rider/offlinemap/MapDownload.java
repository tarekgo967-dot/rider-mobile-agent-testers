package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.MapDownloadSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث MapDownloadSource. */
public class MapDownload extends MapDownloadSource {
    public static final MapDownload INSTANCE = new MapDownload();
    private MapDownload() { }
    public static class Result
            extends dev.togo.rider.source18419.MapDownloadResultSource {
        public Result(boolean ok, long bytes, String sha256, int fetchedParts,
                int keptParts, int rounds, String reason) {
            super(ok, bytes, sha256, fetchedParts, keptParts, rounds, reason);
        }
        public Result(boolean ok, long bytes, String sha256, int fetchedParts,
                int keptParts, int rounds, String reason, int mask,
                DefaultConstructorMarker marker) {
            super(ok, bytes, sha256, fetchedParts, keptParts, rounds,
                (mask & 0x40) != 0 ? "" : reason);
        }
    }
}
