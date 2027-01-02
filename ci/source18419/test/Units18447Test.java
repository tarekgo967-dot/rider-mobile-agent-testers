import dev.togo.rider.source18419.RatingPageSource;
import dev.togo.rider.source18419.ReturnPointPromptSource;
import dev.togo.rider.source18419.RewardDialogSource;
import dev.togo.rider.source18419.TourCompanionSource;
import dev.togo.rider.source18419.TourSource;
import dev.togo.rider.source18419.ZoneColorSource;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.RatingPage;
import dev.togo.rider.offlinemap.ReturnPointPrompt;
import dev.togo.rider.offlinemap.RewardDialog;
import dev.togo.rider.offlinemap.Tour;
import dev.togo.rider.offlinemap.ZoneColor;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/** اختبار وحدات 18447: عنقود Tour+RewardDialog+RatingPage+
 * ReturnPointPrompt+ZoneColor. قيم ذهبية من smali بمدخلات ثابتة؛
 * رسم الـView فعليًا لا يثبت هنا (بوابة Revyl). */
public class Units18447Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static JSONObject obj(String json) throws Exception { return new JSONObject(json); }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(Tour.class.getSuperclass() == TourSource.class, "Tour wrapper");
        ok(Tour.Companion.class.getSuperclass() == TourCompanionSource.class, "Tour$Companion wrapper");
        ok(RewardDialog.class.getSuperclass() == RewardDialogSource.class, "RewardDialog wrapper");
        ok(RatingPage.class.getSuperclass() == RatingPageSource.class, "RatingPage wrapper");
        ok(ReturnPointPrompt.class.getSuperclass() == ReturnPointPromptSource.class, "ReturnPointPrompt wrapper");
        ok(ZoneColor.class.getSuperclass() == ZoneColorSource.class, "ZoneColor wrapper");
        ok(Tour.Companion != null, "Tour.Companion field");
        ok(Modifier.isPrivate(ZoneColor.class.getDeclaredConstructor().getModifiers()), "ZoneColor private ctor");

        // توقيعات مكشوفة حرفية
        ok(Tour.class.getMethod("start") != null, "Tour.start");
        ok(Tour.class.getMethod("getOnFinish") != null && Tour.class.getMethod("setOnFinish", Function0.class) != null, "Tour onFinish");
        ok(Tour.class.getMethod("getOnMenu") != null && Tour.class.getMethod("setTargetBounds", kotlin.jvm.functions.Function1.class) != null, "Tour onMenu/targetBounds");
        ok(RewardDialog.class.getMethod("show", NotificationCenter.Item.class) != null, "RewardDialog.show");
        ok(RewardDialog.class.getMethod("isDialogOpen").getReturnType() == boolean.class, "RewardDialog.isDialogOpen");
        ok(RatingPage.class.getMethod("setData", String.class, String.class, String.class, String.class, String.class, boolean.class, String.class) != null, "RatingPage.setData");
        ok(RatingPage.class.getMethod("open") != null && RatingPage.class.getMethod("close") != null
           && RatingPage.class.getMethod("setOnBack", Function0.class) != null, "RatingPage open/close/onBack");
        ok(ReturnPointPrompt.class.getMethod("show") != null && ReturnPointPrompt.class.getMethod("hide") != null
           && ReturnPointPrompt.class.getMethod("getOnContinue") != null
           && ReturnPointPrompt.class.getMethod("setOnGoNow", Function0.class) != null, "ReturnPointPrompt sigs");
        ok(Modifier.isStatic(ZoneColor.class.getMethod("apply", JSONObject.class).getModifiers()), "ZoneColor.apply static");
        ok(Modifier.isProtected(TourSource.class.getDeclaredMethod("onDraw", android.graphics.Canvas.class).getModifiers()), "Tour onDraw protected");

        // Tour STEPS الذهبية: 10 خطوات بأهدافها وقائمتها
        List steps = Tour.Companion.getSTEPS();
        ok(steps.size() == 10, "STEPS size");
        ok(steps == Tour.access$getSTEPS$cp(), "access$getSTEPS$cp same list");
        String[] targets = {null, "prog", "rf", "loc", "sheet", "menu:orders", "menu:wallet", "menu:profile", "menu:support", null};
        boolean[] menus = {false, false, false, false, false, true, true, true, true, false};
        for (int i = 0; i < 10; i++) {
            Tour.Step s = (Tour.Step) steps.get(i);
            eq(s.getTarget(), targets[i], "step target " + i);
            ok(s.getMenu() == menus[i], "step menu " + i);
            ok(s.getIcon() != null && s.getIcon().length() > 0, "step icon " + i);
            ok(s.getTitle() != null && s.getTitle().length() > 0, "step title " + i);
            ok(s.getText() != null && s.getText().length() > 0, "step text " + i);
        }
        eq(((Tour.Step) steps.get(0)).getTitle(), "مرحبًا بك في ToGo", "step0 title");
        eq(((Tour.Step) steps.get(9)).getTitle(), "جاهز للعمل", "step9 title");

        // ReturnPointPrompt button lambda يفوّض للفعل
        final boolean[] hit = {false};
        ReturnPointPromptSource.button$lambda$10$lambda$9(new Function0() {
            public Object invoke() { hit[0] = true; return Unit.INSTANCE; }
        }, null);
        ok(hit[0], "button lambda invokes action");

        // RewardDialog money الذهبية (بلا Context عبر allocateInstance)
        sun.misc.Unsafe unsafe = null;
        for (java.lang.reflect.Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
            if (f.getName().equals("theUnsafe")) { f.setAccessible(true); unsafe = (sun.misc.Unsafe) f.get(null); }
        }
        RewardDialogSource rd = (RewardDialogSource) unsafe.allocateInstance(RewardDialogSource.class);
        Method money = RewardDialogSource.class.getDeclaredMethod("money", Long.class);
        money.setAccessible(true);
        eq(money.invoke(rd, new Object[]{null}), "", "money null");
        eq(money.invoke(rd, 0L), "0 جنيه", "money 0");
        eq(money.invoke(rd, 500L), "5 جنيه", "money 500");
        eq(money.invoke(rd, 550L), "5.50 جنيه", "money 550");
        eq(money.invoke(rd, 12345L), "123.45 جنيه", "money 12345");
        eq(money.invoke(rd, -250L), "-2.50 جنيه", "money -250");
        ok(!rd.isDialogOpen(), "dialog closed initially");

        // ZoneColor: داخل المضلع يتلون، خارجه لا
        JSONObject root = obj("{\"zones\":[{\"color\":\"#f00\",\"name\":\"Z1\",\"polygon\":[[0,0],[0,10],[10,10],[10,0]]}],"
            + "\"orders\":[{\"latitude\":5,\"longitude\":5},{\"latitude\":50,\"longitude\":50}]}");
        ZoneColor.apply(root);
        JSONArray orders = root.optJSONArray("orders");
        eq(orders.optJSONObject(0).optString("zone_color"), "#f00", "zone color inside");
        eq(orders.optJSONObject(0).optString("zone_name"), "Z1", "zone name inside");
        eq(orders.optJSONObject(1).optString("zone_color"), "", "zone color outside");

        // لا كتابة فوق لون/اسم موجودين
        JSONObject root2 = obj("{\"zones\":[{\"color\":\"#f00\",\"name\":\"Z1\",\"polygon\":[[0,0],[0,10],[10,10],[10,0]]}],"
            + "\"orders\":[{\"lat\":5,\"lng\":5,\"zone_color\":\"keep\",\"zone_name\":\"Keep\"}]}");
        ZoneColor.apply(root2);
        eq(root2.optJSONArray("orders").optJSONObject(0).optString("zone_color"), "keep", "existing color kept");
        eq(root2.optJSONArray("orders").optJSONObject(0).optString("zone_name"), "Keep", "existing name kept");

        // منطقة غير نشطة تُتخطى، والتالية النشطة تكسب؛ points/zone_color/zone_name بدائل
        JSONObject root3 = obj("{\"zones\":["
            + "{\"active\":false,\"color\":\"#111\",\"name\":\"Off\",\"polygon\":[[0,0],[0,10],[10,10],[10,0]]},"
            + "{\"zone_color\":\"#222\",\"zone_name\":\"On\",\"points\":[[0,0],[0,10],[10,10],[10,0]]}],"
            + "\"rows\":[{\"latitude\":5,\"longitude\":5}]}");
        ZoneColor.apply(root3);
        eq(root3.optJSONArray("rows").optJSONObject(0).optString("zone_color"), "#222", "inactive skipped rows");
        eq(root3.optJSONArray("rows").optJSONObject(0).optString("zone_name"), "On", "inactive skipped name");

        // result.zones وadmin_assignments.map_order ونقاط كائنات
        JSONObject root4 = obj("{\"result\":{\"zones\":[{\"color\":\"#333\",\"name\":\"R\",\"polygon\":"
            + "[{\"lat\":0,\"lng\":0},{\"lat\":0,\"lng\":10},{\"lat\":10,\"lng\":10},{\"lat\":10,\"lng\":0}]}]},"
            + "\"admin_assignments\":[{\"map_order\":{\"latitude\":5,\"longitude\":5}}]}");
        ZoneColor.apply(root4);
        eq(root4.optJSONArray("admin_assignments").optJSONObject(0).optJSONObject("map_order").optString("zone_color"),
           "#333", "result zones admin map_order");

        // بلا مناطق/بلا إحداثيات/مدخل null: لا استثناء ولا تغيير
        ZoneColor.apply(null);
        JSONObject root5 = obj("{\"orders\":[{\"latitude\":5,\"longitude\":5}]}");
        ZoneColor.apply(root5);
        eq(root5.optJSONArray("orders").optJSONObject(0).optString("zone_color"), "", "no zones no color");
        JSONObject root6 = obj("{\"zones\":[{\"color\":\"#f00\",\"polygon\":[[0,0],[0,10],[10,10]]}],\"orders\":[{}]}");
        ZoneColor.apply(root6);
        eq(root6.optJSONArray("orders").optJSONObject(0).optString("zone_color"), "", "no coords no color");

        System.out.println("Units18447Test OK " + n + " checks");
    }
}
