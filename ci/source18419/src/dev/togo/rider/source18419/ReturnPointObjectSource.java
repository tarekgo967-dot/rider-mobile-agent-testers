package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.ReturnPoint;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/**
 * 18442: نقل وحدة ReturnPoint (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس النصوص العربية ومفاتيح rider-return/
 * togo_ret ونفس save/load/queue/clear ولوجات ret-* ونفس قيم
 * armed/deferred/next/manual الافتراضية. ReturnPoint$Point نفسها
 * منقولة قبل كده في ReturnPoint$Point.
 * ReturnPoint في smali غلاف يرث ReturnPointObjectSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class ReturnPointObjectSource {
    public static final String CONTINUE = "متابعة الطلبات";
    public static final String GO_NOW = "الذهاب الآن";
    public static final String QUESTION =
        "هل تتجه إلى نقطة الرجوع الآن أم تتابع إلى الطلب التالي؟";
    public static final String TITLE = "مكان الرجوع";
    private static final String KEY = "togo_ret";
    private static final String PREFS = "rider-return";
    private static final String TAG = "RiderReturn";

    protected ReturnPointObjectSource() {
    }

    public static ReturnPoint$Point save$default(ReturnPoint self,
            Context context, double lat, double lng, String source,
            String after, String queued, long nowMillis, int mask,
            Object marker) {
        if ((mask & 32) != 0) queued = "deferred";
        if ((mask & 64) != 0) nowMillis = System.currentTimeMillis();
        return self.save(context, lat, lng, source, after, queued, nowMillis);
    }

    public final ReturnPoint$Point save(Context context, double lat, double lng,
            String source, String after, String queued, long nowMillis) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(queued, "queued");
        ReturnPoint$Point point = new ReturnPoint$Point("ret-" + nowMillis,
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

    public final ReturnPoint$Point load(Context context) {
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
        return new ReturnPoint$Point(id, lat, lng, source, status, queued,
            after, at);
    }

    public final ReturnPoint$Point queue(Context context, boolean go) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReturnPoint$Point point = load(context);
        if (point == null) return null;
        String queued = go ? "next" : "deferred";
        ReturnPoint$Point updated = ReturnPoint$Point.copy$default(point,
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
    public static dev.togo.rider.offlinemap.ReturnPoint clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.ReturnPoint();
    }
}
