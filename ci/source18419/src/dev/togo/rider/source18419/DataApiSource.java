package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.Home104;
import dev.togo.rider.offlinemap.PostgrestClient;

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

/**
 * 18436: نقل وحدة DataApiClient كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر. DataApiClient في smali غلاف رفيع يرث
 * DataApiSource وبيحتفظ بـCompanion وclinit وcourierState$default
 * وrpc$default بنفس التوقيع؛ Companion وOutcome باقيتين smali.
 */
public class DataApiSource {
    public static final String DATA_URL =
        "https://ep-noisy-feather-b72o2ma5.apirest.c-13.us-east-1.aws.neon.tech/neondb/rest/v1";
    public static final String ORIGIN = "https://localhost";
    public static final String PROFILE = "2024-01-01";
    private static final String TAG = "rider-data";

    private final OkHttpClient http;
    private final String jwt;

    public DataApiSource(String jwt) {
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
    public static dev.togo.rider.offlinemap.DataApiClient.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.DataApiClient.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
