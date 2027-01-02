package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.OfflineView;

import android.content.Context;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import java.util.List;
import org.json.JSONObject;

/**
 * 18455: نقل بقايا Offline102 من smali إلى سورس Java
 * مترجم؛ الجسم منقول أصلًا في OfflineView فهذا نقل
 * الغلاف فقط بنفس الحقول الستاتيك fresh/restored/stale
 * والتوقيعات ونسخ ctx/orders عند run.
 */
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

    private static OrdersPage$Order makeOrder(JSONObject object) {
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
