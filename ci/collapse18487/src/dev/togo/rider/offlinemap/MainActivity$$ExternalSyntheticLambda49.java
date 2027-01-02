package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda49 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final AccountPage f$1;

    public MainActivity$$ExternalSyntheticLambda49(MainActivity f_0, AccountPage f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$HjoWDAW5aAIoPawYimruTLkhTBI(this.f$0, this.f$1);
    }
}
