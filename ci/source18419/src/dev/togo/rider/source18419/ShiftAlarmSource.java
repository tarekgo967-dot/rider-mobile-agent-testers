package dev.togo.rider.source18419;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.ShiftAlarmPlan;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/**
 * 18448: نقل وحدة ShiftAlarm كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الثوابت (ACTION_FIRE/CHANNEL_ID/CHANNEL_NAME/
 * PREFS=rider-alarm/KEY_BINDING/KEY_IDS/TAG=RiderAlarm/TEST_ID=8999/
 * TEST_TITLE) وensureChannel/ensureExactPermission/canNotify/apply/
 * scheduleOne/scheduleTest/cancelAll/fromState بنفس الفروع واللوجات
 * (alarm-channel/alarm-exact/alarm-apply/alarm-plan/alarm-scheduled/
 * alarm-test/alarm-cancelled) وأعلام PendingIntent وIntent
 * الـReceiver بنفس اسمه المكشوف في المانيفست. runCatching في
 * ensureExactPermission أُعيد بناؤها try/catch صريحة بنفس لوج الفشل.
 * ShiftAlarm في smali غلاف يرث ShiftAlarmSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص وحقلي ACTION_FIRE/CHANNEL_ID
 * المكشوفين بنفس القيم.
 */
/* loaded from: classes.dex */
public class ShiftAlarmSource {
    public static final String ACTION_FIRE = "dev.togo.rider.offlinemap.SHIFT_ALARM";
    private static final String CHANNEL = "shift2";
    public static final String CHANNEL_ID = "shift2";
    private static final String CHANNEL_NAME = "رسائل الإدارة";
    private static final String KEY_BINDING = "binding";
    private static final String KEY_IDS = "ids";
    private static final String PREFS = "rider-alarm";
    private static final String TAG = "RiderAlarm";
    private static final int TEST_ID = 8999;
    private static final String TEST_TITLE = "حان موعد بدء المناوبة (تجربة)";

    protected ShiftAlarmSource() {
    }

