package dev.togo.rider.source18419;
import android.os.Bundle;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda62 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda62Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final MapInstaller f$1;
    public final Bundle f$2;

    protected MainActivityExternalSyntheticLambda62Source(MainActivity f_0, MapInstaller f_1, Bundle f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$7mA5RLQHMnl_s0iSG0_UKmMGwaI(this.f$0, this.f$1, this.f$2);
    }
}
