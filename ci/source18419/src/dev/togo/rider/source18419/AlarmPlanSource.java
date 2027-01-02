package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftAlarmPlan;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة ShiftAlarmPlan$Plan (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 4 حقلًا بترتيبها، فحوص
 * Intrinsics على ['jobs']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftAlarmPlan$Plan في smali غلاف يرث AlarmPlanSource.
 */
public class AlarmPlanSource {
    protected final boolean cancel;
    protected final boolean invalid;
    protected final String binding;
    protected final List jobs;

    protected AlarmPlanSource(boolean cancel, boolean invalid, String binding, List jobs) {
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
    public /* synthetic */ AlarmPlanSource(boolean a0, boolean a1, java.lang.String a2, java.util.List a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this((mask & 1) != 0 ? false : a0, (mask & 2) != 0 ? false : a1, (mask & 4) != 0 ? null : a2, (mask & 8) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a3);
    }
}
