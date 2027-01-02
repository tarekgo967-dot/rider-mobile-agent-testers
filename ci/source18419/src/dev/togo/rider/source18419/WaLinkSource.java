package dev.togo.rider.source18419;

import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/**
 * 18454: نقل WaLink (object) من smali إلى سورس Java مترجم؛
 * message فشل jadx في إعادة بنائها فأُعيدت من dump الخاص به
 * متقاطعًا مع smali tree153 بنفس النص الحرفي وقاعدة الاسم
 * الاحتياطي، وwaNum/waUrl بنفس التطبيع والترميز؛ INSTANCE
 * وclinit في الغلاف.
 */
public class WaLinkSource {
    protected WaLinkSource() {
    }

    public final String waNum(String phone) {
        if (phone == null) {
            phone = "";
        }
        String cleaned = new Regex("[^\\d+]").replace(phone, "");
        if (cleaned.length() == 0) {
            return null;
        }
        if (StringsKt.startsWith$default(cleaned, "+", false, 2, null)) {
            String rest = cleaned.substring(1);
            Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
            return rest;
        }
        if (StringsKt.startsWith$default(cleaned, "00", false, 2, null)) {
            String rest = cleaned.substring(2);
            Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
            return rest;
        }
        if (!StringsKt.startsWith$default(cleaned, "0", false, 2, null)) {
            return cleaned;
        }
        String rest = cleaned.substring(1);
        Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
        return "20" + rest;
    }

    public final String message(String riderName) {
        String name = riderName != null
                ? StringsKt.trim(riderName).toString() : null;
        if (name != null && StringsKt.isBlank(name)) {
            name = null;
        }
        if (name == null) {
            name = "مندوب التوصيل";
        }
        return "السلام عليكم ورحمة الله وبركاته.\nمع حضرتك " + name
                + " من ToGo.\n\nهل يمكنك إرسال موقع الاستلام على واتساب ليصلك الطلب بسهولة؟\nاضغط على «مشاركة الموقع» وأرسله هنا.\n\nشكرًا لك.";
    }

    public final String waUrl(String phone, String riderName) {
        String num = waNum(phone);
        if (num == null) {
            return null;
        }
        String encoded;
        try {
            encoded = URLEncoder.encode(message(riderName), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "https://wa.me/" + num + "?text=" + encoded;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.WaLink بنفس الترتيب
    public static dev.togo.rider.offlinemap.WaLink clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.WaLink();
    }
}
