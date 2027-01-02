package dev.togo.rider.offlinemap;

import android.content.Context;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;
import java.util.List;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Offline102 implements Runnable {

    public static boolean fresh;
    public static boolean restored;
    public static boolean stale;
    public Context ctx;
    public List orders;

    public Offline102() {
    }

    public static void clearCache(Context context) {
        OfflineView.clearCache(context);
    }

    public static boolean guard(Context context) {
        return OfflineView.guard(context);
    }

    public static boolean isStale() {
        return OfflineView.isStale();
    }

    private static OrdersPage.Order makeOrder(JSONObject object) {
        return OfflineView.makeOrder(object);
    }

    public static String onFail(Context context) {
        return OfflineView.onFail(context);
    }

    public static void onFresh(Context context, List list) {
        OfflineView.onFresh(context, list);
    }

    private static void putStr(JSONObject object, String key, String value) {
        OfflineView.putStr(object, key, value);
    }

    public static void restoreInto(MainActivity mainActivity) {
        OfflineView.restoreInto(mainActivity);
    }

    private static String str(JSONObject object, String key) {
        return OfflineView.str(object, key);
    }

    public void run() {
        OfflineView view = new OfflineView();
        view.ctx = this.ctx;
        view.orders = this.orders;
        view.run();
    }
}
