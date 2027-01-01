package dev.togo.rider.source18419;

/**
 * نقل منطق المطوية 18395-18398 + ملاحظة الإدارة 18410 من ترقيع smali
 * إلى سورس مترجم. قواعد نقية بلا Android وبلا كلاسات التطبيق:
 * أي واجهة مستقبلية في السورس الجديد تستهلكها، ولا يُصلح هذا المنطق
 * في smali بعد نقله (اتجاه واحد).
 */
public final class FoldedCardRules {
    private FoldedCardRules() {}

    // 18395: كارت واحد — خانة قبل التسليم على قد محتواها، قص الجسم 92%،
    // حشوة سفلية 16dp (مسافة أمان) بدل 131dp.
    public static final int NOTE_HEIGHT_WRAP_CONTENT = -2;
    public static final float DET_CAP_FRACTION = 0.92f;
    public static final int BOTTOM_PADDING_DP = 16;
    public static final int NOTE_PADDING_DP = 10; // 18396: 14 -> 10

    // 18398: صف واحد، الفاتورة أعرض من الدعم إجباريًا، ارتفاع واحد.
    public static final float INVOICE_WEIGHT = 1.3f;
    public static final float PAYMENT_WEIGHT = 1.0f;
    public static final int CHIP_WIDTH_DP = 44;      // مشاركة ودعم
    public static final int CHIP_ICON_DP = 20;
    public static final int FACT_PADDING_DP = 5;     // 18397: 8 -> 5

    /** 18398: عنوان خانة الدفع «الدفع» دايمًا، النقدي/المسبق في القيمة. */
    public static String paymentTitle() { return "الدفع"; }

    /**
     * خط قيمة الخانة حسب الطول بلا autosize (18397 سبب القص، 18398 المقاسات).
     * لا قص ولا نزول صف تاني مهما طال رقم الفاتورة.
     */
    public static float factTextSp(String value) {
        int n = value == null ? 0 : value.trim().length();
        if (n <= 8) return 14.5f;
        if (n <= 10) return 13f;
        if (n <= 12) return 12f;
        if (n <= 15) return 10.5f;
        return 9f;
    }

    /** سقف جسم المطوية: أقصى لا ارتفاع مفروض (18396 min(cap, wrap)). */
    public static int detHeight(int capPx, int wrapPx) {
        return Math.min(capPx, Math.max(0, wrapPx));
    }

    /**
     * 18410: JSONObject.optString يرجع النص الحرفي "null" فيعدي فحص الفراغ.
     * أي قيمة null/فاضية/«null» تبقى فاضية، فتظهر خانة قبل التسليم الافتراضية.
     */
    public static String clean(String v) {
        if (v == null) return "";
        String t = v.trim();
        return t.equalsIgnoreCase("null") ? "" : t;
    }

    public static final String DEFAULT_NOTE =
        "طابق الطلب مع الفاتورة\nعدّ النقدية قبل تأكيد التسليم\nاتصل بالعميل عند الوصول";

    /** ملاحظة الإدارة لو موجودة، وإلا الافتراضية — بلا سطر «null» أبدًا. */
    public static String noteOrDefault(String adminNote) {
        String n = clean(adminNote);
        return n.isEmpty() ? DEFAULT_NOTE : n;
    }
}
