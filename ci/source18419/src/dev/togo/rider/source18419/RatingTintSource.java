package dev.togo.rider.source18419;

import android.graphics.Color;

/**
 * 18461: نقل RatingTint (عنقود C7 قائمة التنقل) من smali إلى سورس
 * Java مترجم، نقل حرفي: نفس الألوان الأربعة (GREEN وAMBER وRED و
 * UNKNOWN) وحدود of (90 و70 وnull) بنفس القيم. غلاف RatingTint
 * في smali يرث هذا السورس ويحتفظ بـINSTANCE وclinit والكونستركتور
 * الخاص. jadx فكّ الكلاس (41 سطرًا) واتحقق ضد smali tree160.
 */
public class RatingTintSource {
    private static final int GREEN = Color.rgb(22, 163, 74);
    private static final int AMBER = Color.rgb(245, 158, 11);
    private static final int RED = Color.rgb(220, 38, 38);
    private static final int UNKNOWN = Color.rgb(100, 116, 139);

    protected RatingTintSource() {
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
    public static dev.togo.rider.offlinemap.RatingTint clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.RatingTint();
    }
}
