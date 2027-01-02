package dev.togo.rider.offlinemap;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Notifications;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class ShiftAlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            onReceive$orig111(context, intent);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 shiftAlarmRecv", th);
        }
    }

    public void onReceive$orig111(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), dev.togo.rider.offlinemap.ShiftAlarm.ACTION_FIRE)) {
            int intExtra = intent.getIntExtra("id", 0);
            String stringExtra = intent.getStringExtra("title");
            if (stringExtra == null) {
                stringExtra = dev.togo.rider.offlinemap.ShiftAlarmPlan.TITLE_NOW;
            }
            Log.i("RiderAlarm", "alarm-fired id=" + intExtra + " at=" + System.currentTimeMillis() + " title=" + stringExtra);
            Notifications.PostResult shift = Notifications.INSTANCE.shift(context, intExtra, stringExtra, dev.togo.rider.offlinemap.ShiftAlarmPlan.BODY);
            boolean posted = shift.getPosted();
            String reason = shift.getReason();
            if (reason == null) {
                reason = "-";
            }
            Log.i("RiderAlarm", "alarm-notified id=" + intExtra + " channel=shift2 posted=" + posted + " reason=" + reason);
        }
    }
    public ShiftAlarmReceiver() {
    }
}
