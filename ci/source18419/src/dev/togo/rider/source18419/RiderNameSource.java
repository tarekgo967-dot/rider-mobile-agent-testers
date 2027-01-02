package dev.togo.rider.source18419;

import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18454: نقل RiderName (object) من smali إلى سورس Java مترجم
 * (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس مجموعة
 * NOT_A_NAME وFALLBACK وسلسلة resolve وresolve$default بنفس
 * التوقيع والحرف الأول؛ INSTANCE وclinit في الغلاف.
 */
public class RiderNameSource {
    public static final String FALLBACK = "ToGo";
    private static final Set NOT_A_NAME = SetsKt.setOf(new String[]{
            "null", "undefined", "none", "nil", "nan", "-", "--", "n/a"});

    protected RiderNameSource() {
    }

    public final String clean(String value) {
        String trimmed = value != null
                ? StringsKt.trim(value).toString() : null;
        if (trimmed == null) {
            trimmed = "";
        }
        if (trimmed.length() == 0) {
            return null;
        }
        String lower = trimmed.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (NOT_A_NAME.contains(lower)) {
            return null;
        }
        return trimmed;
    }

    public static String resolve$default(
            dev.togo.rider.offlinemap.RiderName self, String sessionName,
            String stateName, String phone, String fallback, int mask,
            Object marker) {
        if ((mask & 8) != 0) {
            fallback = "ToGo";
        }
        return self.resolve(sessionName, stateName, phone, fallback);
    }

    public final String resolve(String sessionName, String stateName,
            String phone, String fallback) {
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        String clean = clean(sessionName);
        if (clean != null) {
            return clean;
        }
        String clean2 = clean(stateName);
        if (clean2 != null) {
            return clean2;
        }
        String clean3 = clean(phone);
        if (clean3 != null) {
            return clean3;
        }
        String clean4 = clean(fallback);
        return clean4 == null ? "ToGo" : clean4;
    }

    public final String initial(String name) {
        String clean = clean(name);
        if (clean == null) {
            return "";
        }
        Character found = null;
        for (int i = 0; i < clean.length(); i++) {
            char c = clean.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                found = Character.valueOf(c);
                break;
            }
        }
        if (found == null) {
            return "";
        }
        String value = String.valueOf(found.charValue());
        Intrinsics.checkNotNull(value,
                "null cannot be cast to non-null type java.lang.String");
        String upper = value.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upper, "toUpperCase(...)");
        return upper;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RiderName بنفس الترتيب
    public static dev.togo.rider.offlinemap.RiderName clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.RiderName();
    }
}
