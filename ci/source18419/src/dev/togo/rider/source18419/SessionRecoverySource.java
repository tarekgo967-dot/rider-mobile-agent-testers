package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionRecovery;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18454: نقل SessionRecovery (object) من smali إلى سورس Java مترجم
 * (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس قرار RETRY/
 * SIGN_IN ونصوص اللوج ومسح الجلسة والملف؛ Decision enum سورس
 * بنفس الاسم الكامل وترتيب clinit في classes5.dex، وINSTANCE
 * وclinit في الغلاف.
 */
public class SessionRecoverySource {
    private static final String TAG = "rider-auth";

    protected SessionRecoverySource() {
    }

    public final SessionRecovery$Outcome decide(String source,
            Function0 refresh) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        String jwt = (String) refresh.invoke();
        if (jwt != null) {
            Log.i(TAG, "session-retry ok source=" + source);
            return new SessionRecovery$Outcome(
                    SessionRecovery.Decision.RETRY, jwt);
        }
        Log.w(TAG, "session-refused source=" + source
                + " action=sign-in keep=1");
        return new SessionRecovery$Outcome(SessionRecovery.Decision.SIGN_IN,
                null);
    }

    public final void signOut(Context context, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Log.i(TAG, "sign-out source=" + source);
        Session.INSTANCE.clear(context);
        RiderProfile.INSTANCE.clear(context);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.SessionRecovery بنفس الترتيب
    public static dev.togo.rider.offlinemap.SessionRecovery clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.SessionRecovery();
    }
}
