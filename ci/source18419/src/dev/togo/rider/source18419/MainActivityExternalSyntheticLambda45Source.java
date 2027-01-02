package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda45 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda45Source  implements android.content.DialogInterface.OnClickListener {
    public final MainActivity f$0;
    public final OrdersPage.Order f$1;
    public final String f$2;
    public final String f$3;

    protected MainActivityExternalSyntheticLambda45Source(MainActivity f_0, OrdersPage.Order f_1, String f_2, String f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$ElkZ9SGeJ9GSvfdjn6dYiFPIt54(this.f$0, this.f$1, this.f$2, this.f$3, a0, a1);
    }
}
