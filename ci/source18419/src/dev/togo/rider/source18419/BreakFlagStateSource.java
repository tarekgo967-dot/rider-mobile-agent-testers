package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.BreakFlag;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة BreakFlag$State (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 6 حقلًا بترتيبها، فحوص
 * Intrinsics على ['installation', 'pendingRetires']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * BreakFlag$State في smali غلاف يرث BreakFlagStateSource.
 */
public class BreakFlagStateSource {
    protected final int v;
    protected final boolean paused;
    protected final String installation;
    protected final int generation;
    protected final org.json.JSONArray pendingRetires;
    protected final boolean corrupt;

    protected BreakFlagStateSource(int v, boolean paused, String installation, int generation, org.json.JSONArray pendingRetires, boolean corrupt) {
        Intrinsics.checkNotNullParameter(installation, "installation");
        Intrinsics.checkNotNullParameter(pendingRetires, "pendingRetires");
        this.v = v;
        this.paused = paused;
        this.installation = installation;
        this.generation = generation;
        this.pendingRetires = pendingRetires;
        this.corrupt = corrupt;
    }

    public final int getV() { return v; }
    public final int component1() { return v; }
    public final boolean getPaused() { return paused; }
    public final boolean component2() { return paused; }
    public final String getInstallation() { return installation; }
    public final String component3() { return installation; }
    public final int getGeneration() { return generation; }
    public final int component4() { return generation; }
    public final org.json.JSONArray getPendingRetires() { return pendingRetires; }
    public final org.json.JSONArray component5() { return pendingRetires; }
    public final boolean getCorrupt() { return corrupt; }
    public final boolean component6() { return corrupt; }

    public final org.json.JSONObject pendingRetire() {
        return pendingRetires.length() > 0
            ? pendingRetires.optJSONObject(0) : null;
    }

    public final org.json.JSONObject toJson() throws org.json.JSONException {
        org.json.JSONObject out = new org.json.JSONObject()
            .put("v", v)
            .put("paused", paused)
            .put("installation", (Object) installation)
            .put("generation", generation)
            .put("pending_retires", (Object) pendingRetires)
            .put("corrupt", corrupt);
        Intrinsics.checkNotNullExpressionValue(out, "put(...)");
        return out;
    }

    public final BreakFlag.State copy(int v, boolean paused, String installation, int generation, org.json.JSONArray pendingRetires, boolean corrupt) {
        Intrinsics.checkNotNullParameter(installation, "installation");
        Intrinsics.checkNotNullParameter(pendingRetires, "pendingRetires");
        return new BreakFlag.State(v, paused, installation, generation, pendingRetires, corrupt);
    }

    public static BreakFlag.State copy$default(BreakFlag.State self, int v, boolean paused, String installation, int generation, org.json.JSONArray pendingRetires, boolean corrupt,
            int mask, Object marker) {
        if ((mask & 1) != 0) v = self.v;
        if ((mask & 2) != 0) paused = self.paused;
        if ((mask & 4) != 0) installation = self.installation;
        if ((mask & 8) != 0) generation = self.generation;
        if ((mask & 16) != 0) pendingRetires = self.pendingRetires;
        if ((mask & 32) != 0) corrupt = self.corrupt;
        return self.copy(v, paused, installation, generation, pendingRetires, corrupt);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof BreakFlag.State)) return false;
        BreakFlag.State o = (BreakFlag.State) other;
        if (v != o.v) return false;
        if (paused != o.paused) return false;
        if (!Intrinsics.areEqual(installation, o.installation)) return false;
        if (generation != o.generation) return false;
        if (!Intrinsics.areEqual(pendingRetires, o.pendingRetires)) return false;
        if (corrupt != o.corrupt) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = v;
        result = result * 31 + Boolean.hashCode(paused);
        result = result * 31 + installation.hashCode();
        result = result * 31 + generation;
        result = result * 31 + pendingRetires.hashCode();
        result = result * 31 + Boolean.hashCode(corrupt);
        return result;
    }

    @Override public String toString() {
        return "State(v=" + v
            + ", paused=" + paused
            + ", installation=" + installation
            + ", generation=" + generation
            + ", pendingRetires=" + pendingRetires
            + ", corrupt=" + corrupt
            + ")";
    }
}