    public final void ensureChannel(Context context) {
        NotificationManager notificationManager;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) != null && notificationManager.getNotificationChannel("shift2") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("shift2", CHANNEL_NAME, 4);
            notificationChannel.setDescription("إنذارات ورسائل من إدارة العمليات");
            notificationChannel.enableVibration(true);
            notificationChannel.setBypassDnd(false);
            notificationChannel.setLockscreenVisibility(1);
            notificationChannel.setSound(Uri.parse("android.resource://" + packageName + "/raw/togo_alarm"), new AudioAttributes.Builder().setUsage(4).setContentType(4).build());
            notificationManager.createNotificationChannel(notificationChannel);
            Log.i(TAG, "alarm-channel created id=shift2 importance=high sound=default reason=no-asset");
        }
    }

    public final void ensureExactPermission(Activity activity) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 31 && (alarmManager = (AlarmManager) activity.getSystemService(AlarmManager.class)) != null) {
            boolean canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
            Log.i(TAG, "alarm-exact permitted=" + canScheduleExactAlarms);
            if (canScheduleExactAlarms) {
                return;
            }
            try {
                activity.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM").setData(Uri.parse("package:" + activity.getPackageName())));
            } catch (Throwable th) {
                Log.w(TAG, "alarm-exact settings-failed " + th.getMessage());
            }
        }
    }

    public final boolean canNotify(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0;
    }

    public final int apply(Context context, ShiftAlarmPlan.Plan plan, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((AlarmManager) context.getSystemService(AlarmManager.class)) == null) {
            Log.w(TAG, "alarm-apply skipped reason=no-alarm-service");
            return 0;
        }
        if (plan == null) {
            Log.i(TAG, "alarm-apply skipped reason=no-card");
            return 0;
        }
        if (plan.getCancel()) {
            cancelAll(context, "plan-cancel");
            return 0;
        }
        if (plan.getInvalid()) {
            cancelAll(context, "plan-invalid");
            String binding = plan.getBinding();
            Log.w(TAG, "alarm-plan invalid binding=" + (binding != null ? binding : "-"));
            return 0;
        }
        cancelAll(context, "reschedule");
        boolean canNotify = canNotify(context);
        ArrayList arrayList = new ArrayList(plan.getJobs().size());
        int i = 0;
        for (ShiftAlarmPlan.Job job : (List<ShiftAlarmPlan.Job>) plan.getJobs()) {
            if (job.getAtMillis() > System.currentTimeMillis() && scheduleOne(context, job.getId(), job.getTitle(), job.getAtMillis(), plan.getBinding())) {
                arrayList.add(String.valueOf(job.getId()));
                i++;
            }
        }
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY_BINDING, plan.getBinding()).putString(KEY_IDS, CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null)).apply();
        String binding2 = plan.getBinding();
        Log.i(TAG, "alarm-plan binding=" + (binding2 != null ? binding2 : "-") + " jobs=" + plan.getJobs().size() + " scheduled=" + i + " notifications=" + (canNotify ? "granted" : "denied"));
        return i;
    }

    private final boolean scheduleOne(Context context, int id, String title, long at, String binding) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            Log.w(TAG, "alarm-schedule skipped id=" + id + " reason=no-alarm-service");
            return false;
        }
        ensureChannel(context);
        Intent intent = new Intent(context, (Class<?>) dev.togo.rider.offlinemap.ShiftAlarmReceiver.class);
        intent.setAction(ACTION_FIRE);
        intent.putExtra("id", id);
        intent.putExtra("title", title);
        intent.putExtra(KEY_BINDING, binding);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, id, intent, 201326592);
        try {
            if (Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
                alarmManager.setAndAllowWhileIdle(0, at, broadcast);
                Log.i(TAG, "alarm-scheduled id=" + id + " at=" + at + " kind=allow-while-idle exact=false reason=no-permission");
            } else {
                Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                intent2.setFlags(335544320);
                        alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(at, PendingIntent.getActivity(context, id, intent2, 201326592)), broadcast);
                Log.i(TAG, "alarm-scheduled id=" + id + " at=" + at + " kind=alarmclock exact=true");
            }
            return true;
        } catch (SecurityException e) {
            Log.w(TAG, "alarm-schedule refused id=" + id + " reason=" + e.getMessage());
            return false;
        } catch (Exception e2) {
            Log.w(TAG, "alarm-schedule failed id=" + id + " reason=" + e2.getMessage());
            return false;
        }
    }

    public final void scheduleTest(Context context, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis() + 60000;
        Log.i(TAG, "alarm-test pressed uid=" + (uid != null) + " at=" + currentTimeMillis);
        Log.i(TAG, "alarm-test scheduled=" + scheduleOne(context, TEST_ID, TEST_TITLE, currentTimeMillis, uid != null ? uid + "/test" : null) + " id=8999 notifications=" + (canNotify(context) ? "granted" : "denied"));
    }

    public final void cancelAll(Context context, String reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (alarmManager == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        String string = sharedPreferences.getString(KEY_IDS, "");
        List split$default = StringsKt.split$default((CharSequence) (string != null ? string : ""), new char[]{','}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        for (String str : arrayList2) {
            Intent intent = new Intent(context, (Class<?>) dev.togo.rider.offlinemap.ShiftAlarmReceiver.class);
            intent.setAction(ACTION_FIRE);
            Integer intOrNull = StringsKt.toIntOrNull(str);
            if (intOrNull != null) {
                PendingIntent broadcast = PendingIntent.getBroadcast(context, intOrNull.intValue(), intent, 201326592);
                alarmManager.cancel(broadcast);
                broadcast.cancel();
            }
        }
        sharedPreferences.edit().remove(KEY_IDS).remove(KEY_BINDING).apply();
        Log.i(TAG, "alarm-cancelled reason=" + reason + " count=" + arrayList2.size());
    }

    public final void fromState(Context context, JSONObject state, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        apply(context, ShiftAlarmPlan.INSTANCE.plan(state, uid, System.currentTimeMillis()), uid);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.ShiftAlarm بنفس الترتيب
    public static dev.togo.rider.offlinemap.ShiftAlarm clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.ShiftAlarm();
    }
}
