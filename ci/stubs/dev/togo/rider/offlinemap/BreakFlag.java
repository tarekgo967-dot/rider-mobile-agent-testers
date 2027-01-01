package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الغلاف الحقيقي يرث BreakFlagSource (18454). */
public final class BreakFlag
        extends dev.togo.rider.source18419.BreakFlagSource {
    public static final BreakFlag INSTANCE = new BreakFlag();
    private BreakFlag() { super(); }
    public static class State extends dev.togo.rider.source18419.BreakFlagStateSource {
        public State(int v, boolean paused, String installation, int generation, org.json.JSONArray pendingRetires, boolean corrupt) { super(v, paused, installation, generation, pendingRetires, corrupt); }
    }
    public static class ManualEnd extends dev.togo.rider.source18419.BreakManualEndSource {
        public ManualEnd(boolean paused, boolean workPermission, String error) { super(paused, workPermission, error); }
    }
}
