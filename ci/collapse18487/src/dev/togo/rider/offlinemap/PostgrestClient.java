package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.offlinemap.ZoneColor;
import dev.togo.rider.source18419.*;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class PostgrestClient {

    public static final String DATA_URL =
        "https://ep-noisy-feather-b72o2ma5.apirest.c-13.us-east-1.aws.neon.tech/neondb/rest/v1";

    private static long progressCacheAt;
    private static String progressCacheJwt;
    private static int progressDoneCache;
    private static JSONArray zonesCache;
    private static long zonesCacheAt;

    private final String jwt;

    public PostgrestClient(String jwt) {
        this.jwt = jwt;
    }

    private String call(String path, String body) throws Exception {
        URL url = new URL(DATA_URL + path);
        HttpURLConnection conn =
            (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(body == null ? "GET" : "POST");
        conn.setConnectTimeout(0x3a98);
        conn.setReadTimeout(0x4e20);
        conn.setRequestProperty("Authorization", "Bearer " + jwt);
        conn.setRequestProperty("Accept", "application/json");
        if (body != null) {
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            OutputStream out = conn.getOutputStream();
            out.write(body.getBytes("UTF-8"));
            out.flush();
            out.close();
        }
        int code = conn.getResponseCode();
        InputStream stream = code >= 0xc8 && code < 0x12c
            ? conn.getInputStream() : conn.getErrorStream();
        String text = readAll(stream);
        if (code >= 0xc8 && code < 0x12c) {
            return text == null ? "" : text.trim();
        }
        throw new IllegalStateException(code + " " + text);
    }

    private GatewayClient.Answer fail(Exception e) {
        String message = e.getMessage();
        String code;
        if (message != null && message.length() > 3) {
            code = message.substring(0, Math.min(3, message.length()));
        } else {
            code = "POSTGREST_ERROR";
        }
        return new GatewayClient.Answer(false, code, null, null, 0);
    }

    private int fetchProgressDone() {
        long now = System.currentTimeMillis();
        if (Intrinsics.areEqual(progressCacheJwt, jwt)
                && progressCacheAt > 0L
                && now - progressCacheAt < 0x2710L) {
            return progressDoneCache;
        }
        try {
            String text = call("/rpc/leader_v2_state", "{}");
            if (text != null) {
                JSONObject root = new JSONObject(text);
                JSONArray orders = root.optJSONArray("orders");
                if (orders == null) {
                    JSONObject result = root.optJSONObject("result");
                    if (result != null) {
                        orders = result.optJSONArray("orders");
                    }
                }
                if (orders != null) {
                    ZoneId cairo = ZoneId.of("Africa/Cairo");
                    LocalDate today = LocalDate.now(cairo);
                    String todayText = today.toString();
                    int done = 0;
                    for (int i = 0; i < orders.length(); i++) {
                        JSONObject order = orders.optJSONObject(i);
                        if (order == null) continue;
                        JSONObject report =
                            order.optJSONObject("pending_report");
                        if (report != null) {
                            if ("delivered".equals(
                                    report.optString("status"))
                                    && isTodayCairo(
                                        report.optString("at"),
                                        today, cairo)) {
                                done++;
                            }
                        } else {
                            if ("delivered".equals(
                                    order.optString("status"))
                                    && order.optString("work_on")
                                        .startsWith(todayText)) {
                                done++;
                            }
                        }
                    }
                    progressDoneCache = done;
                    progressCacheAt = now;
                    progressCacheJwt = jwt;
                    Log.i("RiderOfflineMap", "progress done=" + done
                        + " source=leader_v2_state");
                    return done;
                }
            }
        } catch (Exception e) {
            // يكمل للاحتياطي تحت زي الأصل
        }
        if (Intrinsics.areEqual(progressCacheJwt, jwt)
                && progressCacheAt > 0L) {
            return progressDoneCache;
        }
        return -1;
    }

    private JSONArray fetchZones() {
        long now = System.currentTimeMillis();
        JSONArray cached = zonesCache;
        if (cached != null) {
            long age = now - zonesCacheAt;
            long ttl = cached.length() > 0 ? 0x493e0L : 0xea60L;
            if (age >= 0L && age < ttl) return cached;
        }
        try {
            String text = call("/rpc/leader_v2_state", "{}");
            JSONObject root = new JSONObject(text);
            SpeedModel.applyState(root);
            JSONArray zones = root.optJSONArray("zones");
            if (zones == null) {
                JSONObject result = root.optJSONObject("result");
                if (result != null) zones = result.optJSONArray("zones");
            }
            if (zones == null) zones = new JSONArray();
            zonesCache = zones;
            zonesCacheAt = now;
            return zones;
        } catch (Exception e) {
            JSONArray fallback = zonesCache;
            if (fallback == null) {
                fallback = new JSONArray();
                zonesCache = fallback;
                zonesCacheAt = now;
            }
            return fallback;
        }
    }

    private static boolean isTodayCairo(String at, LocalDate today,
            ZoneId zone) {
        if (at == null) return false;
        try {
            return OffsetDateTime.parse(at).atZoneSameInstant(zone)
                .toLocalDate().equals(today);
        } catch (Exception e) {
            return at.startsWith(today.toString());
        }
    }

    private GatewayClient.Answer ok(String text) {
        try {
            String trimmed = text == null ? "" : text.trim();
            JSONObject data;
            if (trimmed.length() == 0) {
                data = new JSONObject();
            } else if (trimmed.charAt(0) == '[') {
                data = new JSONObject("{\"rows\":" + trimmed + "}");
            } else {
                data = new JSONObject(trimmed);
            }
            return new GatewayClient.Answer(true, "OK", data, null,
                trimmed.length());
        } catch (Exception e) {
            return new GatewayClient.Answer(false, "PARSE", null, null, 0);
        }
    }

    private static String readAll(InputStream in) throws Exception {
        if (in == null) return "";
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[0x2000];
        int read;
        while ((read = in.read(buffer)) > 0) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), "UTF-8");
    }

    public GatewayClient.Answer leaderActionWrite(JSONObject action,
            String ignored) throws JSONException {
        try {
            JSONObject body = new JSONObject();
            body.put("p", action == null ? new JSONObject() : action);
            return ok(call("/rpc/leader_v2_action", body.toString()));
        } catch (Exception e) {
            return fail(e);
        }
    }

    public GatewayClient.Answer mutateRpc(String name, JSONObject body,
            String ignored) {
        return rpc(name, body);
    }

    public GatewayClient.Answer riderPost(String path, JSONObject body) {
        String name = path == null ? "" : path;
        int slash = name.lastIndexOf('/');
        if (slash >= 0) name = name.substring(slash + 1);
        return rpc(name, body);
    }

    public GatewayClient.Answer rpc(String name, JSONObject body) {
        try {
            String text = call("/rpc/" + name,
                (body == null ? new JSONObject() : body).toString());
            return ok(text);
        } catch (Exception e) {
            return fail(e);
        }
    }

    public GatewayClient.Answer setWorking(String courierId,
            boolean working, String ignored) throws JSONException {
        try {
            JSONObject body = new JSONObject();
            body.put("p", new JSONObject());
            return ok(call("/rpc/rider_presence_report",
                body.toString()));
        } catch (Exception e) {
            return fail(e);
        }
    }

    public GatewayClient.Answer shiftEnd(String requestKey,
            String expectedShiftId, String clientAt) throws JSONException {
        try {
            JSONObject inner = new JSONObject();
            inner.put("request_key", requestKey);
            inner.put("expected_shift_id", expectedShiftId);
            inner.put("client_at", clientAt);
            JSONObject body = new JSONObject();
            body.put("p", inner);
            return ok(call("/rpc/rider_v2_shift_end", body.toString()));
        } catch (Exception e) {
            return fail(e);
        }
    }

    public GatewayClient.Answer state() throws JSONException {
        try {
            String workState = call("/rpc/rider_v2_work_state", "{}");
            String liveOrders = call("/rpc/rider_live_orders", "{}");
            JSONObject data = new JSONObject();
            if (workState != null && workState.trim().length() > 0) {
                data.put("work_permission", new JSONObject(workState));
            }
            String ordersText = liveOrders == null
                    || liveOrders.trim().length() == 0
                ? "[]" : liveOrders;
            data.put("orders", new JSONArray(ordersText));
            data.put("admin_assignments", new JSONArray());
            data.put("zones", fetchZones());
            int progressDone = fetchProgressDone();
            if (progressDone >= 0) {
                data.put("progress_done", progressDone);
            }
            SpeedModel.applyState(data);
            ZoneColor.apply(data);
            String text = data.toString();
            return new GatewayClient.Answer(true, "OK", data, null,
                text == null ? 0 : text.length());
        } catch (Exception e) {
            return fail(e);
        }
    }

    public GatewayClient.Answer table(String name, String select,
            JSONArray ignoredRows, int ignoredLimit, String ignoredOrder) {
        try {
            StringBuilder path = new StringBuilder("/");
            path.append(name);
            if (select != null && select.length() > 0) {
                path.append("?select=");
                path.append(select);
            }
            return ok(call(path.toString(), null));
        } catch (Exception e) {
            return fail(e);
        }
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static dev.togo.rider.offlinemap.GatewayClient.Answer table$default(dev.togo.rider.offlinemap.PostgrestClient a0, java.lang.String a1, java.lang.String a2, org.json.JSONArray a3, int a4, java.lang.String a5, int a6, java.lang.Object a7) {
        dev.togo.rider.offlinemap.GatewayClient.Answer v0 = dev.togo.rider.source18419.RemainingDefaults18482Source.PostgrestClientDefault.table$default(a0, a1, a2, a3, a4, a5, a6, a7);
        return v0;
    }
}
