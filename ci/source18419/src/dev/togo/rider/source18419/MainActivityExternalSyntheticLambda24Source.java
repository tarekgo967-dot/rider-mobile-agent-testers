package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda24 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda24Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final DataApiClient$Outcome f$1;
    public final OrdersPage$Order f$2;

    protected MainActivityExternalSyntheticLambda24Source(MainActivity f_0, DataApiClient$Outcome f_1, OrdersPage$Order f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$8bGe7pREFx2mzrl2aBJQt7rsga4(this.f$0, this.f$1, this.f$2);
    }
}
