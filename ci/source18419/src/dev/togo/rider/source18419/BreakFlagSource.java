package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.offlinemap.BreakFlag;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18454: نقل BreakFlag (object الاستراحة) من smali إلى سورس Java
 * مترجم (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس مفاتيح
 * SharedPreferences ونصوص اللوج وزيادات generation؛ INSTANCE
 * وclinit في الغلاف بنفس التوقيع. لا بدء استراحة في البوابة.
 */
public class BreakFlagSource {
    private static final String PREFS = "rider-break";
    private static final String STATE = "break_state";
    private static final String TAG = "RiderBreak";

    protected BreakFlagSource() {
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
    public static dev.togo.rider.offlinemap.BreakFlag clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.BreakFlag();
    }
}
