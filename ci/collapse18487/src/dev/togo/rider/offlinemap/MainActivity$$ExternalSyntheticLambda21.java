package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda21 implements java.lang.Runnable {

    public final WalletPage f$0;
    public final WalletPage.Summary f$1;
    public final WalletPage.Period f$2;

    public MainActivity$$ExternalSyntheticLambda21(WalletPage f_0, WalletPage.Summary f_1, WalletPage.Period f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$u_nZ2VPNnrUzYBZb0LWvp6sLUaI(this.f$0, this.f$1, this.f$2);
    }
}
