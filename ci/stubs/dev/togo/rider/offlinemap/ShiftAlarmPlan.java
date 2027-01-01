package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاسات الحقيقية غلافات smali ترث سورس 18440. */
public class ShiftAlarmPlan {
    public static class Plan extends dev.togo.rider.source18419.AlarmPlanSource {
        public Plan(boolean cancel, boolean invalid, String binding, java.util.List jobs) { super(cancel, invalid, binding, jobs); }
        public Plan(boolean cancel, boolean invalid, String binding, java.util.List jobs, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(cancel, invalid, binding, jobs);
        }
        public Plan() { super(false, false, null, java.util.Collections.emptyList()); }
    }
    public static class Job extends dev.togo.rider.source18419.AlarmJobSource {
        public Job(int id, long atMillis, long expiresMillis, String title) { super(id, atMillis, expiresMillis, title); }
    }
}
