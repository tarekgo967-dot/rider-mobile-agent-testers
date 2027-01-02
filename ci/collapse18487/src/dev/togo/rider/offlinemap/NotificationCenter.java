package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NotificationCenter {


    

    public final String groupKey(NotificationCenter.Item item) {
        return Nt498.groupKey(item);
    }

    public final int unread(List items) {
        return Nt498.unreadCount(items);
    }

    public NotificationCenter() {
    }

    

    private final String text(JSONObject o, String key) {
        if (!o.has(key) || o.isNull(key)) {
            return "";
        }
        String optString = o.optString(key, "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        return optString;
    }

    private final String nullable(JSONObject o, String key) {
        if (!o.has(key) || o.isNull(key)) {
            return null;
        }
        String optString = o.optString(key, "");
        return StringsKt.isBlank(optString) ? null : optString;
    }

    
    public final NotificationCenter.Item item(JSONObject o) {
        Intrinsics.checkNotNullParameter(o, "o");
        String text = text(o, "id");
        if (StringsKt.isBlank(text)) {
            return null;
        }
        String str = text;
        String text2 = text(o, "kind");
        String text3 = text(o, "title");
        String text4 = text(o, "body");
        String text5 = text(o, "created_at");
        String nullable = nullable(o, "opened_at");
        String nullable2 = nullable(o, "read_at");
        String nullable3 = nullable(o, "acknowledged_at");
        String nullable4 = nullable(o, "amount_minor");
        Long amount = null;
        if (nullable4 != null) {
            try {
                amount = Long.valueOf(Long.parseLong(nullable4));
            } catch (Throwable th) {
                amount = null;
            }
        }
        NotificationCenter.Item item = new NotificationCenter.Item(str, text2, text3, text4, text5, nullable, nullable2, nullable3, amount);
        item.priority = nullable(o, "priority");
        item.reason = nullable(o, "reason");
        item.reference = nullable(o, "reference");
        item.sender = nullable(o, "sender");
        item.reverses = nullable(o, "reverses");
        item.reversedBy = nullable(o, "reversed_by");
        item.deliveredAt = nullable(o, "delivered_at");
        return item;
    }

    public final NotificationCenter.Answer parse(GatewayClient.Answer answer) {
        NotificationCenter.Item item;
        Intrinsics.checkNotNullParameter(answer, "answer");
        if (!answer.getOk()) {
            List emptyList = CollectionsKt.emptyList();
            String code = answer.getCode();
            if (code == null) {
                code = "SRV";
            }
            return new NotificationCenter.Answer(false, emptyList, code);
        }
        JSONObject data = answer.getData();
        if (data == null) {
            return new NotificationCenter.Answer(true, CollectionsKt.emptyList(), null);
        }
        JSONArray optJSONArray = data.optJSONArray("rows");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        ArrayList arrayList = new ArrayList(optJSONArray.length());
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null && (item = item(optJSONObject)) != null) {
                arrayList.add(item);
            }
        }
        return new NotificationCenter.Answer(true, arrayList, null);
    }

    public final String badge(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int unread = unread(items);
        if (unread <= 0) {
            return "";
        }
        if (unread > 99) {
            return "99+";
        }
        return String.valueOf(unread);
    }

    public final NotificationCenter.Answer load(PostgrestClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return parse(client.rpc("rider_v2_notifications", new JSONObject()));
    }

    public final GatewayClient.Answer mark(PostgrestClient client, String id, String event, String requestKey) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        JSONObject put;
        try {
            put = new JSONObject().put("p", new JSONObject()
                    .put("notification_id", id).put("event", event));
        } catch (org.json.JSONException e) {
            throw new RuntimeException(e);
        }
        Intrinsics.checkNotNullExpressionValue(put, "put(...)");
        return client.mutateRpc("rider_v2_notification_mark", put, requestKey);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.NotificationCenter بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.NotificationCenter INSTANCE = new dev.togo.rider.offlinemap.NotificationCenter();
    public static final class Item {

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

        public Item(String id, String kind, String title, String body, String createdAt, String openedAt, String readAt, String acknowledgedAt, Long amountMinor) {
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

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.NotificationCenter.Item
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Item(java.lang.String a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, java.lang.String a6, java.lang.String a7, java.lang.Long a8, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, a2, a3, a4, a5, a6, a7, (mask & 256) != 0 ? null : a8);
        }
    }
    public static final class Answer {

        protected final boolean ok;
        protected final List items;
        protected final String error;

        public Answer(boolean ok, List items, String error) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.ok = ok;
            this.items = items;
            this.error = error;
        }

        public final boolean getOk() { return ok; }
        public final boolean component1() { return ok; }
        public final List getItems() { return items; }
        public final List component2() { return items; }
        public final String getError() { return error; }
        public final String component3() { return error; }
        public final NotificationCenter.Answer copy(boolean ok, List items, String error) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new NotificationCenter.Answer(ok, items, error);
        }

        public static NotificationCenter.Answer copy$default(NotificationCenter.Answer self, boolean ok, List items, String error,
                int mask, Object marker) {
            if ((mask & 1) != 0) ok = self.ok;
            if ((mask & 2) != 0) items = self.items;
            if ((mask & 4) != 0) error = self.error;
            return self.copy(ok, items, error);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof NotificationCenter.Answer)) return false;
            NotificationCenter.Answer o = (NotificationCenter.Answer) other;
            if (ok != o.ok) return false;
            if (!Intrinsics.areEqual(items, o.items)) return false;
            if (!Intrinsics.areEqual(error, o.error)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(ok);
            result = result * 31 + items.hashCode();
            result = result * 31 + (error != null ? error.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "Answer(ok=" + ok
                + ", items=" + items
                + ", error=" + error
                + ")";
        }
    }
}
