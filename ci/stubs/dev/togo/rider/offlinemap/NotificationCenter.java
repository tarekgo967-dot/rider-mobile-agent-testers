package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث
 * NotificationCenterSource ويحتفظ بـINSTANCE وclinit (18460)؛
 * Item/Answer غلافان يرثان سورس 18440. */
public final class NotificationCenter
        extends dev.togo.rider.source18419.NotificationCenterSource {
    public static final NotificationCenter INSTANCE = new NotificationCenter();
    public NotificationCenter() { super(); }
    public static class Item extends dev.togo.rider.source18419.NotificationItemSource {
        public Item(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor) { super(id, kind, title, body, createdAt, openedAt, readAt, acknowledgedAt, amountMinor); }
        public Item(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(id, kind, title, body, createdAt, openedAt, readAt, acknowledgedAt, amountMinor, mask, marker);
        }
    }
    public static class Answer extends dev.togo.rider.source18419.NotificationAnswerSource {
        public Answer(boolean ok, java.util.List items, String error) { super(ok, items, error); }
    }
}
