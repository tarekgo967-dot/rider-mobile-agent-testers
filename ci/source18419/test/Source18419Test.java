import dev.togo.rider.helper.EtaHelper;
import dev.togo.rider.source18419.DecideRules;
import dev.togo.rider.source18419.FoldedCardRules;
import dev.togo.rider.source18419.SupportInstapayRules;

public class Source18419Test {
    static int n = 0;
    static void eq(Object a, Object b, String name) {
        n++; if (a == null ? b != null : !a.equals(b))
            throw new AssertionError(name + ": " + a + " != " + b);
    }
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) {
        // EtaHelper (مرحلة 1)
        eq(EtaHelper.sanitize(null), "—", "eta null");
        eq(EtaHelper.sanitize(" null "), "—", "eta null text");
        eq(EtaHelper.sanitize("7 دقائق"), "7 دقائق", "eta ok");

        // المطوية 18395-18398
        ok(FoldedCardRules.INVOICE_WEIGHT > FoldedCardRules.PAYMENT_WEIGHT, "invoice wider");
        eq(FoldedCardRules.paymentTitle(), "الدفع", "payment title");
        ok(FoldedCardRules.factTextSp("TEST-18395-3") == 10.5f, "invoice font");
        ok(FoldedCardRules.factTextSp("مدفوع مسبقًا") == 12f, "payment font");
        ok(FoldedCardRules.factTextSp("123456789012345678") == 9f, "long font no clip");
        eq(FoldedCardRules.detHeight(920, 400), 400, "det wrap");
        eq(FoldedCardRules.detHeight(920, 2000), 920, "det cap");

        // ملاحظة الإدارة 18410
        eq(FoldedCardRules.clean("null"), "", "clean null");
        eq(FoldedCardRules.noteOrDefault("null"), FoldedCardRules.DEFAULT_NOTE, "default note");
        eq(FoldedCardRules.noteOrDefault("تليفون بديل: 01000000000"),
           "تليفون بديل: 01000000000", "admin note");

        // الدعم وإنستاباي 18402/18410/18414
        ok(SupportInstapayRules.PREVIEW_ADJUST_VIEW_BOUNDS, "adjust bounds");
        eq(SupportInstapayRules.PREVIEW_MAX_HEIGHT_DP, 170, "preview 170");
        ok(!SupportInstapayRules.instapaySendEnabled(false), "send disabled no image");
        ok(SupportInstapayRules.instapaySendEnabled(true), "send enabled image");
        ok(!SupportInstapayRules.reasonValid("abc"), "reason short");
        ok(SupportInstapayRules.reasonValid("سبب كافٍ"), "reason ok");
        eq(SupportInstapayRules.accountName(""),
           "حساب بنكي باسم طارق عبد الجليل", "account fallback");
        eq(SupportInstapayRules.accountName("null"),
           "حساب بنكي باسم طارق عبد الجليل", "account null fallback");

        // تأجيل/إلغاء 18417 + بطاقة التأكيد 18419
        ok(!DecideRules.canReview("سبب كافٍ", false), "custody required");
        ok(DecideRules.canReview("سبب كافٍ", true), "can review");
        ok(DecideRules.postponeDateValid(""), "date optional");
        ok(DecideRules.postponeDateValid("2027-01-03"), "date ok");
        ok(!DecideRules.postponeDateValid("03-01-2027"), "date format");
        ok(!DecideRules.postponeDateValid("2027-02-30"), "date impossible");
        eq(DecideRules.orderRef("null", "REF-1", "9"), "REF-1", "ref fallback");
        String card = DecideRules.confirmCardText(DecideRules.Decision.POSTPONE,
            "TEST-GUARD-D009", null, "9", "عميل تجربة", "أكتوبر", "0 ج.م",
            "01000000000", "العميل طلب التأجيل", "2027-01-03");
        ok(card.contains("تأجيل الطلب") && card.contains("TEST-GUARD-D009")
           && card.contains("عميل تجربة") && card.contains("2027-01-03")
           && !card.contains("null"), "confirm card postpone");
        String cancel = DecideRules.confirmCardText(DecideRules.Decision.CANCEL,
            "TEST-GUARD-D008", null, "8", "عميل تجربة", null, "0 ج.م",
            null, "العميل ألغى الطلب", "2027-01-03");
        ok(cancel.contains("إلغاء الطلب") && !cancel.contains("تاريخ التأجيل")
           && !cancel.contains("null"), "confirm card cancel");

        System.out.println("Source18419Test OK cases=" + n);
    }
}
