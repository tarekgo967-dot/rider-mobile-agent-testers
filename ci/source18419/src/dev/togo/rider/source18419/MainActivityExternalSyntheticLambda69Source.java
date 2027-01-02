package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda69 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda69Source  implements java.lang.Runnable {
    public final AuthClient.Result f$0;
    public final MainActivity f$1;
    public final LoginPage f$2;
    public final String f$3;

    protected MainActivityExternalSyntheticLambda69Source(AuthClient.Result f_0, MainActivity f_1, LoginPage f_2, String f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$WlNdhtEfX5Hj7ngLjuwP_EdXghw(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
