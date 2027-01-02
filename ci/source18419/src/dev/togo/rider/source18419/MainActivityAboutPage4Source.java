package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.UpdateController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$aboutPage$4 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityAboutPage4Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityAboutPage4Source(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        UpdateController updateController;
        Log.i("RiderOfflineMap", "about-update-check-tapped");
        updateController = MainActivity.access$getUpdates$p(this.this$0);
        if (updateController != null) {
            updateController.checkNow();
        }
        return Unit.INSTANCE;
    }
}
