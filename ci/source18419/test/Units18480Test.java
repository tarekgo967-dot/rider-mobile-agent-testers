import dev.togo.rider.source18419.MainActivityLoadOrdersSource;
import dev.togo.rider.source18419.MainActivityOpenShiftSource;
import dev.togo.rider.source18419.MainActivityRenderMapSheetSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.*;
import java.util.*;

/** اختبار وحدات 18480: كبار الرئيسي loadOrders 8 +
 * renderMapSheet + openShift = 10 methods، خام 7,735
 * سطر smali في tree179. انعكاس: كل method منقولة موجودة
 * في سورسها بنفس التوقيع (self أول وسيط لغير static).
 * أجسام Log/Views/شبكة لا تستدعى؛ السلوك الحي بوابة
 * محاكي. فشل jadx177 في renderMapSheet وorig110×2
 * فأُعيدت من smali. عيب part الأصلي محفوظ ويفحص هنا:
 * غير null يرجع "-" وnull يرمي NPE كما smali حرفيًا،
 * وقرار إصلاحه لطارق. */
public class Units18480Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object got, Object want, String name) {
        n++; if (got == null ? want != null : !got.equals(want))
            throw new AssertionError(name + " got=" + got);
    }

    public static void main(String[] args) throws Exception {
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityLoadOrdersSource loadOrders");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$184", dev.togo.rider.offlinemap.MainActivity.class, java.util.List.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$184");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$234", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$234");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$234$lambda$233", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class, String.class, java.util.List.class, dev.togo.rider.offlinemap.Assignments$Result.class, org.json.JSONObject.class, boolean.class, Integer.class, boolean.class, Integer.class, boolean.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$234$lambda$233");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$234$lambda$233$lambda$199", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$234$lambda$233$lambda$199");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$234$lambda$233$orig110", dev.togo.rider.offlinemap.MainActivity.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class, String.class, java.util.List.class, dev.togo.rider.offlinemap.Assignments$Result.class, org.json.JSONObject.class, boolean.class, Integer.class, boolean.class, Integer.class, boolean.class, dev.togo.rider.offlinemap.DataApiClient$Outcome.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$234$lambda$233$orig110");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$234$orig110", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$234$orig110");
        ok(MainActivityLoadOrdersSource.class.getDeclaredMethod("loadOrders$lambda$234$part", org.json.JSONObject.class, String.class) != null, "MainActivityLoadOrdersSource loadOrders$lambda$234$part");
        ok(MainActivityOpenShiftSource.class.getDeclaredMethod("openShift", dev.togo.rider.offlinemap.MainActivity.class, String.class) != null, "MainActivityOpenShiftSource openShift");
        ok(MainActivityRenderMapSheetSource.class.getDeclaredMethod("renderMapSheet", dev.togo.rider.offlinemap.MainActivity.class) != null, "MainActivityRenderMapSheetSource renderMapSheet");

        org.json.JSONObject rating = new org.json.JSONObject()
                .put("components", new org.json.JSONObject()
                        .put("shift_start", new org.json.JSONObject()
                                .put("state", "ok")));
        eq(MainActivityLoadOrdersSource
                .loadOrders$lambda$234$part(rating, "shift_start"),
                "-", "part defect non-null dash");
        boolean npe = false;
        try {
            MainActivityLoadOrdersSource
                    .loadOrders$lambda$234$part(null, "shift_start");
        } catch (NullPointerException e) {
            npe = true;
        }
        ok(npe, "part defect null NPE preserved");
        System.out.println("Units18480Test OK " + n + " checks");
    }
}
