package dev.togo.rider.helper;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;

/** 30-minute break reminder. Reminder only: never ends the break. */
public final class BreakReminderReceiver extends BroadcastReceiver {
    private static final String TAG = "RiderBreak";
    static final String CHANNEL = "break-reminder";
    static final int NOTIF_ID = 49830;

    public static boolean stillOnBreak(String stateJson, long startedAt, long now) {
        if (startedAt <= 0 || stateJson == null) return false;
        if (!stateJson.replace(" ", "").contains("\"paused\":true")) return false;
        return now - startedAt >= BreakHelper.REMINDER_MS - 60_000L;
    }

    @Override public void onReceive(Context ctx, Intent intent) {
        try {
            SharedPreferences p = ctx.getSharedPreferences("rider-break", Context.MODE_PRIVATE);
            long startedAt = p.getLong("break_started_at", 0L);
            String state = p.getString("break_state", null);
            if (!stillOnBreak(state, startedAt, System.currentTimeMillis())) {
                Log.i(TAG, "break-reminder skipped: not on break");
                return;
            }
            NotificationManager nm =
                    (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm == null) return;
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel ch = new NotificationChannel(
                        CHANNEL, "تذكير الاستراحة", NotificationManager.IMPORTANCE_HIGH);
                nm.createNotificationChannel(ch);
            }
            Intent open = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
            PendingIntent pi = null;
            if (open != null) {
                open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                int flags = PendingIntent.FLAG_UPDATE_CURRENT;
                if (Build.VERSION.SDK_INT >= 23) flags |= PendingIntent.FLAG_IMMUTABLE;
                pi = PendingIntent.getActivity(ctx, NOTIF_ID, open, flags);
            }
            Notification.Builder b = Build.VERSION.SDK_INT >= 26
                    ? new Notification.Builder(ctx, CHANNEL)
                    : new Notification.Builder(ctx);
            b.setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle("مرّت ٣٠ دقيقة والاستراحة مستمرة")
                    .setContentText("ارجع إلى المناوبة: افتح التطبيق واضغط «إنهاء الاستراحة» ثم تابع عملك.")
                    .setStyle(new Notification.BigTextStyle().bigText(
                            "ارجع إلى المناوبة: افتح التطبيق واضغط «إنهاء الاستراحة» ثم تابع عملك."))
                    .setAutoCancel(true)
                    .setPriority(Notification.PRIORITY_HIGH);
            if (pi != null) b.setContentIntent(pi);
            nm.notify(NOTIF_ID, b.build());
            Log.i(TAG, "break-reminder notified");
        } catch (Throwable t) {
            Log.e(TAG, "break-reminder failed", t);
        }
    }
}
