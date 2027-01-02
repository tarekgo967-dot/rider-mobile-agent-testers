import dev.togo.rider.source18419.dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.SpeedModel;

import java.lang.reflect.Method;
import java.util.Arrays;

import org.json.JSONArray;
import org.json.JSONObject;

public class Units18430Test {
    static int n = 0;
    static void ok(boolean c, String name) { n++; if (!c) throw new AssertionError(name); }

    public static void main(String[] args) throws Exception {
        // SpeedModelView: نفس فروع smali
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.effSec(Double.NaN)), "effSec NaN");
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.effSec(-1)), "effSec negative");
        ok(dev.togo.rider.offlinemap.SpeedModel.effSec(55) == 10.0, "effSec default 5.5");
        ok(dev.togo.rider.offlinemap.SpeedModel.effSec(0) == 0.0, "effSec zero");
        dev.togo.rider.offlinemap.SpeedModel.applyState(null);
        ok(true, "applyState null no crash");
        Method cellKey = dev.togo.rider.offlinemap.SpeedModel.class.getDeclaredMethod(
            "cellKey", double.class, double.class);
        cellKey.setAccessible(true);
        ok("2997_3094".equals(cellKey.invoke(null, 29.9773, 30.9498)),
            "cellKey floor");
        ok("-1_-1".equals(cellKey.invoke(null, -0.001, -0.001)),
            "cellKey negative floor");
        Method learnedV = dev.togo.rider.offlinemap.SpeedModel.class.getDeclaredMethod(
            "learnedV", double.class, double.class, double.class);
        learnedV.setAccessible(true);
        ok((Double) learnedV.invoke(null, 10.0, 1320.0, 240.0) == 5.5,
            "learnedV phone");
        ok(Double.isNaN((Double) learnedV.invoke(null, 9.0, 1320.0, 240.0)),
            "learnedV phone n gate");
        ok(Double.isNaN((Double) learnedV.invoke(null, 10.0, 1320.0, 239.0)),
            "learnedV phone m gate");
        Method fleetFrom = dev.togo.rider.offlinemap.SpeedModel.class.getDeclaredMethod(
            "fleetFrom", JSONObject.class);
        fleetFrom.setAccessible(true);
        ok(Double.isNaN((Double) fleetFrom.invoke(null, (Object) null)),
            "fleetFrom null");
        // road cache
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.roadMeters(null)), "roadMeters null");
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.roadMeters("missing")),
            "roadMeters missing");
        dev.togo.rider.offlinemap.SpeedModel.setRoadMetersByPin(123.0, 30.0, 31.0);
        ok(dev.togo.rider.offlinemap.SpeedModel.roadMetersByPin(30.0, 31.0) == 123.0,
            "roadMetersByPin hit");
        ok(dev.togo.rider.offlinemap.SpeedModel.roadMeters("pin:30.0,31.0") == 123.0,
            "roadMeters pin key");
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.roadMetersByPin(30.1, 31.0)),
            "roadMetersByPin miss");
        dev.togo.rider.offlinemap.SpeedModel.setRoadMeters("neg", -5, 0, 0);
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.roadMeters("neg")),
            "setRoadMeters negative ignored");
        dev.togo.rider.offlinemap.SpeedModel.setRoadMeters(null, 5, 0, 0);
        dev.togo.rider.offlinemap.SpeedModel.setRoadProgress(40, System.currentTimeMillis());
        dev.togo.rider.offlinemap.SpeedModel.setRoadProgress(-1, 0);
        dev.togo.rider.offlinemap.SpeedModel.setRoadRemaining(500);
        dev.togo.rider.offlinemap.SpeedModel.setRoadRemaining(480);
        dev.togo.rider.offlinemap.SpeedModel.setRoadRemaining(Double.NaN);
        ok(true, "road progress branches");
        // matrix بلا بناء org.json (stub أندرويد في CI)
        ok(Double.isNaN(dev.togo.rider.offlinemap.SpeedModel.roadBetween(1, 2, 3, 4)),
            "roadBetween no matrix");
        dev.togo.rider.offlinemap.SpeedModel.setMatrix(null, null);
        ok(dev.togo.rider.offlinemap.SpeedModel.class.getMethod("applyState", JSONObject.class)
            != null, "applyState signature");
        dev.togo.rider.offlinemap.SpeedModel.feedFix(29.9773, 30.9498, 5f, 3f, 100000L);
        dev.togo.rider.offlinemap.SpeedModel.feedFix(29.9783, 30.9508, 5f, 3f, 102000L);
        dev.togo.rider.offlinemap.SpeedModel.feedFix(Double.NaN, 30.0, 5f, 3f, 103000L);
        ok(true, "feedFix branches");
        // توقيعات SpeedModelView العامة زي SpeedModel
        ok(dev.togo.rider.offlinemap.SpeedModel.class.getMethod("effSec", double.class)
            .getReturnType() == double.class, "effSec signature");
        ok(dev.togo.rider.offlinemap.SpeedModel.class.getMethod("feedFix", double.class,
            double.class, float.class, float.class, long.class) != null,
            "feedFix signature");
        ok(dev.togo.rider.offlinemap.SpeedModel.class.getMethod("init", android.content.Context.class,
            String.class) != null, "init signature");
        ok(dev.togo.rider.offlinemap.SpeedModel.class.getMethod("setMatrix", java.util.List.class,
            JSONArray.class) != null, "setMatrix signature");
        // LoginView: وريث FrameLayout وبنفس واجهة LoginPage العامة
        ok(dev.togo.rider.offlinemap.LoginPage.class.getSuperclass() == android.widget.FrameLayout.class,
            "LoginView superclass");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getConstructor(android.content.Context.class) != null,
            "LoginView constructor");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("open") != null, "open");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("clearPassword") != null, "clearPassword");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("render", String.class, String.class,
            String.class) != null, "render");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("setInsets", int.class, int.class) != null,
            "setInsets");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("setRevealed", boolean.class) != null,
            "setRevealed");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("setOnLogin",
            kotlin.jvm.functions.Function2.class) != null, "setOnLogin");
        ok(dev.togo.rider.offlinemap.LoginPage.class.getMethod("getOnLogin").getReturnType()
            == kotlin.jvm.functions.Function2.class, "getOnLogin");
        System.out.println("Units18430Test OK cases=" + n);
    }
}
