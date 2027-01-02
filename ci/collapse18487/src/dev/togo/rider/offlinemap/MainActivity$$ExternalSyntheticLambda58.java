package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda58 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final String f$1;
    public final String f$2;
    public final LoginPage f$3;

    public MainActivity$$ExternalSyntheticLambda58(MainActivity f_0, String f_1, String f_2, LoginPage f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$Dm5itYe_d2TTOGwux57WIa75bLc(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
