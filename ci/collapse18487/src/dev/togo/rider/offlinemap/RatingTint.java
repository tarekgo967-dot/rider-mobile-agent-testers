package dev.togo.rider.offlinemap;

import android.graphics.Color;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RatingTint {

    private static final int GREEN = Color.rgb(22, 163, 74);
    private static final int AMBER = Color.rgb(245, 158, 11);
    private static final int RED = Color.rgb(220, 38, 38);
    private static final int UNKNOWN = Color.rgb(100, 116, 139);

    public RatingTint() {
    }

    public final int getGREEN() {
        return GREEN;
    }

    public final int getAMBER() {
        return AMBER;
    }

    public final int getRED() {
        return RED;
    }

    public final int getUNKNOWN() {
        return UNKNOWN;
    }

    public final int of(Integer score) {
        if (score == null) {
            return UNKNOWN;
        }
        return score.intValue() >= 90 ? GREEN
                : score.intValue() >= 70 ? AMBER : RED;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RatingTint بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RatingTint INSTANCE = new dev.togo.rider.offlinemap.RatingTint();
}
