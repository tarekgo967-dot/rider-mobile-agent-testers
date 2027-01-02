package dev.togo.rider.source18419;

import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;
import android.view.WindowInsets;

/** 18468: نقل HomeOverlay$$ExternalSyntheticLambda14؛ اسم $r8
 * فيه شرطة لا يقبلها Java فجسم الواجهة حرفي في غلاف
 * smali (الغلاف .implements كما الأصل) والسورس يحمل
 * f$0 والكونستركتور؛ f$0 public لعبور الباكدجة. */
public class HomeOverlayExternalSyntheticLambda14Source  implements android.view.View.OnApplyWindowInsetsListener {
    public final HomeOverlay f$0;

    protected HomeOverlayExternalSyntheticLambda14Source(HomeOverlay f0) {
        this.f$0 = f0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final android.view.WindowInsets onApplyWindowInsets(android.view.View a0, android.view.WindowInsets a1) {
        return dev.togo.rider.offlinemap.HomeOverlay.access$r8$lambda$DxgvhML_LMNjP1a5LAWV6fOupTc(this.f$0, a0, a1);
    }
}
