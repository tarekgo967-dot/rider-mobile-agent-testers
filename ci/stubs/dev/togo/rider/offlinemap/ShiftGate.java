package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.ShiftGateSource;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث ShiftGateSource (18448)
 * وبيحتفظ بـINSTANCE والكونستركتور الخاص وDEFAULT_START. */
public class ShiftGate extends ShiftGateSource {
    public static final String DEFAULT_START = "10:00";
    public static final ShiftGate INSTANCE = new ShiftGate();
    private ShiftGate() { super(); }
}
