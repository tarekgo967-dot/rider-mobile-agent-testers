package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda26 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda26Source  implements org.maplibre.android.maps.MapLibreMap.OnCameraMoveStartedListener {
    public final MainActivity f$0;

    protected MainActivityExternalSyntheticLambda26Source(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onCameraMoveStarted(int a0) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$grS5a3jOAPdB5Qd9oDKKn3MOggA(this.f$0, a0);
    }
}
