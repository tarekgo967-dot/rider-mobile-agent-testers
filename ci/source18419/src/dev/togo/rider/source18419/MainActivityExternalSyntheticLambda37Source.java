package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.MainActivity;
import org.maplibre.android.maps.MapView;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda37 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda37Source  implements org.maplibre.android.maps.MapView.OnDidFinishRenderingFrameListener {
    public final MainActivity f$0;
    public final BundledMapSource f$1;
    public final MapView f$2;

    protected MainActivityExternalSyntheticLambda37Source(MainActivity f_0, BundledMapSource f_1, MapView f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onDidFinishRenderingFrame(boolean a0, double a1, double a2) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$t0dvaGJoeBJxEvdAjGmvfeEwM1A(this.f$0, this.f$1, this.f$2, a0, a1, a2);
    }
}
