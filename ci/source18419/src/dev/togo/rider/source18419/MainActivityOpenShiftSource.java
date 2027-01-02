package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.ArrivalStamp;
import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.First102;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Offline102;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.WriteKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/** 18480: openShift من الرئيسي MainActivity (خام 1,630
 * سطر smali في tree179) منقولة حرفيًا من jadx177 مع
 * مراجعة smali؛ الغلاف في MainActivity.smali بنفس
 * التوقيع والأعلام يفوّض لهذه static. الحقول تبقى في
 * الرئيسي (location العامة مباشرة) والنداءات المنقولة
 * لHelpersSource. لا تغيير سلوك/شكل؛ رفع علم فقط:
 * private final -> public static في السورس. */
public final class MainActivityOpenShiftSource {
    private MainActivityOpenShiftSource() {
    }

    public static MainActivity.ShiftStart openShift(MainActivity self,
            String jwt) throws org.json.JSONException {
        if (Offline102.isStale()) {
            return new MainActivity.ShiftStart(false, false,
                    "STALE_OFFLINE",
                    "البيانات قديمة وقد تكون الإدارة غيّرتها. التسليم والتحصيل وتغيير الترتيب يحتاجون اتصالًا وتأكيد الخادم.",
                    2, null);
        }
        DataApiClient.Outcome state = new DataApiClient(jwt).state();
        if (!state.getOk()) {
            String error = state.getError();
            Log.w(MainActivity.TAG, "shift-start refused reason=state code="
                    + (error != null ? error : "-"));
            return new MainActivity.ShiftStart(false, false,
                    state.getError(), "تعذر تأكيد حالة المناوبة الآن.",
                    2, null);
        }
        JSONObject stateOf = Assignments.INSTANCE.stateOf(state.getRow());
        JSONObject workPermission = stateOf != null
                ? stateOf.optJSONObject("work_permission") : null;
        if (workPermission == null
                || !workPermission.has("can_operate")) {
            Log.w(MainActivity.TAG,
                    "shift-start refused reason=no-work-permission");
            return new MainActivity.ShiftStart(false, false,
                    "WS_UNKNOWN", "تعذر تأكيد حالة المناوبة الآن.",
                    2, null);
        }
        if (workPermission.optBoolean("can_operate", false)
                || MainActivityHelpersSource.text(self, workPermission,
                        "open_shift_id").length() > 0
                || MainActivityHelpersSource.text(self, workPermission,
                        "started_shift_id").length() > 0) {
            boolean canOperate =
                    workPermission.optBoolean("can_operate", false);
            String openShiftId = MainActivityHelpersSource.text(self,
                    workPermission, "open_shift_id");
            Log.i(MainActivity.TAG,
                    "shift-start reconciled already-open can_operate="
                    + canOperate + " open_shift_id="
                    + (openShiftId.length() == 0 ? "-" : openShiftId));
            return new MainActivity.ShiftStart(true, true, null, null,
                    12, null);
        }
        String planId = MainActivityHelpersSource.text(self,
                workPermission, "plan_id");
        String startsAt = MainActivityHelpersSource.text(self,
                workPermission, "starts_at");
        String endsAt = MainActivityHelpersSource.text(self,
                workPermission, "ends_at");
        Log.i(MainActivity.TAG, "shift-start plan="
                + (planId.length() == 0 ? "-" : planId)
                + " starts_at="
                + (startsAt.length() == 0 ? "-" : startsAt)
                + " ends_at=" + (endsAt.length() == 0 ? "-" : endsAt)
                + " can_start="
                + workPermission.optBoolean("can_start", false)
                + " can_ack="
                + workPermission.optBoolean("can_ack", false));
        if (StringsKt.isBlank(planId) || StringsKt.isBlank(startsAt)
                || StringsKt.isBlank(endsAt)) {
            Log.w(MainActivity.TAG,
                    "shift-start refused reason=plan-incomplete");
            return new MainActivity.ShiftStart(false, false,
                    "WS_UNKNOWN", "بيانات المناوبة غير مكتملة.",
                    2, null);
        }
        if (workPermission.optBoolean("can_ack", false)) {
            String keyFor = WriteKey.INSTANCE.keyFor(self, "shift_ack",
                    planId, "plan=" + planId + ";" + startsAt);
            JSONObject ack = new JSONObject()
                    .put("kind", "rider_shift_ack")
                    .put("plan_id", planId)
                    .put("expected_starts_at", startsAt)
                    .put("expected_ends_at", endsAt)
                    .put("reason", "تأكيد استلام المناوبة من التطبيق")
                    .put("request_key", keyFor);
            Intrinsics.checkNotNull(ack);
            DataApiClient.Outcome shiftAck =
                    new DataApiClient(jwt).shiftAck(ack, keyFor);
            String ackError = shiftAck.getError();
            Log.i(MainActivity.TAG, "shift-ack ok=" + shiftAck.getOk()
                    + " code=" + (ackError != null ? ackError : "-"));
            if (shiftAck.getOk()) {
                WriteKey.INSTANCE.clear(self, "shift_ack", planId);
            } else {
                String error = shiftAck.getError();
                Log.i(MainActivity.TAG, "shift-ack continue=true code="
                        + (error != null ? error : "-") + " replay="
                        + MainActivityHelpersSource.isReplayConflict(
                                self, shiftAck.getError()));
            }
        } else {
            Log.i(MainActivity.TAG,
                    "shift-ack skip reason=can-ack-false");
        }
        if (!workPermission.optBoolean("can_start", false)) {
            Log.w(MainActivity.TAG,
                    "shift-start refused reason=not-ready");
            return new MainActivity.ShiftStart(false, false,
                    "WS_NOT_READY", "بدء المناوبة غير متاح الآن.",
                    2, null);
        }
        JSONObject start = new JSONObject()
                .put("kind", "rider_shift_start")
                .put("plan_id", planId)
                .put("expected_starts_at", startsAt)
                .put("expected_ends_at", endsAt)
                .put("reason", "بدء المناوبة من التطبيق بعد التأكيد");
        Object routeLocked = (!stateOf.has("route_locked")
                || stateOf.isNull("route_locked")) ? null
                : stateOf.opt("route_locked");
        Object routeLockedWp = (!workPermission.has("route_locked")
                || workPermission.isNull("route_locked")) ? null
                : workPermission.opt("route_locked");
        if (routeLocked == null) {
            routeLocked = routeLockedWp;
        }
        boolean locked = routeLocked instanceof Boolean
                && Intrinsics.areEqual(routeLocked, true);
        JSONArray plannedRoot = stateOf.optJSONArray("planned_orders");
        JSONArray plannedWp =
                workPermission.optJSONArray("planned_orders");
        JSONArray planned = plannedRoot == null ? plannedWp
                : plannedRoot;
        Iterator keys = stateOf.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        List rootKeys = SequencesKt.toList(SequencesKt.asSequence(keys));
        Iterator wpKeys = workPermission.keys();
        Intrinsics.checkNotNullExpressionValue(wpKeys, "keys(...)");
        Log.i(MainActivity.TAG, "shift-wp keys=" + rootKeys
                + " wp_keys="
                + SequencesKt.toList(SequencesKt.asSequence(wpKeys))
                + " route_locked="
                + (routeLocked == null ? "absent"
                        : routeLocked.toString())
                + " planned_orders_root="
                + (plannedRoot != null ? plannedRoot.length() : -1)
                + " planned_orders_wp="
                + (plannedWp != null ? plannedWp.length() : -1));
        if (!locked) {
            ArrayList orderIds = new ArrayList();
            JSONArray orderVersions = new JSONArray();
            if (planned != null) {
                int length = planned.length();
                for (int i = 0; i < length; i++) {
                    JSONObject item = planned.optJSONObject(i);
                    if (item != null) {
                        String id = item.optString("id");
                        Intrinsics.checkNotNull(id);
                        if (!StringsKt.isBlank(id)) {
                            orderIds.add(id);
                            orderVersions.put(new JSONObject()
                                    .put("id", id)
                                    .put("version",
                                            item.optLong("version", 0L))
                                    .put("window_revision",
                                            item.optInt(
                                                    "window_revision",
                                                    0)));
                        }
                    }
                }
            }
            LocationSource location = self.location;
            LocationSource.Fix lastKnown = location != null
                    ? location.getLastFix() : null;
            if (lastKnown == null) {
                LocationSource location2 = self.location;
                lastKnown = location2 != null
                        ? location2.lastKnown() : null;
            }
            boolean freshFix = lastKnown != null
                    && (Float.isNaN(lastKnown.getAccuracyMeters())
                        || lastKnown.getAccuracyMeters() <= 100.0f)
                    && System.currentTimeMillis()
                            - lastKnown.getTimeMillis() <= 120000;
            if (orderIds.isEmpty() || !freshFix) {
                Log.w(MainActivity.TAG, "shift-start route-skip reason="
                        + (orderIds.isEmpty() ? "no-plan-orders"
                                : "no-fix")
                        + " plan_orders=" + orderIds.size()
                        + " route_locked=true");
            } else {
                if (First102.applyFirst(orderIds) != 0) {
                    return new MainActivity.ShiftStart(false, false,
                            "طلب البداية المختار موقعه غير مؤكد. اختر طلبًا مؤكدًا أو تواصل مع الدعم.",
                            null, 2, null);
                }
                start.put("ordered_order_ids",
                        new JSONArray((Collection) orderIds));
                start.put("first_order_id", orderIds.get(0));
                start.put("order_versions", orderVersions);
                Intrinsics.checkNotNull(lastKnown);
                start.put("origin", new JSONObject()
                        .put("latitude", lastKnown.getLat())
                        .put("longitude", lastKnown.getLng())
                        .put("accuracy_m",
                                Float.isNaN(
                                        lastKnown.getAccuracyMeters())
                                        ? 0.0d
                                        : lastKnown
                                                .getAccuracyMeters())
                        .put("fix_at", ArrivalStamp.INSTANCE
                                .isoFromMillis(
                                        lastKnown.getTimeMillis())));
                PlaceStore.Place home =
                        PlaceStore.INSTANCE.load(self, "home");
                if (home != null) {
                    start.put("expected_home", new JSONObject()
                            .put("latitude", home.getLat())
                            .put("longitude", home.getLng())
                            .put("updated_at", JSONObject.NULL));
                    Log.i(MainActivity.TAG, "shift-start home=present");
                } else {
                    Log.i(MainActivity.TAG, "shift-start home=absent");
                }
            }
        } else {
            Log.i(MainActivity.TAG,
                    "shift-start route-skip reason=no-route-field");
        }
        String keyFor = WriteKey.INSTANCE.keyFor(self, "shift_start",
                planId, "plan=" + planId + ";" + startsAt);
        start.put("request_key", keyFor);
        Intrinsics.checkNotNull(start);
        DataApiClient.Outcome shiftStart =
                new DataApiClient(jwt).shiftStart(start, keyFor);
        if (shiftStart.getOk()) {
            WriteKey.INSTANCE.clear(self, "shift_start", planId);
        }
        return new MainActivity.ShiftStart(shiftStart.getOk(), false,
                shiftStart.getError(),
                shiftStart.getOk() ? null : "لم يبدأ العمل. جرّب تاني.",
                2, null);
    }
}
