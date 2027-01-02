package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda44 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda44Source  implements java.lang.Runnable {
    public final AccountPage f$0;
    public final MainActivity f$1;
    public final DataApiClient$Outcome f$2;

    protected MainActivityExternalSyntheticLambda44Source(AccountPage f_0, MainActivity f_1, DataApiClient$Outcome f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$17TgZfALEt7bX_bnzNHNPONedmw(this.f$0, this.f$1, this.f$2);
    }
}
