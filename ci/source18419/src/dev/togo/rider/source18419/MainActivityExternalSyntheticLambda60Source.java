package dev.togo.rider.source18419;
import android.os.Bundle;

import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda60 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda60Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final BundledMapSource f$1;
    public final Bundle f$2;

    protected MainActivityExternalSyntheticLambda60Source(MainActivity f_0, BundledMapSource f_1, Bundle f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$_qmkU3uADH3EGF8dv17XuKxiUcQ(this.f$0, this.f$1, this.f$2);
    }
}
