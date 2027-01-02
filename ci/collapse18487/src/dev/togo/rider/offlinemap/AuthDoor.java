package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class AuthDoor {

    public static final String STRIP_ACTION = "تسجيل الدخول";
    public static final String STRIP_TEXT =
            "انتهت الجلسة. يرجى تسجيل الدخول من جديد. بياناتك المحلية محفوظة.";

    public AuthDoor() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.AuthDoor INSTANCE = new dev.togo.rider.offlinemap.AuthDoor();
        public static enum Step {
            IGNORE, OPEN_DOOR, STAY_WITH_STRIP;
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
}
