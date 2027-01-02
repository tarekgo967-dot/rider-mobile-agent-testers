package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPendingView;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda72 implements java.lang.Runnable {

    public final MapInstaller f$0;
    public final MainActivity f$1;
    public final MapPendingView f$2;

    public MainActivity$$ExternalSyntheticLambda72(MapInstaller f_0, MainActivity f_1, MapPendingView f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$KfLMIMf1EquJeOuYswIhH636OfY(this.f$0, this.f$1, this.f$2);
    }
}
