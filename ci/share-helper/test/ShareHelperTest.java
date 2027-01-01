import dev.togo.rider.helper.ShareHelper;
import java.util.Arrays;

public class ShareHelperTest {
    static int n;
    static void eq(Object a, Object b) {
        n++;
        if (a == null ? b != null : !a.equals(b)) throw new AssertionError(a + " != " + b);
    }
    static void fails(Runnable r, String msg) {
        n++;
        try { r.run(); } catch (IllegalStateException e) {
            if (!msg.equals(e.getMessage())) throw new AssertionError(e.getMessage());
            return;
        }
        throw new AssertionError("expected failure " + msg);
    }
    public static void main(String[] args) {
        eq(ShareHelper.phoneNumber("01000000000"), "201000000000");
        eq(ShareHelper.phoneNumber("+20 100-000-0000"), "201000000000");
        eq(ShareHelper.phoneNumber("00201000000000"), "201000000000");
        eq(ShareHelper.phoneNumber("123"), null);
        eq(ShareHelper.phoneNumber(""), null);
        eq(ShareHelper.phoneNumber(null), null);
        eq(Arrays.toString(ShareHelper.amounts("10000", "5000", "0", "0", "15000")), "[10000, 5000, 15000, 0]");
        eq(Arrays.toString(ShareHelper.amounts("10000", "5000", "10000", "5000", "0")), "[0, 0, 0, 15000]");
        eq(Arrays.toString(ShareHelper.amounts("10000", "5000", "4000", "1000", "10000")), "[6000, 4000, 10000, 5000]");
        fails(new Runnable() { public void run() { ShareHelper.amounts("10000", "5000", "0", "0", "14999"); } },
            "تفاصيل المبلغ لا تطابق المطلوب الحالي. راجع الإدارة.");
        fails(new Runnable() { public void run() { ShareHelper.amounts("x", "0", "0", "0", "0"); } }, "المبلغ غير متحقق");
        fails(new Runnable() { public void run() { ShareHelper.amounts(null, "0", "0", "0", "0"); } }, "المبلغ غير متحقق");
        fails(new Runnable() { public void run() { ShareHelper.amounts("100", "0", "200", "0", "0"); } },
            "تفاصيل المبلغ لا تطابق المطلوب الحالي. راجع الإدارة.");
        eq(ShareHelper.whatsappJid("201000000000"), "201000000000@s.whatsapp.net");
        eq(ShareHelper.whatsappPackage(true, true), "com.whatsapp");
        eq(ShareHelper.whatsappPackage(false, true), "com.whatsapp.w4b");
        eq(ShareHelper.whatsappPackage(false, false), null);
        System.out.println("ShareHelperTest OK " + n + " cases");
    }
}
