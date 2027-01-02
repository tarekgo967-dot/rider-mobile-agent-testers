package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.PostgrestClient;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18460: نقل NotificationCenter (عنقود C6 الإشعارات) من smali
 * إلى سورس Java مترجم، نقل حرفي: groupKey/unread تفويض لـNt498
 * (لا يُلمس)، وitem/parse/badge/load/mark بنفس النصوص والمفاتيح
 * (rider_v2_notifications وrider_v2_notification_mark) وفروع
 * الخطأ. NotificationCenter في smali غلاف يرث هذا السورس
 * ويحتفظ بـINSTANCE وclinit والكونستركتور الخاص؛ Item/Answer
 * غلافان قائمان من 18440. jadx فكّ الكلاس (165 سطرًا) واتحقق
 * ضد smali tree159؛ أُصلح amount_minor (Result إلى try/catch
 * وnull افتراضيًا) ومفتاح "event" حرفيًا.
 */
public class NotificationCenterSource {

    

    public final String groupKey(NotificationCenter.Item item) {
        return Nt498.groupKey(item);
    }

    public final int unread(List items) {
        return Nt498.unreadCount(items);
    }

    protected NotificationCenterSource() {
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
    public static dev.togo.rider.offlinemap.NotificationCenter clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.NotificationCenter();
    }
}
