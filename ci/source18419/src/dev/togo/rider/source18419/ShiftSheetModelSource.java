package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.ShiftSheetView;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة ShiftSheetView$Model (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 3 حقلًا بترتيبها، فحوص
 * Intrinsics على ['phase', 'status', 'appointment']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ShiftSheetView$Model في smali غلاف يرث ShiftSheetModelSource.
 */
public class ShiftSheetModelSource {
    protected final ShiftSheetView.Phase phase;
    protected final String status;
    protected final String appointment;

    protected ShiftSheetModelSource(ShiftSheetView.Phase phase, String status, String appointment) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(appointment, "appointment");
        this.phase = phase;
        this.status = status;
        this.appointment = appointment;
    }

    public final ShiftSheetView.Phase getPhase() { return phase; }
    public final ShiftSheetView.Phase component1() { return phase; }
    public final String getStatus() { return status; }
    public final String component2() { return status; }
    public final String getAppointment() { return appointment; }
    public final String component3() { return appointment; }
    public final ShiftSheetView.Model copy(ShiftSheetView.Phase phase, String status, String appointment) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(appointment, "appointment");
        return new ShiftSheetView.Model(phase, status, appointment);
    }

    public static ShiftSheetView.Model copy$default(ShiftSheetView.Model self, ShiftSheetView.Phase phase, String status, String appointment,
            int mask, Object marker) {
        if ((mask & 1) != 0) phase = self.phase;
        if ((mask & 2) != 0) status = self.status;
        if ((mask & 4) != 0) appointment = self.appointment;
        return self.copy(phase, status, appointment);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ShiftSheetView.Model)) return false;
        ShiftSheetView.Model o = (ShiftSheetView.Model) other;
        if (!Intrinsics.areEqual(phase, o.phase)) return false;
        if (!Intrinsics.areEqual(status, o.status)) return false;
        if (!Intrinsics.areEqual(appointment, o.appointment)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = phase.hashCode();
        result = result * 31 + status.hashCode();
        result = result * 31 + appointment.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Model(phase=" + phase
            + ", status=" + status
            + ", appointment=" + appointment
            + ")";
    }
}
