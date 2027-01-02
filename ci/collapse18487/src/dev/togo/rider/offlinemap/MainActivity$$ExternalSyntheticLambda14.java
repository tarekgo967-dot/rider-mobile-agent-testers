package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda14 implements java.lang.Runnable {

    public final MapInstaller f$0;

    public MainActivity$$ExternalSyntheticLambda14(MapInstaller f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$R8NAOva_qunIMSBrBS_c5umDdPE(this.f$0);
    }
}
