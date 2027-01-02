package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.voice.VoiceRules;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;

/**
 * 18446: نقل وحدة VoiceRules كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس CLIP_SECONDS=2.5 وعتبات leadMeters/level/earlyBandAllowed/speakable وعبارات spokenDistance/text/startAnnouncement/lastKilometreAnnouncement، و$default الثلاثة بماسكاتها (leadMeters mask2، level mask4، earlyBandAllowed mask4 ← 2.5).
 * VoiceRules في smali غلاف يرث VoiceRulesSource وبيحتفظ بـINSTANCE وclinit
 * والكونستركتور الخاص بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class VoiceRulesSource {
    public static final double CLIP_SECONDS = 2.5d;

    protected VoiceRulesSource() {
    }

    public static /* synthetic */ double leadMeters$default(VoiceRules voiceRules, double d, double d2, int i, Object obj) {
        if ((i & 2) != 0) {
            d2 = 2.5d;
        }
        return voiceRules.leadMeters(d, d2);
    }

    public final double leadMeters(double speedMetersPerSecond, double clipSeconds) {
        return Math.max(60.0d, Math.min(500.0d, ((Double.isInfinite(speedMetersPerSecond) || Double.isNaN(speedMetersPerSecond)) ? 0.0d : Math.max(0.0d, speedMetersPerSecond)) * (((Double.isInfinite(clipSeconds) || Double.isNaN(clipSeconds)) ? 2.5d : Math.max(0.0d, clipSeconds)) + 2.5d)));
    }

    public static /* synthetic */ int level$default(VoiceRules voiceRules, double d, double d2, double d3, int i, Object obj) {
        if ((i & 4) != 0) {
            d3 = 2.5d;
        }
        return voiceRules.level(d, d2, d3);
    }

    public final int level(double distance, double speedMetersPerSecond, double clipSeconds) {
        if (Double.isInfinite(distance) || Double.isNaN(distance)) {
            return 0;
        }
        double d = 0.0d;
        if (distance < 0.0d) {
            return 0;
        }
        if (!Double.isInfinite(speedMetersPerSecond) && !Double.isNaN(speedMetersPerSecond)) {
            d = Math.max(0.0d, speedMetersPerSecond);
        }
        double leadMeters = leadMeters(d, clipSeconds);
        if (distance <= Math.min(leadMeters, (d * 3.0d) + 150.0d)) {
            return 3;
        }
        if (distance <= Math.max(220.0d, leadMeters)) {
            return 2;
        }
        return distance <= Math.max(520.0d, leadMeters * 1.8d) ? 1 : 0;
    }

    public static /* synthetic */ boolean earlyBandAllowed$default(VoiceRules voiceRules, double d, double d2, double d3, int i, Object obj) {
        if ((i & 4) != 0) {
            d3 = 2.5d;
        }
        return voiceRules.earlyBandAllowed(d, d2, d3);
    }

    public final boolean earlyBandAllowed(double distance, double speedMetersPerSecond, double clipSeconds) {
        double max = (Double.isInfinite(speedMetersPerSecond) || Double.isNaN(speedMetersPerSecond)) ? 0.0d : Math.max(0.0d, speedMetersPerSecond);
        double max2 = (Double.isInfinite(clipSeconds) || Double.isNaN(clipSeconds)) ? 2.5d : Math.max(0.0d, clipSeconds);
        return distance - (max * max2) < leadMeters(max, max2);
    }

    public final boolean speakable(int level, int lastSpokenLevel, boolean arrived, boolean offRoute, long fixAgeMs, double speedMetersPerSecond) {
        if (level <= 0 || level <= lastSpokenLevel || arrived || offRoute) {
            return false;
        }
        double d = 0.0d;
        if (!Double.isInfinite(speedMetersPerSecond) && !Double.isNaN(speedMetersPerSecond)) {
            d = Math.max(0.0d, speedMetersPerSecond);
        }
        return 0 <= fixAgeMs && fixAgeMs <= ((long) Math.min(4000.0d, Math.max(1500.0d, (d > 0.5d ? 1 : (d == 0.5d ? 0 : -1)) > 0 ? 30000.0d / d : 4000.0d)));
    }

    public final String spokenDistance(double meters) {
        if (Double.isInfinite(meters) || Double.isNaN(meters) || meters < 0.0d) {
            return "—";
        }
        if (meters < 1000.0d) {
            return Math.max(10, meters < 100.0d ? MathKt.roundToInt(meters / 10.0d) * 10 : MathKt.roundToInt(meters / 50.0d) * 50) + " متر";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(meters / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format + " كيلومتر";
    }

    public final String text(int level, String instruction, double distanceMeters, boolean lastStep) {
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        if (lastStep) {
            instruction = "ستصل إلى وجهتك";
        }
        if (level == 1 || level == 2) {
            return "بعد " + spokenDistance(distanceMeters) + "، " + instruction;
        }
        return level != 3 ? "" : instruction;
    }

    public final String startAnnouncement(String customer) {
        Intrinsics.checkNotNullParameter(customer, "customer");
        return "بدأ التوجيه إلى " + customer;
    }

    public final String lastKilometreAnnouncement() {
        return "باقي كيلومتر واحد على العميل";
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.VoiceRules بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.voice.VoiceRules clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.voice.VoiceRules();
    }
}
