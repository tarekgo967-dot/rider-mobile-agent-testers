package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.Home104;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.source18419.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class DataApiClient {

    public static final String DATA_URL =
        "https://ep-noisy-feather-b72o2ma5.apirest.c-13.us-east-1.aws.neon.tech/neondb/rest/v1";
    public static final String ORIGIN = "https://localhost";
    public static final String PROFILE = "2024-01-01";
    private static final String TAG = "rider-data";

    private final OkHttpClient http;
    private final String jwt;

    public DataApiClient(String jwt) {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        this.jwt = jwt;
        this.http = new OkHttpClient.Builder()
            .connectTimeout(15L, TimeUnit.SECONDS)
            .readTimeout(20L, TimeUnit.SECONDS)
            .build();
    }

    private String isoFromMillis(long millis) {
        SimpleDateFormat format = new SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String text = format.format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        return text;
    }

    private String isoNow() {
        SimpleDateFormat format = new SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String text = format.format(new Date());
        Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        return text;
    }

    private String numText(double value) {
        BigDecimal decimal = BigDecimal.valueOf(value);
        decimal = decimal.signum() == 0
            ? new BigDecimal(BigInteger.ZERO, 0)
            : decimal.stripTrailingZeros();
        String text = decimal.toPlainString();
        Intrinsics.checkNotNullExpressionValue(text, "toPlainString(...)");
        return text;
    }

    private static DataApiClient.Outcome outcome(
            GatewayClient.Answer answer) {
        return new DataApiClient.Outcome(answer.getOk(), answer.getCode(),
            answer.getData());
    }

    private static String statusText(GatewayClient.Answer answer) {
        if (answer.getOk()) return "ok";
        String code = answer.getCode();
        return code == null ? "-" : code;
    }

    private static void logAnswer(String name, GatewayClient.Answer answer,
            boolean withBody) {
        String line = "write-call name=" + name
            + " status=" + statusText(answer)
            + " bytes=" + answer.getBytes();
        if (withBody) {
            String body = "-";
            JSONObject data = answer.getData();
            if (data != null) {
                String text = data.toString();
                if (text != null) body = StringsKt.take(text, 200);
            }
            line += " body=" + body;
        }
        Log.i(TAG, line);
    }

    public final DataApiClient.Outcome claimSupport(String orderId,
            String kind, String note, double[] gps) throws JSONException {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(note, "note");
        JSONObject body = new JSONObject();
        body.put("order_id", orderId);
        body.put("kind", kind);
        body.put("note", note);
        body.put("source_event_id", UUID.randomUUID().toString());
        body.put("device_at", isoNow());
        if (gps != null && gps.length >= 3) {
            JSONObject gpsJson = new JSONObject();
            gpsJson.put("lat", gps[0]);
            gpsJson.put("lng", gps[1]);
            gpsJson.put("acc", gps[2]);
            body.put("gps", gpsJson);
        } else {
            body.put("gps", JSONObject.NULL);
        }
        Log.i(TAG, "write-call name=/rider/instapay-claim order=" + orderId
            + " kind=" + kind
            + " note_len=" + note.length());
        GatewayClient.Answer answer = new PostgrestClient(jwt).riderPost(
            "/rider/rider_instapay_claim", Home104.wrap(body));
        logAnswer("/rider/instapay-claim", answer, false);
        return outcome(answer);
    }

    public final DataApiClient.Outcome courierState(String subject,
            String columns) throws JSONException {
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(columns, "columns");
        JSONObject filter = new JSONObject();
        filter.put("operator", "eq");
        filter.put("column", "courier_id");
        filter.put("value", subject);
        JSONArray filters = new JSONArray();
        filters.put(filter);
        GatewayClient.Answer answer = new PostgrestClient(jwt).table(
            "courier_state", columns, filters, 1, null);
        if (!answer.getOk()) {
            String code = answer.getCode();
            Log.w(TAG, "data-refused route=table:courier_state code="
                + (code == null ? "-" : code));
            return new DataApiClient.Outcome(false,
                code == null ? "GATEWAY_REJECTED" : code, null);
        }
        JSONObject data = answer.getData();
        JSONArray rows = data == null ? null : data.optJSONArray("rows");
        if (rows != null && rows.length() != 0) {
            return new DataApiClient.Outcome(true, null,
                rows.optJSONObject(0));
        }
        Log.i(TAG, "data-no-row");
        return new DataApiClient.Outcome(false, "NO_ROW", null);
    }

    public final DataApiClient.Outcome dayOpenIfNeeded(Context context)
            throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDateFormat dayFormat = new SimpleDateFormat("yyyy-MM-dd",
            Locale.US);
        dayFormat.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
        String day = dayFormat.format(new Date());
        SharedPreferences prefs =
            context.getSharedPreferences("rider-diag", 0);
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss",
            Locale.US);
        timeFormat.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
        String at = timeFormat.format(new Date());
        if (Intrinsics.areEqual(prefs.getString("day-open", null), day)) {
            Log.i(TAG, "day-open skipped reason=already-open day=" + day
                + " at=" + at);
            return new DataApiClient.Outcome(true, null, null);
        }
        GatewayClient.Answer answer = new PostgrestClient(jwt).mutateRpc(
            "rider_day_open", new JSONObject(),
            UUID.randomUUID().toString());
        String body = "-";
        JSONObject data = answer.getData();
        if (data != null) {
            String text = data.toString();
            if (text != null) body = StringsKt.take(text, 200);
        }
        Log.i(TAG, "write-call name=rider_day_open at=" + at
            + " day=" + day
            + " status=" + statusText(answer)
            + " bytes=" + answer.getBytes()
            + " body=" + body);
        if (answer.getOk()) {
            prefs.edit().putString("day-open", day).apply();
        }
        return outcome(answer);
    }

    public final DataApiClient.Outcome deliver(String orderId,
            long expectedVersion, long collectionMinor, String evidence,
            double[] gps, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject body = new JSONObject();
        body.put("kind", "rider_report");
        body.put("request_key", key);
        body.put("order_id", orderId);
        body.put("expected_version", expectedVersion);
        body.put("status", "delivered");
        body.put("collection_minor", String.valueOf(collectionMinor));
        body.put("reason", evidence);
        if (gps != null && gps.length >= 4) {
            body.put("gps_latitude", numText(gps[0]));
            body.put("gps_longitude", numText(gps[1]));
            body.put("gps_accuracy_m", numText(gps[2]));
            body.put("gps_fix_at", isoFromMillis((long) gps[3]));
        }
        Log.i(TAG,
            "write-call name=leader_v2_action.rider_report order=" + orderId
                + " version=" + expectedVersion
                + " collected_minor=" + collectionMinor
                + " gps=" + (gps == null ? "absent" : "present")
                + " key=" + key);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .leaderActionWrite(body, key);
        logAnswer("leader_v2_action.rider_report", answer, true);
        return outcome(answer);
    }

    public final DataApiClient.Outcome rpc(String function,
            JSONObject body) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(body, "body");
        return outcome(new PostgrestClient(jwt).rpc(function, body));
    }

    public final DataApiClient.Outcome setWorking(String courierId,
            boolean working, String phone) throws JSONException {
        Intrinsics.checkNotNullParameter(courierId, "courierId");
        String phoneText = phone == null || StringsKt.isBlank(phone)
            ? "-" : "present";
        Log.i(TAG, "write-call name=courier_state.upsert args=courier_id="
            + courierId
            + " working=" + working
            + " phone=" + phoneText);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .setWorking(courierId, working, phone);
        logAnswer("courier_state.upsert", answer, true);
        return outcome(answer);
    }

    public final DataApiClient.Outcome shiftAck(JSONObject p, String key)
            throws JSONException {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(key, "key");
        Log.i(TAG, "write-call name=leader_v2_action.rider_shift_ack plan="
            + p.optString("plan_id")
            + " starts_at=" + p.optString("expected_starts_at")
            + " key=" + key);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .leaderActionWrite(p, key);
        logAnswer("leader_v2_action.rider_shift_ack", answer, false);
        return outcome(answer);
    }

    public final DataApiClient.Outcome shiftEnd(String expectedShiftId,
            String key) throws JSONException {
        Intrinsics.checkNotNullParameter(expectedShiftId,
            "expectedShiftId");
        Intrinsics.checkNotNullParameter(key, "key");
        String at = isoFromMillis(System.currentTimeMillis());
        Log.i(TAG, "write-call name=rider_v2_shift_end shift="
            + expectedShiftId
            + " at=" + at
            + " key=" + key);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .shiftEnd(key, expectedShiftId, at);
        logAnswer("rider_v2_shift_end", answer, true);
        return outcome(answer);
    }

    public final DataApiClient.Outcome shiftStart(JSONObject p, String key)
            throws JSONException {
        Log.i("RiderOverlay", p.toString());
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(key, "key");
        Log.i(TAG,
            "write-call name=leader_v2_action.rider_shift_start plan="
                + p.optString("plan_id")
                + " starts_at=" + p.optString("expected_starts_at")
                + " route_locked=" + p.has("ordered_order_ids")
                + " key=" + key);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .leaderActionWrite(p, key);
        logAnswer("leader_v2_action.rider_shift_start", answer, true);
        return outcome(answer);
    }

    public final DataApiClient.Outcome state() throws JSONException {
        GatewayClient.Answer answer = new PostgrestClient(jwt).state();
        String code = answer.getCode();
        Long version = answer.getVersion();
        Log.i(TAG, "orders-fetch state ok=" + answer.getOk()
            + " code=" + (code == null ? "-" : code)
            + " bytes=" + answer.getBytes()
            + " version=" + (version == null ? -1L : version.longValue()));
        return outcome(answer);
    }

    public final DataApiClient.Outcome stopArrive(String orderId,
            String arrivedAtIso, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(arrivedAtIso, "arrivedAtIso");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject body = new JSONObject();
        body.put("kind", "stop_arrive");
        body.put("request_key", key);
        body.put("order_id", orderId);
        body.put("arrived_at", arrivedAtIso);
        body.put("reason",
            "رصد وصول تلقائي لوقفة العميل");
        Log.i(TAG, "write-call name=leader_v2_action.stop_arrive order="
            + orderId
            + " at=" + arrivedAtIso
            + " key=" + key);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .leaderActionWrite(body, key);
        logAnswer("leader_v2_action.stop_arrive", answer, true);
        return outcome(answer);
    }

    public final DataApiClient.Outcome warehouseReceive(String orderId,
            long expectedVersion, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject body = new JSONObject();
        body.put("kind", "assignment_warehouse_receive");
        body.put("order_id", orderId);
        body.put("expected_version", expectedVersion);
        body.put("physical_receipt_confirmed", true);
        body.put("reason",
            "المندوب أكد استلام الطرود فعليًا من المخزن");
        body.put("request_key", key);
        Log.i(TAG,
            "write-call name=leader_v2_action.assignment_warehouse_receive order="
                + orderId
                + " version=" + expectedVersion
                + " key=" + key);
        GatewayClient.Answer answer = new PostgrestClient(jwt)
            .leaderActionWrite(body, key);
        logAnswer("leader_v2_action.assignment_warehouse_receive", answer,
            true);
        return outcome(answer);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.DataApiClient بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.DataApiClient.Companion Companion = new dev.togo.rider.offlinemap.DataApiClient.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static dev.togo.rider.offlinemap.DataApiClient.Outcome courierState$default(dev.togo.rider.offlinemap.DataApiClient a0, java.lang.String a1, java.lang.String a2, int a3, java.lang.Object a4) {
        dev.togo.rider.offlinemap.DataApiClient.Outcome v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.DataApiClientDefault.courierState$default(a0, a1, a2, a3, a4);
        return v0;
    }
    public static dev.togo.rider.offlinemap.DataApiClient.Outcome rpc$default(dev.togo.rider.offlinemap.DataApiClient a0, java.lang.String a1, org.json.JSONObject a2, int a3, java.lang.Object a4) {
        dev.togo.rider.offlinemap.DataApiClient.Outcome v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.DataApiClientDefault.rpc$default(a0, a1, a2, a3, a4);
        return v0;
    }
    public static final class Outcome {

        protected final boolean ok;
        protected final String error;
        protected final org.json.JSONObject row;

        public Outcome(boolean ok, String error, org.json.JSONObject row) {
            this.ok = ok;
            this.error = error;
            this.row = row;
        }

        public final boolean getOk() { return ok; }
        public final boolean component1() { return ok; }
        public final String getError() { return error; }
        public final String component2() { return error; }
        public final org.json.JSONObject getRow() { return row; }
        public final org.json.JSONObject component3() { return row; }
        public final DataApiClient.Outcome copy(boolean ok, String error, org.json.JSONObject row) {
            return new DataApiClient.Outcome(ok, error, row);
        }

        public static DataApiClient.Outcome copy$default(DataApiClient.Outcome self, boolean ok, String error, org.json.JSONObject row,
                int mask, Object marker) {
            if ((mask & 1) != 0) ok = self.ok;
            if ((mask & 2) != 0) error = self.error;
            if ((mask & 4) != 0) row = self.row;
            return self.copy(ok, error, row);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof DataApiClient.Outcome)) return false;
            DataApiClient.Outcome o = (DataApiClient.Outcome) other;
            if (ok != o.ok) return false;
            if (!Intrinsics.areEqual(error, o.error)) return false;
            if (!Intrinsics.areEqual(row, o.row)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(ok);
            result = result * 31 + (error != null ? error.hashCode() : 0);
            result = result * 31 + (row != null ? row.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "Outcome(ok=" + ok
                + ", error=" + error
                + ", row=" + row
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.DataApiClient.Outcome
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Outcome(boolean a0, java.lang.String a1, org.json.JSONObject a2, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, (mask & 2) != 0 ? null : a1, (mask & 4) != 0 ? null : a2);
        }
    }
    public static final class Companion {

        private Companion() {
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
