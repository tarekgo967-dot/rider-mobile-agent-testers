package dev.togo.rider.offlinemap.nav.alert;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18446: نقل SpokenOnce$Companion كاملًا من smali إلى سورس Java
 * مترجم، تكافؤ حرفي: key بنفس الصيغة routeKey|step|band وفحوص
 * Intrinsics. الغلاف في smali بيحتفظ بالكونستركتور الخاص
 * والـsynthetic بـDefaultConstructorMarker بنفس التوقيعين.
 */
public final class SpokenOnce$Companion {
    public SpokenOnce$Companion() {
    }

    public /* synthetic */ SpokenOnce$Companion(
            DefaultConstructorMarker defaultConstructorMarker {
        this();
    }

    public final String key(String routeKey, String step, int band) {
        Intrinsics.checkNotNullParameter(routeKey, "routeKey");
        Intrinsics.checkNotNullParameter(step, "step");
        return routeKey + "|" + step + "|" + band;
    }
}
