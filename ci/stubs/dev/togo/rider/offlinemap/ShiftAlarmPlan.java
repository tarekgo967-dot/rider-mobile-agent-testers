package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: ShiftAlarmPlan الحقيقية غلاف smali يرث ShiftAlarmPlanSource. */
public class ShiftAlarmPlan extends dev.togo.rider.source18419.ShiftAlarmPlanSource {
    public static final ShiftAlarmPlan INSTANCE = new ShiftAlarmPlan();
    public ShiftAlarmPlan() { super(); }
    public static class Plan extends dev.togo.rider.source18419.AlarmPlanSource {
        public Plan(boolean cancel, boolean invalid, String binding, java.util.List jobs) { super(cancel, invalid, binding, jobs); }
        public Plan(boolean cancel, boolean invalid, String binding, java.util.List jobs, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(cancel, invalid, binding, jobs, mask, marker);
        }
        public Plan() { super(false, false, null, java.util.Collections.emptyList()); }
    }
}
