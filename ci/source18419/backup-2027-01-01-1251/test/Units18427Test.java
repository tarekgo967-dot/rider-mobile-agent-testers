import dev.togo.rider.source18419.Home103View;
import dev.togo.rider.source18419.SmallUnits18427View;

public class Units18427Test {
    static int n = 0;
    static void eq(Object a, Object b, String name) {
        n++; if (a == null ? b != null : !a.equals(b))
            throw new AssertionError(name + ": " + a + " != " + b);
    }

    public static void main(String[] args) {
        eq(Home103View.moneyFmt("180"), "180 ج.م", "moneyFmt int");
        eq(Home103View.moneyFmt("180.5"), "180.5 ج.م", "moneyFmt decimal");
        eq(Home103View.moneyFmt("1234.5678"), "1,234.568 ج.م", "moneyFmt grouping");
        eq(Home103View.moneyFmt("abc"), "abc ج.م", "moneyFmt invalid");
        eq(Home103View.noopCtx(null), null, "noopCtx null");
        eq(SmallUnits18427View.numText(29.977300), "29.9773", "numText trim");
        eq(SmallUnits18427View.numText(30.0), "30", "numText whole");
        eq(SmallUnits18427View.numText(0.5), "0.5", "numText half");
        eq(SmallUnits18427View.iso(0), "1970-01-01T00:00:00.000Z", "iso epoch");
        System.out.println("Units18427Test OK cases=" + n);
    }
}
