package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RouteLegs;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda10 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final String f$1;
    public final RouteLegs.Plan f$2;

    public MainActivity$$ExternalSyntheticLambda10(MainActivity f_0, String f_1, RouteLegs.Plan f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$qth1B2BbwG9N_Cbt5y4Zj_0meHI(this.f$0, this.f$1, this.f$2);
    }
}
