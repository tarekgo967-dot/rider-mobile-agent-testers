package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.UpdatePatchSource;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث UpdatePatchSource. */
public class UpdatePatch extends UpdatePatchSource {
    public static final UpdatePatch INSTANCE = new UpdatePatch();
    private UpdatePatch() { super(); }
    public static class Plan extends dev.togo.rider.source18419.UpdatePatchPlanSource {
        public Plan(int from, String url, String sha256, long size) { super(from, url, sha256, size); }
    }
}
