package dev.togo.rider.offlinemap;

import android.content.Context;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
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
