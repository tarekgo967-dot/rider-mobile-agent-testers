package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import org.maplibre.android.geometry.LatLng;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda50 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda50Source  implements android.content.DialogInterface.OnClickListener {
    public final MainActivity f$0;
    public final LatLng f$1;

    protected MainActivityExternalSyntheticLambda50Source(MainActivity f_0, LatLng f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$jF9ph7KBSrxSPoyvhstp7McfL34(this.f$0, this.f$1, a0, a1);
    }
}
