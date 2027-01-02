package dev.togo.rider.offlinemap;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.source18419.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ReturnPoint {

    public static final String CONTINUE = "متابعة الطلبات";
    public static final String GO_NOW = "الذهاب الآن";
    public static final String QUESTION =
        "هل تتجه إلى نقطة الرجوع الآن أم تتابع إلى الطلب التالي؟";
    public static final String TITLE = "مكان الرجوع";
    private static final String KEY = "togo_ret";
    private static final String PREFS = "rider-return";
    private static final String TAG = "RiderReturn";

    public ReturnPoint() {
    }

    public static ReturnPoint.Point save$default(ReturnPoint self,
            Context context, double lat, double lng, String source,
            String after, String queued, long nowMillis, int mask,
            Object marker) {
        if ((mask & 32) != 0) queued = "deferred";
        if ((mask & 64) != 0) nowMillis = System.currentTimeMillis();
        return self.save(context, lat, lng, source, after, queued, nowMillis);
    }

    public final ReturnPoint.Point save(Context context, double lat, double lng,
            String source, String after, String queued, long nowMillis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(queued, "queued");
        ReturnPoint.Point point = new ReturnPoint.Point("ret-" + nowMillis,
            lat, lng, source, "armed", queued, after, isoUtc(nowMillis));
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                .putString(KEY, point.toJson().toString()).apply();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Log.i(TAG, "ret-saved id=" + point.getId() + " source=" + source
            + " queued=" + queued + " after=" + (after == null ? "-" : after));
        return point;
    }

    public final ReturnPoint.Point load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String text = context.getSharedPreferences(PREFS, 0)
            .getString(KEY, null);
        if (text == null) return null;
        JSONObject json;
        try {
            json = new JSONObject(text);
        } catch (Throwable e) {
            json = null;
        }
        if (json == null) {
            Log.w(TAG, "ret-read failed reason=unreadable");
            return null;
        }
        double lat = json.optDouble("lat", Double.NaN);
        double lng = json.optDouble("lng", Double.NaN);
        if (Double.isNaN(lat) || Double.isNaN(lng)) {
            Log.w(TAG, "ret-read failed reason=no-coordinates");
            return null;
        }
        String id = json.optString("id", "");
        Intrinsics.checkNotNullExpressionValue(id, "optString(...)");
        String source = json.optString("source", "manual");
        Intrinsics.checkNotNullExpressionValue(source, "optString(...)");
        String status = json.optString("status", "armed");
        Intrinsics.checkNotNullExpressionValue(status, "optString(...)");
        String queued = json.optString("queued", "deferred");
        Intrinsics.checkNotNullExpressionValue(queued, "optString(...)");
        String after = json.optString("after", "");
        if (after.trim().isEmpty()) after = null;
        String at = json.optString("at", "");
        Intrinsics.checkNotNullExpressionValue(at, "optString(...)");
        return new ReturnPoint.Point(id, lat, lng, source, status, queued,
            after, at);
    }

    public final ReturnPoint.Point queue(Context context, boolean go) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReturnPoint.Point point = load(context);
        if (point == null) return null;
        String queued = go ? "next" : "deferred";
        ReturnPoint.Point updated = ReturnPoint.Point.copy$default(point,
            null, 0.0d, 0.0d, null, null, queued, null, null, 223, null);
        try {
            context.getSharedPreferences(PREFS, 0).edit()
                .putString(KEY, updated.toJson().toString()).apply();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Log.i(TAG, "ret-answer go=" + go + " queued=" + queued
            + " id=" + point.getId());
        return updated;
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().remove(KEY).apply();
        Log.i(TAG, "ret-cleared");
    }

    private final String isoUtc(long millis) {
        SimpleDateFormat format = new SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        String text = format.format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        return text;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.ReturnPoint بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.ReturnPoint INSTANCE = new dev.togo.rider.offlinemap.ReturnPoint();
    public static final class Point {

        protected final String id;
        protected final double lat;
        protected final double lng;
        protected final String source;
        protected final String status;
        protected final String queued;
        protected final String after;
        protected final String at;

        public Point(String id, double lat, double lng, String source, String status, String queued, String after, String at) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(queued, "queued");
            Intrinsics.checkNotNullParameter(at, "at");
            this.id = id;
            this.lat = lat;
            this.lng = lng;
            this.source = source;
            this.status = status;
            this.queued = queued;
            this.after = after;
            this.at = at;
        }

        public final String getId() { return id; }
        public final String component1() { return id; }
        public final double getLat() { return lat; }
        public final double component2() { return lat; }
        public final double getLng() { return lng; }
        public final double component3() { return lng; }
        public final String getSource() { return source; }
        public final String component4() { return source; }
        public final String getStatus() { return status; }
        public final String component5() { return status; }
        public final String getQueued() { return queued; }
        public final String component6() { return queued; }
        public final String getAfter() { return after; }
        public final String component7() { return after; }
        public final String getAt() { return at; }
        public final String component8() { return at; }

        public final org.json.JSONObject toJson() throws org.json.JSONException {
            org.json.JSONObject out = new org.json.JSONObject()
                .put("v", 2)
                .put("id", (Object) id)
                .put("lat", lat)
                .put("lng", lng)
                .put("source", (Object) source)
                .put("status", (Object) status)
                .put("queued", (Object) queued)
                .put("after", after != null ? (Object) after
                    : org.json.JSONObject.NULL)
                .put("at", (Object) at);
            Intrinsics.checkNotNullExpressionValue(out, "put(...)");
            return out;
        }

        public final ReturnPoint.Point copy(String id, double lat, double lng, String source, String status, String queued, String after, String at) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(queued, "queued");
            Intrinsics.checkNotNullParameter(at, "at");
            return new ReturnPoint.Point(id, lat, lng, source, status, queued, after, at);
        }

        public static ReturnPoint.Point copy$default(ReturnPoint.Point self, String id, double lat, double lng, String source, String status, String queued, String after, String at,
                int mask, Object marker) {
            if ((mask & 1) != 0) id = self.id;
            if ((mask & 2) != 0) lat = self.lat;
            if ((mask & 4) != 0) lng = self.lng;
            if ((mask & 8) != 0) source = self.source;
            if ((mask & 16) != 0) status = self.status;
            if ((mask & 32) != 0) queued = self.queued;
            if ((mask & 64) != 0) after = self.after;
            if ((mask & 128) != 0) at = self.at;
            return self.copy(id, lat, lng, source, status, queued, after, at);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof ReturnPoint.Point)) return false;
            ReturnPoint.Point o = (ReturnPoint.Point) other;
            if (!Intrinsics.areEqual(id, o.id)) return false;
            if (Double.compare(lat, o.lat) != 0) return false;
            if (Double.compare(lng, o.lng) != 0) return false;
            if (!Intrinsics.areEqual(source, o.source)) return false;
            if (!Intrinsics.areEqual(status, o.status)) return false;
            if (!Intrinsics.areEqual(queued, o.queued)) return false;
            if (!Intrinsics.areEqual(after, o.after)) return false;
            if (!Intrinsics.areEqual(at, o.at)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = id.hashCode();
            result = result * 31 + Double.hashCode(lat);
            result = result * 31 + Double.hashCode(lng);
            result = result * 31 + source.hashCode();
            result = result * 31 + status.hashCode();
            result = result * 31 + queued.hashCode();
            result = result * 31 + (after != null ? after.hashCode() : 0);
            result = result * 31 + at.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Point(id=" + id
                + ", lat=" + lat
                + ", lng=" + lng
                + ", source=" + source
                + ", status=" + status
                + ", queued=" + queued
                + ", after=" + after
                + ", at=" + at
                + ")";
        }
    }
}
