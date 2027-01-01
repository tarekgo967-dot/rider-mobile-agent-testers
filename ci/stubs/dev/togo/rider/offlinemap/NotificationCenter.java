package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاسات الحقيقية غلافات smali ترث سورس 18440. */
public class NotificationCenter {
    public static class Item extends dev.togo.rider.source18419.NotificationItemSource {
        public Item(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor) { super(id, kind, title, body, createdAt, openedAt, readAt, acknowledgedAt, amountMinor); }
        public Item(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(id, kind, title, body, createdAt, openedAt, readAt, acknowledgedAt, amountMinor);
        }
    }
    public static class Answer extends dev.togo.rider.source18419.NotificationAnswerSource {
        public Answer(boolean ok, java.util.List items, String error) { super(ok, items, error); }
    }
}
