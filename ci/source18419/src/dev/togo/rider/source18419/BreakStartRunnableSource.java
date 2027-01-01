package dev.togo.rider.source18419;

import dev.togo.rider.helper.BreakHelper;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.MainActivity;

/**
 * 18455: نقل BreakStartRunnable من smali إلى سورس Java
 * مترجم بنفس الحقل الخاص والترتيب: BreakFlag.set ثم
 * scheduleReminder ثم access$renderMapSheet.
 */
public class BreakStartRunnableSource implements Runnable {
    private final MainActivity activity;

    public BreakStartRunnableSource(MainActivity activity) {
        this.activity = activity;
    }

    public void run() {
        BreakFlag.INSTANCE.set(this.activity, true);
        BreakHelper.scheduleReminder(this.activity);
        MainActivity.access$renderMapSheet(this.activity);
    }
}
