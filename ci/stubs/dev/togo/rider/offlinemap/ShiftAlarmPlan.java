package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: ShiftAlarmPlan الحقيقية غلاف smali يرث ShiftAlarmPlanSource. */
public class ShiftAlarmPlan extends dev.togo.rider.source18419.ShiftAlarmPlanSource {
    public static final ShiftAlarmPlan INSTANCE = new ShiftAlarmPlan();
    private ShiftAlarmPlan() { super(); }
    public static class Plan extends dev.togo.rider.source18419.AlarmPlanSource {
        public Plan(boolean cancel, boolean invalid, String binding, java.util.List jobs) { super(cancel, invalid, binding, jobs); }
        public Plan(boolean cancel, boolean invalid, String binding, java.util.List jobs, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super((mask & 1) != 0 ? false : cancel, (mask & 2) != 0 ? false : invalid,
                  (mask & 4) != 0 ? null : binding,
                  (mask & 8) != 0 ? java.util.Collections.emptyList() : jobs);
        }
        public Plan() { super(false, false, null, java.util.Collections.emptyList()); }
    }
    public static class Job extends dev.togo.rider.source18419.AlarmJobSource {
        public Job(int id, long atMillis, long expiresMillis, String title) { super(id, atMillis, expiresMillis, title); }
    }
}
