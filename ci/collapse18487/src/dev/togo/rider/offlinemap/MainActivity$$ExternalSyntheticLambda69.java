package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda69 implements java.lang.Runnable {

    public final AuthClient.Result f$0;
    public final MainActivity f$1;
    public final LoginPage f$2;
    public final String f$3;

    public MainActivity$$ExternalSyntheticLambda69(AuthClient.Result f_0, MainActivity f_1, LoginPage f_2, String f_3) {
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
