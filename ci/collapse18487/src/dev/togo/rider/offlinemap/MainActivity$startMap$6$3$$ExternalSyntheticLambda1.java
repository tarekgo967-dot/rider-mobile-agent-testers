package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$6$3$$ExternalSyntheticLambda1 implements java.lang.Runnable {

    public final dev.togo.rider.offlinemap.DataApiClient.Outcome f$0;
    public final MainActivity f$1;

    public MainActivity$startMap$6$3$$ExternalSyntheticLambda1(dev.togo.rider.offlinemap.DataApiClient.Outcome f_0, MainActivity f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity$startMap$6$3.access$r8$lambda$NcgeAur_8IgAlwd5Ju7YPLfuODo(this.f$0, this.f$1);
    }
}
