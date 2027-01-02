package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class PerformanceRating {

    public PerformanceRating() {
    }

    public final Integer read(JSONObject state) {
        JSONObject rating = state != null
                ? state.optJSONObject("performance_rating") : null;
        if (rating == null) {
            return null;
        }
        double d = Double.NaN;
        if (rating.opt("score_pct") instanceof Number) {
            d = rating.optDouble("score_pct", Double.NaN);
        } else if (rating.opt("percent") instanceof Number) {
            d = rating.optDouble("percent", Double.NaN);
        } else if (Intrinsics.areEqual(
                rating.optString("state", ""), "fresh")) {
            d = 100.0d;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)
                || d < 0.0d || d > 100.0d) {
            return null;
        }
        return Integer.valueOf((int) Math.round(d));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.PerformanceRating بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.PerformanceRating INSTANCE = new dev.togo.rider.offlinemap.PerformanceRating();
}
