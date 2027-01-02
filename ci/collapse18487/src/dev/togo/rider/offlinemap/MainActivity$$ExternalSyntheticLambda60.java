package dev.togo.rider.offlinemap;

import android.os.Bundle;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda60 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final BundledMapSource f$1;
    public final Bundle f$2;

    public MainActivity$$ExternalSyntheticLambda60(MainActivity f_0, BundledMapSource f_1, Bundle f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$_qmkU3uADH3EGF8dv17XuKxiUcQ(this.f$0, this.f$1, this.f$2);
    }
}
