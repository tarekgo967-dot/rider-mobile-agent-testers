import dev.togo.rider.source18419.LoginView;
import dev.togo.rider.source18419.SpeedModelView;

import java.lang.reflect.Method;
import java.util.Arrays;

import org.json.JSONArray;
import org.json.JSONObject;

public class Units18430Test {
    static int n = 0;
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // SpeedModelView: نفس فروع smali
        ok(Double.isNaN(SpeedModelView.effSec(Double.NaN)), "effSec NaN");
        ok(Double.isNaN(SpeedModelView.effSec(-1)), "effSec negative");
        ok(SpeedModelView.effSec(55) == 10.0, "effSec default 5.5");
        ok(SpeedModelView.effSec(0) == 0.0, "effSec zero");
        SpeedModelView.applyState(null);
        ok(true, "applyState null no crash");
        Method cellKey = SpeedModelView.class.getDeclaredMethod(
            "cellKey", double.class, double.class);
        cellKey.setAccessible(true);
        ok("2997_3094".equals(cellKey.invoke(null, 29.9773, 30.9498)),
            "cellKey floor");
        ok("-1_-1".equals(cellKey.invoke(null, -0.001, -0.001)),
            "cellKey negative floor");
        Method learnedV = SpeedModelView.class.getDeclaredMethod(
            "learnedV", double.class, double.class, double.class);
        learnedV.setAccessible(true);
        ok((Double) learnedV.invoke(null, 10.0, 1320.0, 240.0) == 5.5,
            "learnedV phone");
        ok(Double.isNaN((Double) learnedV.invoke(null, 9.0, 1320.0, 240.0)),
            "learnedV phone n gate");
        ok(Double.isNaN((Double) learnedV.invoke(null, 10.0, 1320.0, 239.0)),
            "learnedV phone m gate");
        Method fleetFrom = SpeedModelView.class.getDeclaredMethod(
            "fleetFrom", JSONObject.class);
        fleetFrom.setAccessible(true);
        ok(Double.isNaN((Double) fleetFrom.invoke(null, (Object) null)),
            "fleetFrom null");
        // road cache
        ok(Double.isNaN(SpeedModelView.roadMeters(null)), "roadMeters null");
        ok(Double.isNaN(SpeedModelView.roadMeters("missing")),
            "roadMeters missing");
        SpeedModelView.setRoadMetersByPin(123.0, 30.0, 31.0);
        ok(SpeedModelView.roadMetersByPin(30.0, 31.0) == 123.0,
            "roadMetersByPin hit");
        ok(SpeedModelView.roadMeters("pin:30.0,31.0") == 123.0,
            "roadMeters pin key");
        ok(Double.isNaN(SpeedModelView.roadMetersByPin(30.1, 31.0)),
            "roadMetersByPin miss");
        SpeedModelView.setRoadMeters("neg", -5, 0, 0);
        ok(Double.isNaN(SpeedModelView.roadMeters("neg")),
            "setRoadMeters negative ignored");
        SpeedModelView.setRoadMeters(null, 5, 0, 0);
        SpeedModelView.setRoadProgress(40, System.currentTimeMillis());
        SpeedModelView.setRoadProgress(-1, 0);
        SpeedModelView.setRoadRemaining(500);
        SpeedModelView.setRoadRemaining(480);
        SpeedModelView.setRoadRemaining(Double.NaN);
        ok(true, "road progress branches");
        // matrix بلا بناء org.json (stub أندرويد في CI)
        ok(Double.isNaN(SpeedModelView.roadBetween(1, 2, 3, 4)),
            "roadBetween no matrix");
        SpeedModelView.setMatrix(null, null);
        ok(SpeedModelView.class.getMethod("applyState", JSONObject.class)
            != null, "applyState signature");
        SpeedModelView.feedFix(29.9773, 30.9498, 5f, 3f, 100000L);
        SpeedModelView.feedFix(29.9783, 30.9508, 5f, 3f, 102000L);
        SpeedModelView.feedFix(Double.NaN, 30.0, 5f, 3f, 103000L);
        ok(true, "feedFix branches");
        // توقيعات SpeedModelView العامة زي SpeedModel
        ok(SpeedModelView.class.getMethod("effSec", double.class)
            .getReturnType() == double.class, "effSec signature");
        ok(SpeedModelView.class.getMethod("feedFix", double.class,
            double.class, float.class, float.class, long.class) != null,
            "feedFix signature");
        ok(SpeedModelView.class.getMethod("init", android.content.Context.class,
            String.class) != null, "init signature");
        ok(SpeedModelView.class.getMethod("setMatrix", java.util.List.class,
            JSONArray.class) != null, "setMatrix signature");
        // LoginView: وريث FrameLayout وبنفس واجهة LoginPage العامة
        ok(LoginView.class.getSuperclass() == android.widget.FrameLayout.class,
            "LoginView superclass");
        ok(LoginView.class.getConstructor(android.content.Context.class) != null,
            "LoginView constructor");
        ok(LoginView.class.getMethod("open") != null, "open");
        ok(LoginView.class.getMethod("clearPassword") != null, "clearPassword");
        ok(LoginView.class.getMethod("render", String.class, String.class,
            String.class) != null, "render");
        ok(LoginView.class.getMethod("setInsets", int.class, int.class) != null,
            "setInsets");
        ok(LoginView.class.getMethod("setRevealed", boolean.class) != null,
            "setRevealed");
        ok(LoginView.class.getMethod("setOnLogin",
            kotlin.jvm.functions.Function2.class) != null, "setOnLogin");
        ok(LoginView.class.getMethod("getOnLogin").getReturnType()
            == kotlin.jvm.functions.Function2.class, "getOnLogin");
        System.out.println("Units18430Test OK cases=" + n);
    }
}
