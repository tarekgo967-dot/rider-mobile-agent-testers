package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda20 implements java.lang.Runnable {

    public final WalletPage f$0;
    public final WalletPage.Period f$1;
    public final MainActivity f$2;
    public final DataApiClient.Outcome f$3;

    public MainActivity$$ExternalSyntheticLambda20(WalletPage f_0, WalletPage.Period f_1, MainActivity f_2, DataApiClient.Outcome f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$JI_nOQolLmLxC_7PgfmXKWXM4HQ(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
