package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda55 implements java.lang.Runnable {

    public final AccountPage f$0;
    public final WalletPage.Summary f$1;

    public MainActivity$$ExternalSyntheticLambda55(AccountPage f_0, WalletPage.Summary f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$UuqPcIK2Xt8wWi_X0D0anh9soCw(this.f$0, this.f$1);
    }
}
