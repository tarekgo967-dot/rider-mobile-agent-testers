package dev.togo.rider.source18419;

/**
 * نقل منطق الدعم وإنستاباي 18402/18410/18412/18414 إلى سورس مترجم.
 * بطاقة الدعم زي ما هي بألوانها الأصلية (اعتراض طارق 18414)؛
 * صفحة إنستاباي بس بشكل إنستاباي طبق صورة التصميم المعتمدة، بلا QR.
 */
public final class SupportInstapayRules {
    private SupportInstapayRules() {}

    // 18402: معاينة صورة التحويل محدودة 170dp وadjustViewBounds إجباري،
    // من غيره أندرويد بيتجاهل maxHeight فالإرسال يخرج بره الشاشة.
    public static final int PREVIEW_MAX_HEIGHT_DP = 170;
    public static final boolean PREVIEW_ADJUST_VIEW_BOUNDS = true;

    // ألوان إنستاباي (18412/18414): بنفسجي واحد والباقي أبيض/رمادي/لافندر.
    public static final int INSTAPAY_PURPLE = 0xFF5E2590;
    public static final int INSTAPAY_LAVENDER = 0xFFF3EEFA;
    public static final int ACCOUNT_NUMBER_SP = 20;
    public static final String ACCOUNT_NAME_FALLBACK = "حساب بنكي باسم طارق عبد الجليل";

    /** اسم الحساب من السيرفر، ولو فاضي/«null» الاحتياطي المعتمد. */
    public static String accountName(String fromServer) {
        String n = FoldedCardRules.clean(fromServer);
        return n.isEmpty() ? ACCOUNT_NAME_FALLBACK : n;
    }

    /** الصورة إجبارية: إرسال إنستاباي معطل قبل تحميل/تصوير الصورة. */
    public static boolean instapaySendEnabled(boolean imageLoaded) {
        return imageLoaded;
    }

    /** سبب التأجيل/الإلغاء/مشكلة أخرى: خمسة أحرف على الأقل. */
    public static final int REASON_MIN_CHARS = 5;
    public static boolean reasonValid(String reason) {
        return FoldedCardRules.clean(reason).length() >= REASON_MIN_CHARS;
    }

    /**
     * 18410: تحميل من التليفون بـopenFileDescriptor + decodeFileDescriptor،
     * لا BitmapFactory.decodeStream (NoSuchMethodError كان بيتلع في catch صامت).
     */
    public static final String GALLERY_DECODE_METHOD = "decodeFileDescriptor";
}
