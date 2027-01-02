package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda3 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda3Source  implements android.content.DialogInterface.OnClickListener {
    public final String f$0;
    public final OrdersPage.Order f$1;
    public final boolean f$2;
    public final boolean f$3;
    public final MainActivity f$4;
    public final long f$5;
    public final long f$6;

    protected MainActivityExternalSyntheticLambda3Source(String f_0, OrdersPage.Order f_1, boolean f_2, boolean f_3, MainActivity f_4, long f_5, long f_6) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
        this.f$4 = f_4;
        this.f$5 = f_5;
        this.f$6 = f_6;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$lTRT18hzLVaZq7WOC0m14RrdKtc(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, a0, a1);
    }
}
