package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.BreakFlag;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة BreakFlag$ManualEnd (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * BreakFlag$ManualEnd في smali غلاف يرث BreakManualEndSource.
 */
public class BreakManualEndSource {
    protected final boolean paused;
    protected final boolean workPermission;
    protected final String error;

    protected BreakManualEndSource(boolean paused, boolean workPermission, String error) {
        this.paused = paused;
        this.workPermission = workPermission;
        this.error = error;
    }

    public final boolean getPaused() { return paused; }
    public final boolean component1() { return paused; }
    public final boolean getWorkPermission() { return workPermission; }
    public final boolean component2() { return workPermission; }
    public final String getError() { return error; }
    public final String component3() { return error; }
    public final BreakFlag.ManualEnd copy(boolean paused, boolean workPermission, String error) {
        return new BreakFlag.ManualEnd(paused, workPermission, error);
    }

    public static BreakFlag.ManualEnd copy$default(BreakFlag.ManualEnd self, boolean paused, boolean workPermission, String error,
            int mask, Object marker) {
        if ((mask & 1) != 0) paused = self.paused;
        if ((mask & 2) != 0) workPermission = self.workPermission;
        if ((mask & 4) != 0) error = self.error;
        return self.copy(paused, workPermission, error);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof BreakFlag.ManualEnd)) return false;
        BreakFlag.ManualEnd o = (BreakFlag.ManualEnd) other;
        if (paused != o.paused) return false;
        if (workPermission != o.workPermission) return false;
        if (!Intrinsics.areEqual(error, o.error)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(paused);
        result = result * 31 + Boolean.hashCode(workPermission);
        result = result * 31 + (error != null ? error.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "ManualEnd(paused=" + paused
            + ", workPermission=" + workPermission
            + ", error=" + error
            + ")";
    }
}
