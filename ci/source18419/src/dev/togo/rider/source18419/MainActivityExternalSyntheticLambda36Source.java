package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda36 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda36Source  implements org.maplibre.android.maps.MapView.OnDidFailLoadingMapListener {
    public final MainActivity f$0;

    protected MainActivityExternalSyntheticLambda36Source(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onDidFailLoadingMap(java.lang.String a0) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$SNqHea8gVvVDGDqCxhqtn2Gt1HA(this.f$0, a0);
    }
}
