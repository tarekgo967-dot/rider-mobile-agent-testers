package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda18 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda18Source  implements android.content.DialogInterface.OnClickListener {
    public final MainActivity f$0;

    protected MainActivityExternalSyntheticLambda18Source(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$UCGs_7QoQK7dle6B_JTxU5omYtU(this.f$0, a0, a1);
    }
}
