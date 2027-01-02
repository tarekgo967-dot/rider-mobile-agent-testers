package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda27 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda27Source  implements org.maplibre.android.maps.MapLibreMap.OnMapLongClickListener {
    public final MainActivity f$0;

    protected MainActivityExternalSyntheticLambda27Source(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final boolean onMapLongClick(org.maplibre.android.geometry.LatLng a0) {
        return dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$Zz_apGwL03_FcOe4X_k_YKV_W3c(this.f$0, a0);
    }
}
