package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda41 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda41Source  implements android.content.DialogInterface.OnClickListener {
    public final OrdersPage$Order f$0;
    public final MainActivity f$1;
    public final long f$2;
    public final long f$3;

    protected MainActivityExternalSyntheticLambda41Source(OrdersPage$Order f_0, MainActivity f_1, long f_2, long f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$JM1GvtSwjkOJftTk0eoH1V3Rcsc(this.f$0, this.f$1, this.f$2, this.f$3, a0, a1);
    }
}
