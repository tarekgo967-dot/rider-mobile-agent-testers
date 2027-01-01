package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.UpdatePatchSource;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث UpdatePatchSource. */
public class UpdatePatch extends UpdatePatchSource {
    public static final UpdatePatch INSTANCE = new UpdatePatch();
    private UpdatePatch() { super(); }
    public static class Plan {
        private final int from; private final String url;
        private final String sha256; private final long size;
        public Plan(int from, String url, String sha256, long size) {
            this.from = from; this.url = url; this.sha256 = sha256;
            this.size = size;
        }
        public int getFrom() { return from; }
        public String getUrl() { return url; }
        public String getSha256() { return sha256; }
        public long getSize() { return size; }
    }
}
