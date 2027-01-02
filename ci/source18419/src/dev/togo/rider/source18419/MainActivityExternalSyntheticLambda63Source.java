package dev.togo.rider.source18419;
import android.os.Bundle;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda63 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda63Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final Bundle f$1;

    protected MainActivityExternalSyntheticLambda63Source(MainActivity f_0, Bundle f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$43GwUxvwLGtJ5U2hyUlu6T91A5w(this.f$0, this.f$1);
    }
}
