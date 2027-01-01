package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.UpdatePatchSource;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث UpdatePatchSource. */
public class UpdatePatch extends UpdatePatchSource {
    public static final UpdatePatch INSTANCE = new UpdatePatch();
    private UpdatePatch() { super(); }
    public static class Plan {
        public Plan(int from, String url, String sha256, long size) { }
        public int getFrom() { return 0; }
        public String getUrl() { return null; }
        public String getSha256() { return null; }
        public long getSize() { return 0L; }
    }
}
