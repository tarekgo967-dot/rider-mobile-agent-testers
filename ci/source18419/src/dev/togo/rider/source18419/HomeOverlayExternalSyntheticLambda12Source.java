package dev.togo.rider.source18419;

import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;

/** 18468: نقل HomeOverlay$$ExternalSyntheticLambda12؛ اسم $r8
 * فيه شرطة لا يقبلها Java فجسم الواجهة حرفي في غلاف
 * smali (الغلاف .implements كما الأصل) والسورس يحمل
 * f$0 والكونستركتور؛ f$0 public لعبور الباكدجة. */
public class HomeOverlayExternalSyntheticLambda12Source  implements android.view.View.OnClickListener {
    public final HomeOverlay f$0;

    protected HomeOverlayExternalSyntheticLambda12Source(HomeOverlay f0) {
        this.f$0 = f0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.view.View a0) {
        dev.togo.rider.offlinemap.HomeOverlay.$r8$lambda$duSU1wetJya_bsMKsXtzzdVNimU(this.f$0, a0);
    }
}
