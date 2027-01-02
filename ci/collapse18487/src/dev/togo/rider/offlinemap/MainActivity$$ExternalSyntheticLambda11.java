package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda11 implements java.lang.Runnable {

    public final NotificationCenter.Answer f$0;
    public final MainActivity f$1;

    public MainActivity$$ExternalSyntheticLambda11(NotificationCenter.Answer f_0, MainActivity f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$DHoLLjnuDDPXzgiaVBMSyyWUNFE(this.f$0, this.f$1);
    }
}
