package dev.togo.rider.source18419;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Notifications;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18460: نقل Notifications (عنقود C6 الإشعارات، حي بمرجع
 * classes5 من ShiftAlarmReceiverSource) من smali إلى سورس Java
 * مترجم، نقل حرفي: نفس قناة shift2 والأعلام (Intent
 * 335544320 وPendingIntent 201326592) والأيقونة 0x108009b
 * والأولوية والفئة "alarm" وفروع الرفض واللوجات وأسباب
 * PostResult. Notifications في smali غلاف يرث هذا السورس
 * ويحتفظ بـINSTANCE وclinit والكونستركتور الخاص وTAG؛
 * PostResult غلاف قائم من 18440. jadx فكّ الكلاس (110 أسطر)
 * واتحقق ضد smali tree159؛ أُصلح Result الخاص بـlisted.
 */
public class NotificationsSource {
    private static final String TAG = "RiderNotify";

    

    protected NotificationsSource() {
    }

    public final Notifications.PostResult shift(Context context, int id, String title, String body) {
        NotificationChannel notificationChannel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            Log.w(TAG, "notify-skipped id=" + id + " reason=no-notification-service");
            return new Notifications.PostResult(false, "no-notification-service");
        }
        if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
            Log.w(TAG, "notify-refused id=" + id + " reason=notifications-denied");
            return new Notifications.PostResult(false, "notifications-denied");
        }
        if (Build.VERSION.SDK_INT >= 26 && (notificationChannel = notificationManager.getNotificationChannel("shift2")) != null && notificationChannel.getImportance() == 0) {
            Log.w(TAG, "notify-refused id=" + id + " reason=channel-blocked channel=shift2");
            return new Notifications.PostResult(false, "channel-blocked");
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        String str = body;
        Notification build = new NotificationCompat.Builder(context, "shift2").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(title).setContentText(str).setStyle(new NotificationCompat.BigTextStyle().bigText(str)).setPriority(1).setCategory("alarm").setAutoCancel(false).setOngoing(false).setContentIntent(PendingIntent.getActivity(context, id, intent, 201326592)).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        try {
            notificationManager.notify(id, build);
            boolean listed;
            try {
                StatusBarNotification[] activeNotifications =
                        notificationManager.getActiveNotifications();
                Intrinsics.checkNotNullExpressionValue(activeNotifications,
                        "getActiveNotifications(...)");
                boolean found = false;
                for (StatusBarNotification active : activeNotifications) {
                    if (active.getId() == id) {
                        found = true;
                        break;
                    }
                }
                listed = found;
            } catch (Throwable th) {
                listed = false;
            }
            Log.i(TAG, "notify-posted id=" + id + " channel=shift2 listed=" + listed);
            return new Notifications.PostResult(true, null);
        } catch (SecurityException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "security";
            }
            Log.w(TAG, "notify-refused id=" + id + " reason=" + message);
            return new Notifications.PostResult(false, "notifications-denied");
        } catch (Exception e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "unknown";
            }
            Log.w(TAG, "notify-failed id=" + id + " reason=" + message2);
            return new Notifications.PostResult(false, "failed");
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.Notifications بنفس الترتيب
    public static dev.togo.rider.offlinemap.Notifications clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.Notifications();
    }
}
