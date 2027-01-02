package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.OrdersPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda16 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda16Source  implements android.content.DialogInterface.OnClickListener {
    public final OrdersPage$Order f$0;

    protected MainActivityExternalSyntheticLambda16Source(OrdersPage$Order f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$TgUPBTh8IWocaOb6tnbmh3PF33c(this.f$0, a0, a1);
    }
}
