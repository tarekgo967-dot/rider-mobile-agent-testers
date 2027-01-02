package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPendingView;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda7 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda7Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final MapInstaller f$1;
    public final boolean f$2;
    public final MapPendingView f$3;

    protected MainActivityExternalSyntheticLambda7Source(MainActivity f_0, MapInstaller f_1, boolean f_2, MapPendingView f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$vEzIAsHwlIwiZxZtIX5v_ipo0gc(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
