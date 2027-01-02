package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda40 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final DataApiClient.Outcome f$1;

    public MainActivity$$ExternalSyntheticLambda40(MainActivity f_0, DataApiClient.Outcome f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$5xRBWFnT6s7h2B5LRMql_SYbWuU(this.f$0, this.f$1);
    }
}
