package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$3$$ExternalSyntheticLambda1 implements java.lang.Runnable {

    public final kotlin.jvm.functions.Function0 f$0;
    public final MainActivity.ShiftStart f$1;
    public final MainActivity f$2;
    public final HomeOverlay f$3;

    public MainActivity$startMap$3$$ExternalSyntheticLambda1(kotlin.jvm.functions.Function0 f_0, MainActivity.ShiftStart f_1, MainActivity f_2, HomeOverlay f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity$startMap$3.access$r8$lambda$DVW2i4LNnFAZ__eNfho2lutDTYQ(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
