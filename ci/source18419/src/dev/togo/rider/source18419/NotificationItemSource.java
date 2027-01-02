package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.NotificationCenter;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة NotificationCenter$Item (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 9 حقلًا بترتيبها، فحوص
 * Intrinsics على ['id', 'kind', 'title', 'body', 'createdAt']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * حقول جسم إضافية ['deliveredAt', 'ntAck', 'ntDelivered', 'ntOpened', 'ntRead', 'priority', 'reason', 'reference', 'reversedBy', 'reverses', 'sender'] بنفس الوصول.
 * NotificationCenter$Item في smali غلاف يرث NotificationItemSource.
 */
public class NotificationItemSource {
    protected final String id;
    protected final String kind;
    protected final String title;
    protected final String body;
    protected final String createdAt;
    protected final String openedAt;
    protected final String readAt;
    protected final String acknowledgedAt;
    protected final Long amountMinor;
    public String deliveredAt;
    public String ntAck;
    public String ntDelivered;
    public String ntOpened;
    public String ntRead;
    public String priority;
    public String reason;
    public String reference;
    public String reversedBy;
    public String reverses;
    public String sender;

    protected NotificationItemSource(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.id = id;
        this.kind = kind;
        this.title = title;
        this.body = body;
        this.createdAt = createdAt;
        this.openedAt = openedAt;
        this.readAt = readAt;
        this.acknowledgedAt = acknowledgedAt;
        this.amountMinor = amountMinor;
    }

    public final String getId() { return id; }
    public final String component1() { return id; }
    public final String getKind() { return kind; }
    public final String component2() { return kind; }
    public final String getTitle() { return title; }
    public final String component3() { return title; }
    public final String getBody() { return body; }
    public final String component4() { return body; }
    public final String getCreatedAt() { return createdAt; }
    public final String component5() { return createdAt; }
    public final String component6() { return openedAt; }
    public final String component7() { return readAt; }
    public final String component8() { return acknowledgedAt; }
    public final Long getAmountMinor() { return amountMinor; }
    public final Long component9() { return amountMinor; }

    public final String getAcknowledgedAt() {
        return ntAck != null ? ntAck : acknowledgedAt;
    }

    public final String getOpenedAt() {
        return ntOpened != null ? ntOpened : openedAt;
    }

    public final String getReadAt() {
        return ntRead != null ? ntRead : readAt;
    }

    public final boolean getPending() {
        return dev.togo.rider.offlinemap.Nt498.itemPending(
            (dev.togo.rider.offlinemap.NotificationCenter.Item) this);
    }

    public final boolean getUnread() {
        return dev.togo.rider.offlinemap.Nt498.itemUnread(
            (dev.togo.rider.offlinemap.NotificationCenter.Item) this);
    }

    public final NotificationCenter.Item copy(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new NotificationCenter.Item(id, kind, title, body, createdAt, openedAt, readAt, acknowledgedAt, amountMinor);
    }

    public static NotificationCenter.Item copy$default(NotificationCenter.Item self, String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) kind = self.kind;
        if ((mask & 4) != 0) title = self.title;
        if ((mask & 8) != 0) body = self.body;
        if ((mask & 16) != 0) createdAt = self.createdAt;
        if ((mask & 32) != 0) openedAt = self.openedAt;
        if ((mask & 64) != 0) readAt = self.readAt;
        if ((mask & 128) != 0) acknowledgedAt = self.acknowledgedAt;
        if ((mask & 256) != 0) amountMinor = self.amountMinor;
        return self.copy(id, kind, title, body, createdAt, openedAt, readAt, acknowledgedAt, amountMinor);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof NotificationCenter.Item)) return false;
        NotificationCenter.Item o = (NotificationCenter.Item) other;
        if (!Intrinsics.areEqual(id, o.id)) return false;
        if (!Intrinsics.areEqual(kind, o.kind)) return false;
        if (!Intrinsics.areEqual(title, o.title)) return false;
        if (!Intrinsics.areEqual(body, o.body)) return false;
        if (!Intrinsics.areEqual(createdAt, o.createdAt)) return false;
        if (!Intrinsics.areEqual(openedAt, o.openedAt)) return false;
        if (!Intrinsics.areEqual(readAt, o.readAt)) return false;
        if (!Intrinsics.areEqual(acknowledgedAt, o.acknowledgedAt)) return false;
        if (!Intrinsics.areEqual(amountMinor, o.amountMinor)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + kind.hashCode();
        result = result * 31 + title.hashCode();
        result = result * 31 + body.hashCode();
        result = result * 31 + createdAt.hashCode();
        result = result * 31 + (openedAt != null ? openedAt.hashCode() : 0);
        result = result * 31 + (readAt != null ? readAt.hashCode() : 0);
        result = result * 31 + (acknowledgedAt != null ? acknowledgedAt.hashCode() : 0);
        result = result * 31 + (amountMinor != null ? amountMinor.hashCode() : 0);
        return result;
    }

    @Override public String toString() {
        return "Item(id=" + id
            + ", kind=" + kind
            + ", title=" + title
            + ", body=" + body
            + ", createdAt=" + createdAt
            + ", openedAt=" + openedAt
            + ", readAt=" + readAt
            + ", acknowledgedAt=" + acknowledgedAt
            + ", amountMinor=" + amountMinor
            + ")";
    }

    // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.NotificationCenter$Item
    // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
    public /* synthetic */ NotificationItemSource(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, java.lang.String a6, java.lang.String a7, java.lang.Long a8, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this(a0, a1, a2, a3, a4, a5, a6, a7, (mask & 256) != 0 ? null : a8);
    }
}
