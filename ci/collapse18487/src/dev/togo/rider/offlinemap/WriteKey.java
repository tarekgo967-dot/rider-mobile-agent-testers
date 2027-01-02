package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import dev.togo.rider.source18419.*;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class WriteKey {

    private static final String PREFS = "rider-diag";
    private static final String TAG = "rider-write";

    public WriteKey() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.WriteKey INSTANCE = new dev.togo.rider.offlinemap.WriteKey();
}
