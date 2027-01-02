package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.source18419.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class GatewayClient {

    public static final String BASE =
        "https://togo-change-gateway.menus-going.workers.dev";
    public static final String ORIGIN = "https://localhost";
    private static final String[] INLINE_STATE_KEYS = new String[] {
        "performance_rating", "closed_day_summary"};
    private static final MediaType JSON = MediaType.Companion.get(
        "application/json");
    private static final int RESPONSE_LIMIT = 0x40000;
    private static final String TAG = "rider-gateway";

    private final Set LEADER_READ_KINDS;
    private final Set READS;
    private final Set WRITES;
    private final OkHttpClient http;
    private final String jwt;

    public GatewayClient(String jwt) {
        Intrinsics.checkNotNullParameter(jwt, "jwt");
        this.jwt = jwt;
        this.http = new OkHttpClient.Builder()
            .connectTimeout(10L, TimeUnit.SECONDS)
            .readTimeout(30L, TimeUnit.SECONDS)
            .callTimeout(45L, TimeUnit.SECONDS)
            .build();
        this.READS = SetsKt.setOf(new String[] {
            "rider_success_counter", "rider_v2_notifications",
            "rider_locate_pending", "rider_shift_card",
            "rider_weekly_rating_score",
            "rider_work_permission_extension", "leader_v2_state",
            "rider_accounting_periods", "rider_period_archive",
            "rider_period_movements", "rider_period_opening",
            "rider_wallet_history", "trip_support_state",
            "leader_order_history", "leader_trip_support",
            "leader_v2_document", "leader_v2_legacy",
            "leader_v2_metrics", "support_unread"});
        this.LEADER_READ_KINDS = SetsKt.setOf(new String[] {
            "reference_state", "reference_document",
            "rider_report_receipt", "wallet_summary", "wallet_ledger",
            "rating_week"});
        this.WRITES = SetsKt.setOf(new String[] {
            "rider_locate_respond", "rider_v2_notification_mark",
            "rider_request_shift_extension", "leader_v2_action",
            "trip_support_decide", "leader_order_note",
            "rider_presence_report", "rider_route_snapshot",
            "leader_trip_support_reply", "rider_day_open",
            "rider_v2_shift_end", "support_mark_read"});
    }

    private String isoUtc() {
        SimpleDateFormat f = new SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f.setTimeZone(TimeZone.getTimeZone("UTC"));
        String s = f.format(new Date());
        Intrinsics.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }

    private GatewayClient.Answer post(String route, JSONObject body,
            String label) throws JSONException {
        String url = BASE + route;
        Log.i(TAG, "gateway-fetch start route=" + route + " label="
            + label + " url=" + url);
        Request request = new Request.Builder()
            .url(url)
            .post(RequestBody.Companion.create(
                checked(body.toString()), JSON))
            .header("Authorization", "Bearer " + jwt)
            .header("Content-Type", "application/json")
            .header("Origin", ORIGIN)
            .build();
        try (Response response = http.newCall(request).execute()) {
            ResponseBody rb = response.body();
            String text = rb != null ? rb.string() : null;
            if (text == null) text = "";
            Log.i(TAG, "gateway-fetch route=" + route + " label=" + label
                + " status=" + response.code() + " bytes="
                + text.length());
            Log.i(TAG, "gateway-headers origin=https://localhost path="
                + route + " status=" + response.code());
            if (text.length() > RESPONSE_LIMIT) {
                Log.w(TAG, "gateway-refused route=" + route
                    + " reason=RESPONSE_LIMIT bytes=" + text.length());
                return new GatewayClient.Answer(false, "PT413", null,
                    null, text.length());
            }
            JSONObject parsed;
            try {
                parsed = new JSONObject(text);
            } catch (Exception e) {
                parsed = null;
            }
            if (!response.isSuccessful()) {
                String code = parsed != null
                    ? parsed.optString("error") : null;
                if (code == null) code = "";
                if (code.length() == 0) code = "HTTP_" + response.code();
                Log.w(TAG, "gateway-refused route=" + route + " label="
                    + label + " status=" + response.code() + " code="
                    + code + " body=" + StringsKt.take(text, 200));
                return new GatewayClient.Answer(false, code, null, null,
                    text.length());
            }
            if (parsed == null) {
                Log.w(TAG, "gateway-refused route=" + route
                    + " reason=INVALID_RESPONSE");
                return new GatewayClient.Answer(false,
                    "INVALID_RESPONSE", null, null, text.length());
            }
            Long version = parsed.has("version")
                ? Long.valueOf(parsed.optLong("version")) : null;
            return new GatewayClient.Answer(true, null, parsed, version,
                text.length());
        } catch (Exception e) {
            Log.w(TAG, "gateway-failed route=" + route + " label="
                + label + " reason=" + e.getMessage());
            return new GatewayClient.Answer(false, "OFFLINE", null, null,
                0);
        }
    }

    private static String checked(String s) {
        Intrinsics.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public GatewayClient.Answer leaderActionWrite(JSONObject p,
            String requestKey) throws JSONException {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        JSONObject args = new JSONObject().put("p", p);
        Intrinsics.checkNotNullExpressionValue(args, "put(...)");
        return mutateRpc("leader_v2_action", args, requestKey);
    }

    public GatewayClient.Answer mutate(String operation,
            JSONObject payload, String requestKey) throws JSONException {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        JSONObject body = new JSONObject()
            .put("operation", operation)
            .put("payload", payload)
            .put("requestKey", requestKey);
        Intrinsics.checkNotNull(body);
        GatewayClient.Answer answer = post("/action", body,
            "mutate:" + operation);
        if (!answer.getOk()) return answer;
        JSONObject data = answer.getData();
        if (data == null) {
            return new GatewayClient.Answer(false, "WRITE_INVALID",
                null, null, answer.getBytes());
        }
        JSONObject error = data.optJSONObject("error");
        if (error != null) {
            String code = error.optString("code");
            if (code.length() == 0) code = "GATEWAY_REJECTED";
            Log.w(TAG, "gateway-write-error op=" + operation + " code="
                + code);
            return new GatewayClient.Answer(false, code, null,
                answer.getVersion(), answer.getBytes());
        }
        return new GatewayClient.Answer(true, null, data,
            answer.getVersion(), answer.getBytes());
    }

    public GatewayClient.Answer mutateRpc(String name, JSONObject args,
            String requestKey) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        if (Intrinsics.areEqual(name, "leader_v2_action")) {
            JSONObject p = args.optJSONObject("p");
            String kind = p != null ? p.optString("kind") : null;
            if (kind == null) kind = "";
            if (LEADER_READ_KINDS.contains(kind)) {
                Log.w(TAG, "rpc-denied name=leader_v2_action"
                    + " reason=read-kind-on-write");
                return new GatewayClient.Answer(false, "RPC_DENIED",
                    null, null, 0);
            }
        }
        if (!WRITES.contains(name)) {
            Log.w(TAG, "rpc-denied name=" + name
                + " reason=not-a-write");
            return new GatewayClient.Answer(false, "RPC_DENIED", null,
                null, 0);
        }
        JSONObject payload = new JSONObject()
            .put("name", name)
            .put("args", args);
        Intrinsics.checkNotNull(payload);
        GatewayClient.Answer answer = mutate("rpc", payload, requestKey);
        String code = answer.getCode();
        if (code == null) code = "-";
        Log.i(TAG, "gateway-write name=" + name + " ok="
            + answer.getOk() + " code=" + code);
        return answer;
    }

    public GatewayClient.Answer riderPost(String route, JSONObject body) throws JSONException {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(body, "body");
        return post(route, body, "rider:" + route);
    }

    public GatewayClient.Answer rpc(String name, JSONObject args) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        if (Intrinsics.areEqual(name, "leader_v2_action")) {
            JSONObject p = args.optJSONObject("p");
            String kind = p != null ? p.optString("kind") : null;
            if (kind == null) kind = "";
            if (!LEADER_READ_KINDS.contains(kind)) {
                String shown = kind.length() == 0 ? "-" : kind;
                Log.w(TAG, "rpc-denied name=leader_v2_action"
                    + " reason=not-a-read kind=" + shown);
                return new GatewayClient.Answer(false, "RPC_DENIED",
                    null, null, 0);
            }
        } else if (!READS.contains(name)) {
            Log.w(TAG, "rpc-denied name=" + name
                + " reason=not-a-read");
            return new GatewayClient.Answer(false, "RPC_DENIED", null,
                null, 0);
        }
        JSONObject payload = new JSONObject()
            .put("name", name)
            .put("args", args);
        JSONObject body = new JSONObject()
            .put("operation", "rpc")
            .put("payload", payload);
        Intrinsics.checkNotNull(body);
        GatewayClient.Answer answer = post("/read", body, "rpc:" + name);
        if (!answer.getOk()) return answer;
        JSONObject data = answer.getData();
        if (data == null) {
            return new GatewayClient.Answer(false, "READ_INVALID",
                null, null, answer.getBytes());
        }
        JSONObject error = data.optJSONObject("error");
        if (error != null) {
            String code = error.optString("code");
            if (code.length() == 0) code = "GATEWAY_REJECTED";
            Log.w(TAG, "gateway-rpc-error fn=" + name + " code=" + code);
            return new GatewayClient.Answer(false, code, null,
                answer.getVersion(), answer.getBytes());
        }
        JSONObject object = data.optJSONObject("data");
        JSONArray array = data.optJSONArray("data");
        JSONObject wrapped;
        if (object != null) {
            wrapped = object;
        } else if (array != null) {
            wrapped = new JSONObject().put("rows", array);
        } else {
            wrapped = null;
        }
        long version = answer.getVersion() != null
            ? answer.getVersion().longValue() : -1L;
        String shape = object != null ? "object"
            : array != null ? "array" : "none";
        int rows = -1;
        if (wrapped != null) {
            JSONArray r = wrapped.optJSONArray("rows");
            if (r != null) rows = r.length();
        }
        String keys = "-";
        if (wrapped != null) {
            Iterator it = wrapped.keys();
            if (it != null) {
                StringBuilder sb = new StringBuilder();
                boolean first = true;
                while (it.hasNext()) {
                    if (!first) sb.append(",");
                    first = false;
                    sb.append(it.next());
                }
                keys = sb.toString();
            }
        }
        Log.i(TAG, "gateway-rpc-ok fn=" + name + " version=" + version
            + " data=" + shape + " rows=" + rows + " keys=" + keys);
        return new GatewayClient.Answer(true, null, wrapped,
            answer.getVersion(), answer.getBytes());
    }

    public GatewayClient.Answer setProfile(String courierId, String name,
            String phone, double rate, boolean working) throws JSONException {
        Intrinsics.checkNotNullParameter(courierId, "courierId");
        JSONObject row = new JSONObject()
            .put("courier_id", courierId)
            .put("full_name", name)
            .put("phone", phone)
            .put("rate", rate)
            .put("working", working)
            .put("updated_at", isoUtc());
        JSONObject payload = new JSONObject()
            .put("table", "courier_state")
            .put("operation", "upsert")
            .put("row", row)
            .put("filters", new JSONArray())
            .put("projection", "*")
            .put("selectOptions", new JSONObject());
        Intrinsics.checkNotNull(payload);
        String key = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(key, "toString(...)");
        return mutate("table", payload, key);
    }

    public GatewayClient.Answer setWorking(String courierId,
            boolean working, String phone) throws JSONException {
        Intrinsics.checkNotNullParameter(courierId, "courierId");
        JSONObject row = new JSONObject()
            .put("courier_id", courierId)
            .put("working", working)
            .put("updated_at", isoUtc());
        JSONObject payload = new JSONObject()
            .put("table", "courier_state")
            .put("operation", "upsert")
            .put("row", row)
            .put("filters", new JSONArray())
            .put("projection", "*")
            .put("selectOptions", new JSONObject());
        Intrinsics.checkNotNull(payload);
        String key = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(key, "toString(...)");
        return mutate("table", payload, key);
    }

    public GatewayClient.Answer shiftEnd(String requestKey,
            String expectedShiftId, String clientAt) throws JSONException {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(expectedShiftId,
            "expectedShiftId");
        Intrinsics.checkNotNullParameter(clientAt, "clientAt");
        JSONObject p = new JSONObject()
            .put("request_key", requestKey)
            .put("expected_shift_id", expectedShiftId)
            .put("client_at", clientAt);
        JSONObject args = new JSONObject().put("p", p);
        Intrinsics.checkNotNullExpressionValue(args, "put(...)");
        return mutateRpc("rider_v2_shift_end", args, requestKey);
    }

    public GatewayClient.Answer state() throws JSONException {
        GatewayClient.Answer manifest = post("/state/manifest",
            new JSONObject(), "state:manifest");
        if (!manifest.getOk()) return manifest;
        JSONObject data = manifest.getData();
        if (data == null) {
            return new GatewayClient.Answer(false, "STATE_INVALID",
                null, null, manifest.getBytes());
        }
        long version = data.optLong("version", -1L);
        if (version < 0L) {
            Log.w(TAG, "state-invalid reason=no-version bytes="
                + manifest.getBytes());
            return new GatewayClient.Answer(false, "STATE_INVALID",
                null, null, manifest.getBytes());
        }
        JSONObject inline = data.optJSONObject("snapshot");
        if (inline != null) {
            Log.i(TAG, "state-snapshot inline version=" + version
                + " sections=" + inline.length());
            return new GatewayClient.Answer(true, null, inline,
                Long.valueOf(version), manifest.getBytes());
        }
        JSONArray sections = data.optJSONArray("sections");
        if (sections == null) {
            Log.w(TAG, "state-invalid reason=no-sections version="
                + version + " keys=" + data.length() + " bytes="
                + manifest.getBytes());
            return new GatewayClient.Answer(false, "STATE_INVALID",
                null, null, manifest.getBytes());
        }
        JSONObject snapshot = new JSONObject();
        int pages = 0;
        for (int i = 0; i < sections.length(); i++) {
            JSONObject section = sections.optJSONObject(i);
            if (section == null) continue;
            String name = section.optString("name");
            String kind = section.optString("kind");
            Intrinsics.checkNotNull(name);
            if (StringsKt.isBlank(name)) {
                return new GatewayClient.Answer(false,
                    "STATE_MANIFEST_INVALID", null, null,
                    manifest.getBytes());
            }
            if (Intrinsics.areEqual(kind, "value")) {
                JSONObject body = new JSONObject()
                    .put("section", name)
                    .put("after", 0)
                    .put("limit", 100)
                    .put("version", version)
                    .put("digest", section.optBoolean("dynamic")
                        ? JSONObject.NULL
                        : section.optString("digest"));
                Intrinsics.checkNotNullExpressionValue(body, "put(...)");
                GatewayClient.Answer answer = post("/state/section",
                    body, "state:section:" + name);
                if (!answer.getOk()) return answer;
                JSONObject answerData = answer.getData();
                Object value = answerData != null
                    ? answerData.opt("value") : null;
                if (value == null) value = JSONObject.NULL;
                snapshot.put(name, value);
                pages++;
            } else {
                JSONArray rows = new JSONArray();
                int total = section.optInt("total", -1);
                int after = 0;
                while (true) {
                    JSONObject body = new JSONObject()
                        .put("section", name)
                        .put("after", after)
                        .put("limit", 100)
                        .put("version", version)
                        .put("digest", section.optBoolean("dynamic")
                            ? JSONObject.NULL
                            : section.optString("digest"));
                    Intrinsics.checkNotNullExpressionValue(body,
                        "put(...)");
                    GatewayClient.Answer answer = post("/state/section",
                        body, "state:section:" + name);
                    if (!answer.getOk()) return answer;
                    JSONObject answerData = answer.getData();
                    if (answerData == null) {
                        return new GatewayClient.Answer(false,
                            "STATE_SECTION_INVALID", null, null,
                            answer.getBytes());
                    }
                    JSONArray pageRows = answerData.optJSONArray("rows");
                    if (pageRows == null) {
                        return new GatewayClient.Answer(false,
                            "STATE_SECTION_INVALID", null, null,
                            answer.getBytes());
                    }
                    for (int j = 0; j < pageRows.length(); j++) {
                        rows.put(pageRows.opt(j));
                    }
                    pages++;
                    if (answerData.isNull("next_after")) break;
                    int next = answerData.optInt("next_after", -1);
                    if (next <= after) {
                        return new GatewayClient.Answer(false,
                            "STATE_CURSOR_INVALID", null, null,
                            answer.getBytes());
                    }
                    if (pages > 10000) {
                        return new GatewayClient.Answer(false,
                            "STATE_PAGE_LIMIT", null, null,
                            answer.getBytes());
                    }
                    after = next;
                }
                if (total >= 0 && rows.length() != total) {
                    Log.w(TAG, "state-section count-mismatch name="
                        + name + " rows=" + rows.length() + " total="
                        + total);
                }
                snapshot.put(name, rows);
            }
        }
        Iterator keys = data.keys();
        while (keys.hasNext()) {
            String key = (String) keys.next();
            if (key != null && (key.equals("snapshot")
                    || key.equals("version")
                    || key.equals("sections"))) {
                continue;
            }
            if (!snapshot.has(key) && !data.isNull(key)) {
                snapshot.put(key, data.opt(key));
                Log.i(TAG, "state-inline name=" + key + " copied=true");
            } else if (!snapshot.has(key)) {
                Log.i(TAG, "state-inline name=" + key + " copied=false");
            }
        }
        JSONObject context = snapshot.optJSONObject("context");
        String role = context != null ? context.optString("role") : null;
        if (role == null) role = "";
        if (context != null && Intrinsics.areEqual(role, "rider")) {
            JSONArray orders = snapshot.optJSONArray("orders");
            Log.i(TAG, "state-ok version=" + version + " sections="
                + snapshot.length() + " pages=" + pages + " orders="
                + (orders != null ? orders.length() : 0));
            return new GatewayClient.Answer(true, null, snapshot,
                Long.valueOf(version), manifest.getBytes());
        }
        String shown = role.length() == 0 ? "-" : role;
        Log.w(TAG, "state-context-mismatch role=" + shown);
        return new GatewayClient.Answer(false,
            "STATE_CONTEXT_MISMATCH", null, Long.valueOf(version),
            manifest.getBytes());
    }

    public GatewayClient.Answer table(String table, String projection,
            JSONArray filters, int limit, String single) throws JSONException {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(filters, "filters");
        JSONObject payload = new JSONObject()
            .put("table", table)
            .put("projection", projection)
            .put("selectOptions", new JSONObject())
            .put("filters", filters)
            .put("orders", new JSONArray())
            .put("limit", limit)
            .put("limitExplicit", true)
            .put("single", single != null ? single : JSONObject.NULL);
        JSONObject body = new JSONObject()
            .put("operation", "table")
            .put("payload", payload);
        Intrinsics.checkNotNull(body);
        GatewayClient.Answer answer = post("/read", body,
            "table:" + table);
        if (!answer.getOk()) return answer;
        JSONObject data = answer.getData();
        if (data == null) {
            return new GatewayClient.Answer(false, "READ_INVALID",
                null, null, answer.getBytes());
        }
        JSONObject error = data.optJSONObject("error");
        if (error != null) {
            String code = error.optString("code");
            if (code.length() == 0) code = "GATEWAY_REJECTED";
            return new GatewayClient.Answer(false, code, null,
                answer.getVersion(), answer.getBytes());
        }
        return new GatewayClient.Answer(true, null, data,
            answer.getVersion(), answer.getBytes());
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.GatewayClient بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.GatewayClient.Companion Companion = new dev.togo.rider.offlinemap.GatewayClient.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static dev.togo.rider.offlinemap.GatewayClient.Answer rpc$default(dev.togo.rider.offlinemap.GatewayClient a0, java.lang.String a1, org.json.JSONObject a2, int a3, java.lang.Object a4) {
        dev.togo.rider.offlinemap.GatewayClient.Answer v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.GatewayClientDefault.rpc$default(a0, a1, a2, a3, a4);
        return v0;
    }
    public static dev.togo.rider.offlinemap.GatewayClient.Answer table$default(dev.togo.rider.offlinemap.GatewayClient a0, java.lang.String a1, java.lang.String a2, org.json.JSONArray a3, int a4, java.lang.String a5, int a6, java.lang.Object a7) {
        dev.togo.rider.offlinemap.GatewayClient.Answer v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.GatewayClientDefault.table$default(a0, a1, a2, a3, a4, a5, a6, a7);
        return v0;
    }
    public static final class Answer {

        protected final boolean ok;
        protected final String code;
        protected final org.json.JSONObject data;
        protected final Long version;
        protected final int bytes;

        public Answer(boolean ok, String code, org.json.JSONObject data, Long version, int bytes) {
            this.ok = ok;
            this.code = code;
            this.data = data;
            this.version = version;
            this.bytes = bytes;
        }

        public final boolean getOk() { return ok; }
        public final boolean component1() { return ok; }
        public final String getCode() { return code; }
        public final String component2() { return code; }
        public final org.json.JSONObject getData() { return data; }
        public final org.json.JSONObject component3() { return data; }
        public final Long getVersion() { return version; }
        public final Long component4() { return version; }
        public final int getBytes() { return bytes; }
        public final int component5() { return bytes; }
        public final GatewayClient.Answer copy(boolean ok, String code, org.json.JSONObject data, Long version, int bytes) {
            return new GatewayClient.Answer(ok, code, data, version, bytes);
        }

        public static GatewayClient.Answer copy$default(GatewayClient.Answer self, boolean ok, String code, org.json.JSONObject data, Long version, int bytes,
                int mask, Object marker) {
            if ((mask & 1) != 0) ok = self.ok;
            if ((mask & 2) != 0) code = self.code;
            if ((mask & 4) != 0) data = self.data;
            if ((mask & 8) != 0) version = self.version;
            if ((mask & 16) != 0) bytes = self.bytes;
            return self.copy(ok, code, data, version, bytes);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof GatewayClient.Answer)) return false;
            GatewayClient.Answer o = (GatewayClient.Answer) other;
            if (ok != o.ok) return false;
            if (!Intrinsics.areEqual(code, o.code)) return false;
            if (!Intrinsics.areEqual(data, o.data)) return false;
            if (!Intrinsics.areEqual(version, o.version)) return false;
            if (bytes != o.bytes) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(ok);
            result = result * 31 + (code != null ? code.hashCode() : 0);
            result = result * 31 + (data != null ? data.hashCode() : 0);
            result = result * 31 + (version != null ? version.hashCode() : 0);
            result = result * 31 + bytes;
            return result;
        }

        @Override public String toString() {
            return "Answer(ok=" + ok
                + ", code=" + code
                + ", data=" + data
                + ", version=" + version
                + ", bytes=" + bytes
                + ")";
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
