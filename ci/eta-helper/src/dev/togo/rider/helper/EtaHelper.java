package dev.togo.rider.helper;

/**
 * EtaHelper — أول وحدة مترجمة (classes3.dex) بدل ترقيع smali.
 * لا تستورد أي كلاس من التطبيق ولا من Android: مدخل String ومخرج String فقط،
 * فلا stubs ولا مراجع داخلية يمكن أن تنكسر.
 *
 * العقد:
 *  - eta == null أو فارغ/مسافات أو النص الحرفي "null"  ->  "—"
 *    (حالة «مفيش مسار/legs لسه» التي كانت تسبب NPE في
 *     HomeOverlay.showNextStop parameter eta، صفوف client_diag 60–67)
 *  - غير ذلك: النص كما هو بعد trim، بسقف طول 32 حرفًا حمايةً للتخطيط.
 */
public final class EtaHelper {

    private EtaHelper() {
    }

    public static String sanitize(String eta) {
        if (eta == null) {
            return "\u2014";
        }
        String t = eta.trim();
        if (t.length() == 0 || "null".equalsIgnoreCase(t)) {
            return "\u2014";
        }
        if (t.length() > 32) {
            t = t.substring(0, 32);
        }
        return t;
    }
}
