package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.source18419.*;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class BreakFlag {

    private static final String PREFS = "rider-break";
    private static final String STATE = "break_state";
    private static final String TAG = "RiderBreak";

    public BreakFlag() {
    }

    public final BreakFlag.State status(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String stored = context.getSharedPreferences(PREFS, 0)
                .getString(STATE, null);
        if (stored != null) {
            try {
                JSONObject json = new JSONObject(stored);
                String installation = json.optString("installation", "");
                Intrinsics.checkNotNull(installation);
                if (installation.length() > 0) {
                    int v = json.optInt("v", 1);
                    boolean paused = json.optBoolean("paused", false);
                    int generation = json.optInt("generation", 0);
                    JSONArray pending = json.optJSONArray("pending_retires");
                    if (pending == null) {
                        pending = new JSONArray();
                    } else {
                        Intrinsics.checkNotNull(pending);
                    }
                    return new BreakFlag.State(v, paused, installation,
                            generation, pending,
                            json.optBoolean("corrupt", false));
                }
            } catch (Throwable th) {
                // runCatching الأصلي: الفشل يسقط لإنشاء حالة جديدة
            }
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        BreakFlag.State state = new BreakFlag.State(1, false, uuid, 0,
                new JSONArray(), false);
        save(context, state);
        Log.i(TAG, "break-state init installation=" + state.getInstallation());
        return state;
    }

    private final void save(Context context, BreakFlag.State state) {
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                    .putString(STATE, state.toJson().toString()).apply();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean isOn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return status(context).getPaused();
    }

    public final void set(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        BreakFlag.State current = status(context);
        BreakFlag.State next = BreakFlag.State.copy$default(current, 0, on,
                null, current.getGeneration() + 1, null, false, 53, null);
        save(context, next);
        SharedPreferences.Editor edit = context
                .getSharedPreferences(PREFS, 0).edit();
        (on ? edit.putLong("break_started_at", System.currentTimeMillis())
                : edit.remove("break_started_at")).apply();
        Log.i(TAG, "break-set on=" + on + " generation="
                + next.getGeneration());
    }

    public final BreakFlag.ManualEnd manualEnd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BreakFlag.State current = status(context);
        BreakFlag.State next = BreakFlag.State.copy$default(current, 0, false,
                null, current.getGeneration() + 1, new JSONArray(), false, 37,
                null);
        try {
            save(context, next);
            Log.i(TAG, "break-manual-end ok paused=false generation="
                    + next.getGeneration());
            return new BreakFlag.ManualEnd(false, false, null);
        } catch (Exception e) {
            Log.w(TAG, "break-manual-end failed reason=" + e.getMessage());
            return new BreakFlag.ManualEnd(current.getPaused(), false,
                    "LOCAL_END_UNCONFIRMED");
        }
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        set(context, false);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.BreakFlag بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.BreakFlag INSTANCE = new dev.togo.rider.offlinemap.BreakFlag();
    public static final class State {

        protected final int v;
        protected final boolean paused;
        protected final String installation;
        protected final int generation;
        protected final org.json.JSONArray pendingRetires;
        protected final boolean corrupt;

        public State(int v, boolean paused, String installation, int generation, org.json.JSONArray pendingRetires, boolean corrupt) {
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
    public static final class ManualEnd {

        protected final boolean paused;
        protected final boolean workPermission;
        protected final String error;

        public ManualEnd(boolean paused, boolean workPermission, String error) {
            this.paused = paused;
            this.workPermission = workPermission;
            this.error = error;
        }

        public final boolean getPaused() { return paused; }
        public final boolean component1() { return paused; }
        public final boolean getWorkPermission() { return workPermission; }
        public final boolean component2() { return workPermission; }
        public final String getError() { return error; }
        public final String component3() { return error; }
        public final BreakFlag.ManualEnd copy(boolean paused, boolean workPermission, String error) {
            return new BreakFlag.ManualEnd(paused, workPermission, error);
        }

        public static BreakFlag.ManualEnd copy$default(BreakFlag.ManualEnd self, boolean paused, boolean workPermission, String error,
                int mask, Object marker) {
            if ((mask & 1) != 0) paused = self.paused;
            if ((mask & 2) != 0) workPermission = self.workPermission;
            if ((mask & 4) != 0) error = self.error;
            return self.copy(paused, workPermission, error);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof BreakFlag.ManualEnd)) return false;
            BreakFlag.ManualEnd o = (BreakFlag.ManualEnd) other;
            if (paused != o.paused) return false;
            if (workPermission != o.workPermission) return false;
            if (!Intrinsics.areEqual(error, o.error)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(paused);
            result = result * 31 + Boolean.hashCode(workPermission);
            result = result * 31 + (error != null ? error.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "ManualEnd(paused=" + paused
                + ", workPermission=" + workPermission
                + ", error=" + error
                + ")";
        }
    }
}
