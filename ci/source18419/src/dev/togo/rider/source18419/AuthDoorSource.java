package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.AuthDoor;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18454: نقل AuthDoor (object) من smali إلى سورس Java مترجم
 * (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس نصي الشريط
 * وقرار onExpired؛ Step enum سورس بنفس الاسم الكامل وترتيب
 * clinit في classes5.dex، وINSTANCE وclinit في الغلاف.
 */
public class AuthDoorSource {
    public static final String STRIP_ACTION = "تسجيل الدخول";
    public static final String STRIP_TEXT =
            "انتهت الجلسة. يرجى تسجيل الدخول من جديد. بياناتك المحلية محفوظة.";

    protected AuthDoorSource() {
    }

    public final AuthDoor.Step onExpired(String reason, boolean alreadyShown) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Intrinsics.areEqual(reason, "AUTH_REQUIRED")
                && !Intrinsics.areEqual(reason, "SIGNED_OUT")) {
            return AuthDoor.Step.IGNORE;
        }
        if (alreadyShown) {
            return AuthDoor.Step.IGNORE;
        }
        return Intrinsics.areEqual(reason, "SIGNED_OUT")
                ? AuthDoor.Step.OPEN_DOOR : AuthDoor.Step.STAY_WITH_STRIP;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.AuthDoor بنفس الترتيب
    public static dev.togo.rider.offlinemap.AuthDoor clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.AuthDoor();
    }
}
