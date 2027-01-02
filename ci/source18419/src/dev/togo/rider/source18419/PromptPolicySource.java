package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.voice.PromptPolicy;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18446: نقل وحدة PromptPolicy كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس BAND_1/2/3/NONE وleadMeters الستاتيك (ابتدائي 45.0 في clinit السورس) وعتبات level (lead/220/520) وfixValid (age<5001، accuracy<=50) ونافذة canPlay 5000ms؛ Prompt فضلت غلاف سورس 18441.
 * PromptPolicy في smali غلاف يرث PromptPolicySource وبيحتفظ بـINSTANCE وclinit
 * والكونستركتور الخاص بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class PromptPolicySource {
    public static final int BAND_1 = 1;
    public static final int BAND_2 = 2;
    public static final int BAND_3 = 3;
    public static final int NONE = 0;
    private static double leadMeters = 45.0d;

        protected PromptPolicySource() {
    }

    public final double getLeadMeters() {
        return leadMeters;
    }

    public final void setLeadMeters(double d) {
        leadMeters = d;
    }

    public final int level(double remainingMeters) {
        if (Double.isInfinite(remainingMeters) || Double.isNaN(remainingMeters) || remainingMeters < 0.0d) {
            return 0;
        }
        if (remainingMeters <= leadMeters) {
            return 3;
        }
        if (remainingMeters <= 220.0d) {
            return 2;
        }
        return remainingMeters <= 520.0d ? 1 : 0;
    }

    public final boolean fixValid(long ageMs, double accuracyMeters, boolean hasFix) {
        return 0 <= ageMs && ageMs < 5001 && !Double.isInfinite(accuracyMeters) && !Double.isNaN(accuracyMeters) && accuracyMeters >= 0.0d && accuracyMeters <= 50.0d && hasFix;
    }

    public final PromptPolicy.Prompt offer(String route, String step, double stepStartMeters, double positionMeters, long nowMs, long fixAgeMs, double accuracyMeters, boolean hasFix) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(step, "step");
        int level = level(stepStartMeters - positionMeters);
        if (!fixValid(fixAgeMs, accuracyMeters, hasFix) || level == 0) {
            return null;
        }
        return new PromptPolicy.Prompt(route, step, level, stepStartMeters, nowMs);
    }

    public final boolean canPlay(PromptPolicy.Prompt prompt, String route, String step, double positionMeters, long nowMs, long fixAgeMs, double accuracyMeters, boolean hasFix) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(step, "step");
        if (prompt == null) {
            return false;
        }
        if (!Intrinsics.areEqual(prompt.getRoute(), route) || !Intrinsics.areEqual(prompt.getStep(), step)) {
            return false;
        }
        if (nowMs < prompt.getOfferedAt() || nowMs - prompt.getOfferedAt() > 5000) {
            return false;
        }
        if (!fixValid(fixAgeMs, accuracyMeters, hasFix)) {
            return false;
        }
        double atMeters = prompt.getAtMeters() - positionMeters;
        return atMeters >= 0.0d && level(atMeters) == prompt.getLevel();
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.PromptPolicy بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.voice.PromptPolicy clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.voice.PromptPolicy();
    }
}
