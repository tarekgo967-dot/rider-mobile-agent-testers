package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.UpdateController;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$aboutPage$4 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$aboutPage$4(MainActivity this$0) {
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
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
