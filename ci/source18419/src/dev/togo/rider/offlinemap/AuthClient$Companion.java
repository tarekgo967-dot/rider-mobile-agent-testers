package dev.togo.rider.offlinemap;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18454: نقل AuthClient$Companion من smali إلى سورس Java مترجم
 * (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس نصوص الأخطاء
 * العربية وتحويل الأرقام العربية وتطبيع الهاتف ولواحق الإيميل.
 */
public final class AuthClient$Companion {
    private AuthClient$Companion() {
    }

    public final String arabic(String code, int http) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (StringsKt.contains(code, "INVALID_EMAIL_OR_PASSWORD", true)
                || http == 401) {
            return "رقم الهاتف أو كلمة المرور غير صحيح";
        }
        if (http == 429) {
            return "محاولات كثيرة. انتظر قليلًا ثم أعد المحاولة.";
        }
        if (http == 403) {
            return "لا يمكن الدخول بهذا الحساب. تواصل مع الإدارة.";
        }
        if (http >= 500) {
            return "مشكلة في السيرفر، حاول تاني";
        }
        return "تعذّر تسجيل الدخول. تحقق من الاتصال ثم أعد المحاولة.";
    }

    public final String legacySuffix(String typed) {
        Intrinsics.checkNotNullParameter(typed, "typed");
        ArrayList chars = new ArrayList(typed.length());
        for (int i = 0; i < typed.length(); i++) {
            char c = typed.charAt(i);
            if (1632 <= c && c < 1642) {
                c = (char) (c - 1584);
            }
            chars.add(Character.valueOf(c));
        }
        return CollectionsKt.joinToString$default(chars, "", null, null, 0,
                null, null, 62, null) + "@togo";
    }

    public final String normPhone(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList chars = new ArrayList(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (1632 <= c && c < 1642) {
                c = (char) (c - 1584);
            }
            chars.add(Character.valueOf(c));
        }
        ArrayList digits = new ArrayList();
        for (Object obj : chars) {
            if (Character.isDigit(((Character) obj).charValue())) {
                digits.add(obj);
            }
        }
        String joined = CollectionsKt.joinToString$default(digits, "", null,
                null, 0, null, null, 62, null);
        if (StringsKt.startsWith$default(joined, "0020", false, 2, null)) {
            String rest = joined.substring(4);
            Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
            return "0" + rest;
        }
        if (!StringsKt.startsWith$default(joined, "20", false, 2, null)
                || joined.length() < 12) {
            return (joined.length() == 10
                    && StringsKt.startsWith$default(joined, "1", false, 2,
                            null)) ? "0" + joined : joined;
        }
        String rest = joined.substring(2);
        Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
        return "0" + rest;
    }

    public final String phoneEmail(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return phone + "@togo-app.com";
    }

    public AuthClient$Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
        this();
    }
}
