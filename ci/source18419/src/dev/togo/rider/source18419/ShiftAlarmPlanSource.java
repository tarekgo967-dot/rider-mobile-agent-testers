package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftAlarmPlan;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/**
 * 18442: نقل وحدة ShiftAlarmPlan (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس BODY/TITLE_NOW/TITLE_SOON ونفس parse
 * بأنماطه الأربعة ونفس plan بمفاتيح البطاقة وحدود النافذة ومهام
 * 9001/9002 و9101..9112 بنفس الأزمنة والعناوين.
 * ShiftAlarmPlan في smali غلاف يرث ShiftAlarmPlanSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
public class ShiftAlarmPlanSource {
    public static final String BODY =
        "افتح التطبيق وراجع موعد المناوبة. إيقاف الصوت لا يسجّل بدء المناوبة.";
    public static final String TITLE_NOW = "حان موعد بدء الشفت";
    public static final String TITLE_SOON = "بداية الشفت بعد ٣٠ دقيقة";
    private static final long FIVE_MIN = 300000L;
    private static final long HALF_HOUR = 1800000L;
    private static final long HOUR = 3600000L;
    private static final long WINDOW_LIMIT = 176400000L;

    protected ShiftAlarmPlanSource() {
    }

    private final Long parse(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        String[] patterns = new String[] {
            "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
            "yyyy-MM-dd'T'HH:mm:ssXXX",
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ss'Z'"
        };
        for (int i = 0; i < patterns.length; i++) {
            try {
                SimpleDateFormat format = new SimpleDateFormat(patterns[i],
                    Locale.US);
                format.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date parsed = format.parse(value);
                if (parsed != null) return Long.valueOf(parsed.getTime());
            } catch (Exception e) {
                // نفس الأصل: تجربة النمط التالي
            }
        }
        return null;
    }

    public final ShiftAlarmPlan.Plan plan(JSONObject card, String uid,
            long wallNow) {
        if (uid == null || uid.trim().isEmpty() || card == null) return null;
        if (card.optBoolean("admin_work_enabled", false)) {
            return new ShiftAlarmPlan.Plan(true, false, null, null, 14, null);
        }
        if (!card.has("card_state")) return null;
        String planId = card.optString("card_plan_id", "");
        Long startsAt = parse(card.optString("card_starts_at", ""));
        Long endsAt = parse(card.optString("card_ends_at", ""));
        Long serverNow = parse(card.optString("server_now", ""));
        String state = card.optString("card_state", "");
        String actualStart = card.optString("shift_actual_start", "");
        Intrinsics.checkNotNullExpressionValue(actualStart, "optString(...)");
        if (!actualStart.trim().isEmpty()) {
            return new ShiftAlarmPlan.Plan(true, false, null, null, 14, null);
        }
        if (!Intrinsics.areEqual(state, "upcoming")
                && !Intrinsics.areEqual(state, "awaiting_start")) {
            return new ShiftAlarmPlan.Plan(true, false, null, null, 14, null);
        }
        Intrinsics.checkNotNull(planId);
        if (planId.trim().isEmpty()
                || !Intrinsics.areEqual(planId, card.optString("plan_id", ""))
                || startsAt == null || endsAt == null || serverNow == null
                || endsAt.longValue() <= startsAt.longValue()
                || serverNow.longValue() >= endsAt.longValue()) {
            return new ShiftAlarmPlan.Plan(false, true, null, null, 13, null);
        }
        long offset = wallNow - serverNow.longValue();
        ArrayList jobs = new ArrayList(14);
        int[] firstIds = new int[] {9001, 9002};
        long[] firstTimes = new long[] {
            startsAt.longValue() - HALF_HOUR, startsAt.longValue()};
        String[] firstTitles = new String[] {TITLE_SOON, TITLE_NOW};
        for (int i = 0; i < firstIds.length; i++) {
            long at = firstTimes[i];
            if (at <= serverNow.longValue()
                    || at - serverNow.longValue() > WINDOW_LIMIT) {
                continue;
            }
            jobs.add(new ShiftAlarmPlan.Job(firstIds[i], at + offset,
                Math.min(endsAt.longValue(), at + HOUR) + offset,
                firstTitles[i]));
        }
        for (int i = 1; i < 13; i++) {
            long at = startsAt.longValue() + i * FIVE_MIN;
            if (at <= serverNow.longValue()) continue;
            if (at > Math.min(endsAt.longValue(),
                    startsAt.longValue() + HOUR)
                    || at - serverNow.longValue() > WINDOW_LIMIT) {
                continue;
            }
            jobs.add(new ShiftAlarmPlan.Job(i + 9100, at + offset,
                Math.min(endsAt.longValue(), at + HOUR) + offset, TITLE_NOW));
        }
        return new ShiftAlarmPlan.Plan(false, false,
            uid + "/plan/" + planId + "/" + startsAt + "/" + endsAt,
            jobs, 2, null);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.ShiftAlarmPlan بنفس الترتيب
    public static dev.togo.rider.offlinemap.ShiftAlarmPlan clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.ShiftAlarmPlan();
    }
}
