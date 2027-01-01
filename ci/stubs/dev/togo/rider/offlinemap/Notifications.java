package dev.togo.rider.offlinemap;
import android.content.Context;
import dev.togo.rider.source18419.NotificationsPostResultSource;
/** Stub تجميع فقط: الكلاسات الحقيقية في smali (Notifications لم
 * تُنقل — من الممنوعات) وPostResult غلاف يرث سورس 18440؛ التوقيع
 * هنا حرفيًا من smali: INSTANCE وshift(Context,int,String,String). */
public class Notifications {
    public static final Notifications INSTANCE = new Notifications();
    private Notifications() { }
    public PostResult shift(Context context, int id, String title, String body) {
        return new PostResult(false, "stub");
    }
    public static class PostResult extends NotificationsPostResultSource {
        public PostResult(boolean posted, String reason) { super(posted, reason); }
    }
}
