package dev.togo.rider.source18419;

import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;

/** 18468: نقل HomeOverlay$$ExternalSyntheticLambda16؛ اسم $r8
 * فيه شرطة لا يقبلها Java فجسم الواجهة حرفي في غلاف
 * smali (الغلاف .implements كما الأصل) والسورس يحمل
 * f$0 والكونستركتور؛ f$0 public لعبور الباكدجة. */
public class HomeOverlayExternalSyntheticLambda16Source  implements android.view.View.OnLongClickListener {
    public final HomeOverlay f$0;

    protected HomeOverlayExternalSyntheticLambda16Source(HomeOverlay f0) {
        this.f$0 = f0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final boolean onLongClick(android.view.View a0) {
        return dev.togo.rider.offlinemap.HomeOverlay.$r8$lambda$kRR7spwmG0stcaYiaiRrzMReClg(this.f$0, a0);
    }
}
