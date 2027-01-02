package dev.togo.rider.offlinemap;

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
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Notifications {

    private static final String TAG = "RiderNotify";

    

    public Notifications() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.Notifications INSTANCE = new dev.togo.rider.offlinemap.Notifications();
    public static final class PostResult {

        protected final boolean posted;
        protected final String reason;

        public PostResult(boolean posted, String reason) {
            this.posted = posted;
            this.reason = reason;
        }

        public final boolean getPosted() { return posted; }
        public final boolean component1() { return posted; }
        public final String getReason() { return reason; }
        public final String component2() { return reason; }
        public final Notifications.PostResult copy(boolean posted, String reason) {
            return new Notifications.PostResult(posted, reason);
        }

        public static Notifications.PostResult copy$default(Notifications.PostResult self, boolean posted, String reason,
                int mask, Object marker) {
            if ((mask & 1) != 0) posted = self.posted;
            if ((mask & 2) != 0) reason = self.reason;
            return self.copy(posted, reason);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof Notifications.PostResult)) return false;
            Notifications.PostResult o = (Notifications.PostResult) other;
            if (posted != o.posted) return false;
            if (!Intrinsics.areEqual(reason, o.reason)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(posted);
            result = result * 31 + (reason != null ? reason.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "PostResult(posted=" + posted
                + ", reason=" + reason
                + ")";
        }
    }
}
