package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.ShiftAlarmSource;
/** Stub تجميع فقط: الغلاف الحقيقي smali يرث ShiftAlarmSource (18448)
 * وبيحتفظ بـINSTANCE والكونستركتور الخاص والثوابت المكشوفة. */
public class ShiftAlarm extends ShiftAlarmSource {
    public static final String ACTION_FIRE = "dev.togo.rider.offlinemap.SHIFT_ALARM";
    public static final String CHANNEL_ID = "shift2";
    public static final ShiftAlarm INSTANCE = new ShiftAlarm();
    private ShiftAlarm() { super(); }
}
