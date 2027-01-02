package dev.togo.rider.source18419;

import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;

/** 18468: نقل HomeOverlay$$ExternalSyntheticLambda6؛ اسم $r8
 * فيه شرطة لا يقبلها Java فجسم الواجهة حرفي في غلاف
 * smali (الغلاف .implements كما الأصل) والسورس يحمل
 * f$0 والكونستركتور؛ f$0 public لعبور الباكدجة. */
public class HomeOverlayExternalSyntheticLambda6Source  implements java.lang.Runnable {
    public final HomeOverlay f$0;

    protected HomeOverlayExternalSyntheticLambda6Source(HomeOverlay f0) {
        this.f$0 = f0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.HomeOverlay.access$r8$lambda$ig5z47_LgRmTk44S1iIvlZnbFaI(this.f$0);
    }
}
