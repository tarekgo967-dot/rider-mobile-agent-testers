package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda19 implements java.lang.Runnable {

    public final WalletPage f$0;
    public final WalletPage.Period f$1;

    public MainActivity$$ExternalSyntheticLambda19(WalletPage f_0, WalletPage.Period f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$nZpo4p_pMbke_9ap5c_8eup_hKg(this.f$0, this.f$1);
    }
}
