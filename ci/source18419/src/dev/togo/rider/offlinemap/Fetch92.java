package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.SmallUnits18427View;

import android.content.Context;
import dev.togo.rider.offlinemap.MainActivity;

/**
 * 18455: نقل بقايا Fetch92 من smali إلى سورس Java
 * مترجم؛ الجسم منقول أصلًا في SmallUnits18427View
 * فهذا نقل الغلاف فقط بنفس الحقول والتوقيعات ونسخ
 * act/mode عند run.
 */
public class Fetch92 implements Runnable {
    public MainActivity act;
    public int mode;

    public Fetch92() {
    }

    public static String cacheTime(Context context) {
        return SmallUnits18427View.cacheTime(context);
    }

    public static void onLoading(MainActivity mainActivity) {
        SmallUnits18427View.onLoading(mainActivity);
    }

    public static void onNoSession(MainActivity mainActivity) {
        SmallUnits18427View.onNoSession(mainActivity);
    }

    public void run() {
        SmallUnits18427View view = new SmallUnits18427View();
        view.act = this.act;
        view.mode = this.mode;
        view.run();
    }
}
