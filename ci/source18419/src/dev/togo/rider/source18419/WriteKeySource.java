package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18454: نقل WriteKey (object مفتاح كتابة idempotent) من smali إلى
 * سورس Java مترجم (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس
 * مفاتيح SharedPreferences ونصوص اللوج ومنطق إعادة الاستخدام؛
 * INSTANCE وclinit في الغلاف. القيم UUID مولدة وقت التشغيل لا
 * أسرار في السورس أو الاختبارات.
 */
public class WriteKeySource {
    private static final String PREFS = "rider-diag";
    private static final String TAG = "rider-write";

    protected WriteKeySource() {
    }

    public final String keyFor(Context context, String name, String orderId,
            String payload) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(payload, "payload");
        SharedPreferences prefs = context.getSharedPreferences(PREFS, 0);
        String key = "wk:" + name + ":" + orderId;
        String payloadKey = key + ":payload";
        String existing = prefs.getString(key, null);
        String existingPayload = prefs.getString(payloadKey, null);
        if (existing != null && Intrinsics.areEqual(existingPayload, payload)) {
            Log.i(TAG, "write-key reuse name=" + name + " order=" + orderId
                    + " key=" + existing);
            return existing;
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        prefs.edit().putString(key, uuid).putString(payloadKey, payload)
                .apply();
        Log.i(TAG, "write-key new name=" + name + " order=" + orderId
                + " key=" + uuid + " reused_old=" + (existing != null));
        return uuid;
    }

    public final void clear(Context context, String name, String orderId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        String key = "wk:" + name + ":" + orderId;
        context.getSharedPreferences(PREFS, 0).edit().remove(key)
                .remove(key + ":payload").apply();
        Log.i(TAG, "write-key cleared name=" + name + " order=" + orderId);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.WriteKey بنفس الترتيب
    public static dev.togo.rider.offlinemap.WriteKey clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.WriteKey();
    }
}
