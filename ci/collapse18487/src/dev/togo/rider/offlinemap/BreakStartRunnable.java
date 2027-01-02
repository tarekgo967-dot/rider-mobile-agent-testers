package dev.togo.rider.offlinemap;

import dev.togo.rider.helper.BreakHelper;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class BreakStartRunnable implements Runnable {

    private final MainActivity activity;

    public BreakStartRunnable(MainActivity activity) {
        this.activity = activity;
    }

    public void run() {
        BreakFlag.INSTANCE.set(this.activity, true);
        BreakHelper.scheduleReminder(this.activity);
        MainActivity.access$renderMapSheet(this.activity);
    }
}
