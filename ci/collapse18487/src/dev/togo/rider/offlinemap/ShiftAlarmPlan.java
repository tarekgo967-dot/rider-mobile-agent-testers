package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ShiftAlarmPlan {

    public static final String BODY =
        "افتح التطبيق وراجع موعد المناوبة. إيقاف الصوت لا يسجّل بدء المناوبة.";
    public static final String TITLE_NOW = "حان موعد بدء الشفت";
    public static final String TITLE_SOON = "بداية الشفت بعد ٣٠ دقيقة";
    private static final long FIVE_MIN = 300000L;
    private static final long HALF_HOUR = 1800000L;
    private static final long HOUR = 3600000L;
    private static final long WINDOW_LIMIT = 176400000L;

    public ShiftAlarmPlan() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.ShiftAlarmPlan INSTANCE = new dev.togo.rider.offlinemap.ShiftAlarmPlan();
    public static final class Plan {

        protected final boolean cancel;
        protected final boolean invalid;
        protected final String binding;
        protected final List jobs;

        public Plan(boolean cancel, boolean invalid, String binding, List jobs) {
            Intrinsics.checkNotNullParameter(jobs, "jobs");
            this.cancel = cancel;
            this.invalid = invalid;
            this.binding = binding;
            this.jobs = jobs;
        }

        public final boolean getCancel() { return cancel; }
        public final boolean component1() { return cancel; }
        public final boolean getInvalid() { return invalid; }
        public final boolean component2() { return invalid; }
        public final String getBinding() { return binding; }
        public final String component3() { return binding; }
        public final List getJobs() { return jobs; }
        public final List component4() { return jobs; }
        public final ShiftAlarmPlan.Plan copy(boolean cancel, boolean invalid, String binding, List jobs) {
            Intrinsics.checkNotNullParameter(jobs, "jobs");
            return new ShiftAlarmPlan.Plan(cancel, invalid, binding, jobs);
        }

        public static ShiftAlarmPlan.Plan copy$default(ShiftAlarmPlan.Plan self, boolean cancel, boolean invalid, String binding, List jobs,
                int mask, Object marker) {
            if ((mask & 1) != 0) cancel = self.cancel;
            if ((mask & 2) != 0) invalid = self.invalid;
            if ((mask & 4) != 0) binding = self.binding;
            if ((mask & 8) != 0) jobs = self.jobs;
            return self.copy(cancel, invalid, binding, jobs);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof ShiftAlarmPlan.Plan)) return false;
            ShiftAlarmPlan.Plan o = (ShiftAlarmPlan.Plan) other;
            if (cancel != o.cancel) return false;
            if (invalid != o.invalid) return false;
            if (!Intrinsics.areEqual(binding, o.binding)) return false;
            if (!Intrinsics.areEqual(jobs, o.jobs)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(cancel);
            result = result * 31 + Boolean.hashCode(invalid);
            result = result * 31 + (binding != null ? binding.hashCode() : 0);
            result = result * 31 + jobs.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Plan(cancel=" + cancel
                + ", invalid=" + invalid
                + ", binding=" + binding
                + ", jobs=" + jobs
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Plan(boolean a0, boolean a1, java.lang.String a2, java.util.List a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this((mask & 1) != 0 ? false : a0, (mask & 2) != 0 ? false : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a3);
        }
        public Plan() {
            this(false, false, null, null, 0xf, null);
        }
    }
    public static final class Job {

        protected final int id;
        protected final long atMillis;
        protected final long expiresMillis;
        protected final String title;

        public Job(int id, long atMillis, long expiresMillis, String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.atMillis = atMillis;
            this.expiresMillis = expiresMillis;
            this.title = title;
        }

        public final int getId() { return id; }
        public final int component1() { return id; }
        public final long getAtMillis() { return atMillis; }
        public final long component2() { return atMillis; }
        public final long getExpiresMillis() { return expiresMillis; }
        public final long component3() { return expiresMillis; }
        public final String getTitle() { return title; }
        public final String component4() { return title; }
        public final ShiftAlarmPlan.Job copy(int id, long atMillis, long expiresMillis, String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new ShiftAlarmPlan.Job(id, atMillis, expiresMillis, title);
        }

        public static ShiftAlarmPlan.Job copy$default(ShiftAlarmPlan.Job self, int id, long atMillis, long expiresMillis, String title,
                int mask, Object marker) {
            if ((mask & 1) != 0) id = self.id;
            if ((mask & 2) != 0) atMillis = self.atMillis;
            if ((mask & 4) != 0) expiresMillis = self.expiresMillis;
            if ((mask & 8) != 0) title = self.title;
            return self.copy(id, atMillis, expiresMillis, title);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof ShiftAlarmPlan.Job)) return false;
            ShiftAlarmPlan.Job o = (ShiftAlarmPlan.Job) other;
            if (id != o.id) return false;
            if (atMillis != o.atMillis) return false;
            if (expiresMillis != o.expiresMillis) return false;
            if (!Intrinsics.areEqual(title, o.title)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = id;
            result = result * 31 + Long.hashCode(atMillis);
            result = result * 31 + Long.hashCode(expiresMillis);
            result = result * 31 + title.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Job(id=" + id
                + ", atMillis=" + atMillis
                + ", expiresMillis=" + expiresMillis
                + ", title=" + title
                + ")";
        }
    }
}
