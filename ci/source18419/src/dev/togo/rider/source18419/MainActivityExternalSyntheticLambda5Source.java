package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda5 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda5Source  implements org.maplibre.android.maps.MapLibreMap.OnCameraMoveListener {
    public final MainActivity f$0;

    protected MainActivityExternalSyntheticLambda5Source(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onCameraMove() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$OVYRDkN33p_mY6WHYDqGkljsf0g(this.f$0);
    }
}
