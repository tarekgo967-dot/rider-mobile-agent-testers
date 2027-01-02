package dev.togo.rider.offlinemap;

import android.os.Bundle;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda62 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final MapInstaller f$1;
    public final Bundle f$2;

    public MainActivity$$ExternalSyntheticLambda62(MainActivity f_0, MapInstaller f_1, Bundle f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$7mA5RLQHMnl_s0iSG0_UKmMGwaI(this.f$0, this.f$1, this.f$2);
    }
}
