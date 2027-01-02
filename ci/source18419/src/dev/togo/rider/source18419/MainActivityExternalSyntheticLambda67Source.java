package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WalletPage;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda67 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda67Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final WalletPage.Period f$1;
    public final WalletPage f$2;

    protected MainActivityExternalSyntheticLambda67Source(MainActivity f_0, WalletPage.Period f_1, WalletPage f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$NSmmE5lgD45QcrUp9tnQO9oKw6o(this.f$0, this.f$1, this.f$2);
    }
}
