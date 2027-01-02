package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda38 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda38Source  implements org.maplibre.android.maps.OnMapReadyCallback {
    public final MainActivity f$0;
    public final BundledMapSource f$1;
    public final HomeOverlay f$2;
    public final LocationDot f$3;

    protected MainActivityExternalSyntheticLambda38Source(MainActivity f_0, BundledMapSource f_1, HomeOverlay f_2, LocationDot f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onMapReady(org.maplibre.android.maps.MapLibreMap a0) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$HKQIOiwJaFVG1KTmYqgv0pb1MG0(this.f$0, this.f$1, this.f$2, this.f$3, a0);
    }
}
