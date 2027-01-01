package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.MapDownloadSource;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث MapDownloadSource. */
public class MapDownload extends MapDownloadSource {
    public static final MapDownload INSTANCE = new MapDownload();
    private MapDownload() { }
    public static class Result {
        private final boolean ok; private final long bytes;
        private final String sha256; private final int fetchedParts;
        private final int keptParts; private final int rounds;
        private final String reason;
        public Result(boolean ok, long bytes, String sha256, int fetchedParts,
                int keptParts, int rounds, String reason) {
            this.ok = ok; this.bytes = bytes; this.sha256 = sha256;
            this.fetchedParts = fetchedParts; this.keptParts = keptParts;
            this.rounds = rounds; this.reason = reason;
        }
        public Result(boolean ok, long bytes, String sha256, int fetchedParts,
                int keptParts, int rounds, String reason, int mask,
                DefaultConstructorMarker marker) {
            this(ok, bytes, sha256, fetchedParts, keptParts, rounds,
                (mask & 0x40) != 0 ? "" : reason);
        }
        public boolean getOk() { return ok; }
        public long getBytes() { return bytes; }
        public String getSha256() { return sha256; }
        public int getFetchedParts() { return fetchedParts; }
        public int getKeptParts() { return keptParts; }
        public int getRounds() { return rounds; }
        public String getReason() { return reason; }
    }
}
