package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda47 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda47Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final OrdersPage.Order f$1;
    public final long f$2;
    public final long f$3;
    public final String f$4;
    public final double[] f$5;
    public final String f$6;

    protected MainActivityExternalSyntheticLambda47Source(MainActivity f_0, OrdersPage.Order f_1, long f_2, long f_3, String f_4, double[] f_5, String f_6) {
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
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$vJaFlXdum_4t87UPrlI0mZyySU4(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6);
    }
}
