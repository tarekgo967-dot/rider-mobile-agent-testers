import dev.togo.rider.source18419.PartialView;
import dev.togo.rider.source18419.SmallUnitsView;

import org.json.JSONObject;

public class PartialSmallTest {
    static int n = 0;
    static void eq(Object a, Object b, String name) {
        n++; if (a == null ? b != null : !a.equals(b))
            throw new AssertionError(name + ": " + a + " != " + b);
    }
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // Partial102 parseMinor/money/plain كما في smali
        eq(PartialView.parseMinor("180"), 18000L, "parse 180");
        eq(PartialView.parseMinor("180.5"), 18050L, "parse 180.5");
        eq(PartialView.parseMinor("180.55"), 18055L, "parse 180.55");
        eq(PartialView.parseMinor(" 12.30 "), 1230L, "parse trim");
        eq(PartialView.parseMinor("180.555"), -1L, "parse 3 decimals reject");
        eq(PartialView.parseMinor("-5"), -1L, "parse negative reject");
        eq(PartialView.parseMinor(""), -1L, "parse empty reject");
        eq(PartialView.parseMinor(null), -1L, "parse null reject");
        eq(PartialView.parseMinor("abc"), -1L, "parse text reject");
        eq(PartialView.money(18000), "180.00 ج.م", "money 180");
        eq(PartialView.money(18050), "180.50 ج.م", "money 180.50");
        eq(PartialView.money(5), "0.05 ج.م", "money 5 minor");
        eq(PartialView.plain(-150), "-1.50", "plain negative");
        eq(PartialView.textOf(null), "", "textOf null");

        // Home104 clean/wrap
        eq(SmallUnitsView.homeClean(null), null, "clean null");
        eq(SmallUnitsView.homeClean(""), null, "clean empty");
        eq(SmallUnitsView.homeClean("null"), null, "clean null text");
        eq(SmallUnitsView.homeClean("NULL"), "NULL", "clean case sensitive");
        eq(SmallUnitsView.homeClean(" x "), " x ", "clean no trim");
        ok(SmallUnitsView.class.getMethod("homeWrap", JSONObject.class)
            .getReturnType() == JSONObject.class, "wrap signature");

        System.out.println("PartialSmallTest OK cases=" + n);
    }
}
