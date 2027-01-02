package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.NotificationsPostResultSource;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث
 * NotificationsSource ويحتفظ بـINSTANCE وclinit وTAG (18460)؛
 * PostResult غلاف يرث سورس 18440. */
public final class Notifications
        extends dev.togo.rider.source18419.NotificationsSource {
    public static final Notifications INSTANCE = new Notifications();
    private Notifications() { super(); }
    public static class PostResult extends NotificationsPostResultSource {
        public PostResult(boolean posted, String reason) { super(posted, reason); }
    }
}
