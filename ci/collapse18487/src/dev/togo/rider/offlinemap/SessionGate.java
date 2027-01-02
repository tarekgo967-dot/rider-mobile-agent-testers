package dev.togo.rider.offlinemap;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class SessionGate {

    private static final String TAG = "rider-auth";
    private static final Object lock = new Object();

    public SessionGate() {
    }

    public final String freshJwt(Context context, String stale) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            String jwt = Session.INSTANCE.jwt(context);
            if (jwt != null && !Intrinsics.areEqual(jwt, stale)) {
                Log.i(TAG, "session-refresh reuse current=1");
                return jwt;
            }
            AuthClient.Identity identity = new AuthClient(context)
                    .readIdentity(context);
            String refreshed = identity.getJwt();
            if (refreshed != null
                    && !Intrinsics.areEqual(refreshed, stale)) {
                Log.i(TAG, "session-refresh ok status="
                        + identity.getStatus());
                return refreshed;
            }
            Log.w(TAG, "session-refresh no-change status="
                    + identity.getStatus() + " same="
                    + (refreshed != null
                            && Intrinsics.areEqual(refreshed, stale)));
            return null;
        }
    }

    public final String ensureFresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Session.INSTANCE.jwtMillisLeft(context) > 60000L) {
            return Session.INSTANCE.jwt(context);
        }
        Log.i(TAG, "session-refresh early millis_left="
                + Session.INSTANCE.jwtMillisLeft(context));
        return freshJwt(context, Session.INSTANCE.jwt(context));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.SessionGate بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.SessionGate INSTANCE = new dev.togo.rider.offlinemap.SessionGate();
}
