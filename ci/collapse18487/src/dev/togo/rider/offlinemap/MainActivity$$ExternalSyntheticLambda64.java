package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import java.util.List;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda64 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final List f$1;

    public MainActivity$$ExternalSyntheticLambda64(MainActivity f_0, List f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$udAkxuo5HB1Ek7Rd6kxdh_HiJyg(this.f$0, this.f$1);
    }
}
