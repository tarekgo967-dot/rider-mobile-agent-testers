package dev.togo.rider.source18419;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Notifications;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18448: نقل وحدة ShiftAlarmReceiver كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي: onReceive يلف onReceive$orig111 بـtry/catch
 * Throwable ولوج async-guard111 shiftAlarmRecv على MainActivity.TAG،
 * والأصل يتحقق من ACTION_FIRE ويقرأ id/title (الافتراضي TITLE_NOW)
 * وينادي Notifications.shift بـBODY ويلوج alarm-fired/alarm-notified
 * بنفس النصوص. ShiftAlarmReceiver في smali غلاف يرث هذا الكلاس
 * وبيحتفظ بالكونستركتور العام بنفس التوقيع، واسمه وintent-filter
 * في المانيفست بلا أي تغيير.
 */
/* loaded from: classes.dex */
public class ShiftAlarmReceiverSource extends BroadcastReceiver {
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
        if (Intrinsics.areEqual(intent.getAction(), ShiftAlarmSource.ACTION_FIRE)) {
            int intExtra = intent.getIntExtra("id", 0);
            String stringExtra = intent.getStringExtra("title");
            if (stringExtra == null) {
                stringExtra = ShiftAlarmPlanSource.TITLE_NOW;
            }
            Log.i("RiderAlarm", "alarm-fired id=" + intExtra + " at=" + System.currentTimeMillis() + " title=" + stringExtra);
            Notifications.PostResult shift = Notifications.INSTANCE.shift(context, intExtra, stringExtra, ShiftAlarmPlanSource.BODY);
            boolean posted = shift.getPosted();
            String reason = shift.getReason();
            if (reason == null) {
                reason = "-";
            }
            Log.i("RiderAlarm", "alarm-notified id=" + intExtra + " channel=shift2 posted=" + posted + " reason=" + reason);
        }
    }
}
