package dev.togo.rider.source18419;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/**
 * 18455: نقل PerformanceRating (object) من smali إلى
 * سورس Java مترجم؛ INSTANCE وclinit في الغلاف، وread
 * بنفس أولوية score_pct ثم percent ثم fresh=100 وحدود
 * 0..100 والتقريب.
 */
public class PerformanceRatingSource {
    protected PerformanceRatingSource() {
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
    public static dev.togo.rider.offlinemap.PerformanceRating clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.PerformanceRating();
    }
}
