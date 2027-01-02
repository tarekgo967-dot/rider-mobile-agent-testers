package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import org.maplibre.android.geometry.LatLng;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda50 implements android.content.DialogInterface.OnClickListener {

    public final MainActivity f$0;
    public final LatLng f$1;

    public MainActivity$$ExternalSyntheticLambda50(MainActivity f_0, LatLng f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$jF9ph7KBSrxSPoyvhstp7McfL34(this.f$0, this.f$1, a0, a1);
    }
}
