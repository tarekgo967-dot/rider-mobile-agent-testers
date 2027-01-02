package androidx.core.app;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class NotificationCompat {
    public static class Builder {
        public Builder(Context context, String channelId) { }
        public Builder setSmallIcon(int icon) { return this; }
        public Builder setContentTitle(CharSequence title) { return this; }
        public Builder setContentText(CharSequence text) { return this; }
        public Builder setPriority(int priority) { return this; }
        public Builder setOngoing(boolean ongoing) { return this; }
        public Builder setOnlyAlertOnce(boolean onlyAlertOnce) { return this; }
        public Builder setProgress(int max, int progress, boolean indeterminate) { return this; }
        public Builder setAutoCancel(boolean autoCancel) { return this; }
        public Builder setContentIntent(PendingIntent intent) { return this; }
        public Builder setStyle(Style style) { return this; }
        public Builder setCategory(String category) { return this; }
        public Notification build() { return null; }
    }
    public static class Style { }
    public static class BigTextStyle extends Style {
        public BigTextStyle bigText(CharSequence text) { return this; }
    }
}
