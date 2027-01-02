import dev.togo.rider.source18419.dev.togo.rider.offlinemap.AboutPage;
import dev.togo.rider.source18419.AssignmentsView;

public class Units18429Test {
    static int n = 0;
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // shortRef: نفس فروع smali
        ok(AssignmentsView.shortRef(null, "x") == null, "shortRef null");
        ok("INV-1".equals(AssignmentsView.shortRef("-", "INV-1")), "shortRef dash fallback");
        ok(AssignmentsView.shortRef("-", null) == null, "shortRef dash no fallback");
        ok(AssignmentsView.shortRef("\u2014", "null") == null, "shortRef emdash null fallback");
        ok("ABC".equals(AssignmentsView.shortRef("ABC", "INV-1")), "shortRef short kept");
        ok("INV-9".equals(AssignmentsView.shortRef(
            "123456789012345678901", "INV-9")), "shortRef long fallback");
        ok("12345678".equals(AssignmentsView.shortRef(
            "123456789012345678901", null)), "shortRef long truncated");
        ok(AssignmentsView.part498(null, "x") == null, "part498 null row");
        // توقيعات AssignmentsView
        ok(AssignmentsView.class.getMethod("parseDetailed",
            org.json.JSONArray.class).getReturnType()
            == dev.togo.rider.offlinemap.Assignments.Result.class,
            "parseDetailed JSONArray signature");
        ok(AssignmentsView.class.getMethod("parseDetailed",
            org.json.JSONObject.class).getReturnType()
            == dev.togo.rider.offlinemap.Assignments.Result.class,
            "parseDetailed JSONObject signature");
        ok(AssignmentsView.class.getMethod("parseAdmin",
            org.json.JSONObject.class).getReturnType() == java.util.List.class,
            "parseAdmin signature");
        ok(AssignmentsView.class.getMethod("stateOf",
            org.json.JSONObject.class).getReturnType() == org.json.JSONObject.class,
            "stateOf signature");
        // AboutView: وريث FrameLayout وبنفس واجهة AboutPage العامة
        ok(dev.togo.rider.offlinemap.AboutPage.class.getSuperclass() == android.widget.FrameLayout.class,
            "AboutView superclass");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getConstructor(android.content.Context.class) != null,
            "AboutView constructor");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("open") != null, "open");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("close") != null, "close");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("isPageOpen").getReturnType() == boolean.class,
            "isPageOpen");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("setVersion", String.class) != null, "setVersion");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("setUpdateStatus", String.class) != null,
            "setUpdateStatus");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("setOnClose",
            kotlin.jvm.functions.Function0.class) != null, "setOnClose");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("setOnCheckUpdate",
            kotlin.jvm.functions.Function0.class) != null, "setOnCheckUpdate");
        ok(dev.togo.rider.offlinemap.AboutPage.class.getMethod("setOnStartTour",
            kotlin.jvm.functions.Function0.class) != null, "setOnStartTour");
        System.out.println("Units18429Test OK cases=" + n);
    }
}
