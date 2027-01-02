package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda8 implements java.lang.Runnable {

    public final MainActivity f$0;
    public final ArrayList f$1;
    public final String f$2;

    public MainActivity$$ExternalSyntheticLambda8(MainActivity f_0, ArrayList f_1, String f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$bryXfxAauST1NcU2TERVzy6vhB0(this.f$0, this.f$1, this.f$2);
    }
}
