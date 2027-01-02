package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda40 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda40Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final DataApiClient$Outcome f$1;

    protected MainActivityExternalSyntheticLambda40Source(MainActivity f_0, DataApiClient$Outcome f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$5xRBWFnT6s7h2B5LRMql_SYbWuU(this.f$0, this.f$1);
    }
}
