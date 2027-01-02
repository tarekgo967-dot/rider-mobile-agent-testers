package dev.togo.rider.source18419;

/**
 * نقل منطق تأجيل/إلغاء 18417 + بطاقة تأكيد القرار 18419 إلى سورس مترجم.
 * القرار فعلي بنفس نظرية خدمة الدعم (trip_support_decide)،
 * والبطاقة في قالبنا الخاص لا AlertDialog أندرويد، وموضحة برقم الأوردر
 * وتفاصيله واسم العميل. «مشكلة أخرى» مطالبة دعم مؤجلة بقرار طارق.
 */
public final class DecideRules {
    private DecideRules() {}

    public static enum Decision { POSTPONE, CANCEL }

    public static final String CUSTODY_TEXT =
        "البضاعة أو المحتويات المرتجعة معي الآن، ولم أسلّمها للمخزن أو الشركة";
    public static final String CONFIRM_FOOTER = "تغيير القرار بعد حفظه من الإدارة فقط.";

    /** بلا سبب كافٍ وبلا تأكيد عهدة مفيش إرسال. */
    public static boolean canReview(String reason, boolean custodyConfirmed) {
        return SupportInstapayRules.reasonValid(reason) && custodyConfirmed;
    }

    /** تاريخ التأجيل اختياري؛ لو موجود لازم YYYY-MM-DD صالح فعليًا. */
    public static boolean postponeDateValid(String date) {
        String d = FoldedCardRules.clean(date);
        if (d.isEmpty()) return true;
        if (!d.matches("\\d{4}-\\d{2}-\\d{2}")) return false;
        int y = Integer.parseInt(d.substring(0, 4));
        int m = Integer.parseInt(d.substring(5, 7));
        int day = Integer.parseInt(d.substring(8, 10));
        if (m < 1 || m > 12 || day < 1) return false;
        int[] dim = {31, isLeap(y) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        return day <= dim[m - 1];
    }
    private static boolean isLeap(int y) {
        return (y % 4 == 0 && y % 100 != 0) || y % 400 == 0;
    }

    /** مرجع الأوردر في البطاقة: فاتورة، ولو فاضية/«null» المرجع ثم المعرف. */
    public static String orderRef(String invoice, String reference, String id) {
        String v = FoldedCardRules.clean(invoice);
        if (!v.isEmpty()) return v;
        v = FoldedCardRules.clean(reference);
        if (!v.isEmpty()) return v;
        return FoldedCardRules.clean(id);
    }

    /**
     * سطور بطاقة «تأكيد قرارك» الخاصة بينا: القرار عن طلب معين بالتفاصيل،
     * وقيم «null» ما تظهرش (شرطة أو تخطي).
     */
    public static String confirmCardText(Decision decision, String invoice, String reference,
                                         String id, String customer, String address,
                                         String dueText, String phone, String reason,
                                         String postponeDate) {
        StringBuilder b = new StringBuilder();
        b.append("القرار: ").append(decision == Decision.POSTPONE ? "تأجيل الطلب" : "إلغاء الطلب");
        line(b, "رقم الأوردر", orderRef(invoice, reference, id));
        line(b, "العميل", customer);
        line(b, "العنوان", address);
        line(b, "المطلوب من العميل", dueText);
        line(b, "رقم العميل", phone);
        line(b, "السبب", reason);
        if (decision == Decision.POSTPONE && !FoldedCardRules.clean(postponeDate).isEmpty()) {
            line(b, "تاريخ التأجيل", postponeDate);
        }
        b.append('\n').append(CONFIRM_FOOTER);
        return b.toString();
    }
    private static void line(StringBuilder b, String label, String value) {
        String v = FoldedCardRules.clean(value);
        b.append('\n').append(label).append(": ").append(v.isEmpty() ? "—" : v);
    }
}
