package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda5 implements org.maplibre.android.maps.MapLibreMap.OnCameraMoveListener {

    public final MainActivity f$0;

    public MainActivity$$ExternalSyntheticLambda5(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onCameraMove() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$OVYRDkN33p_mY6WHYDqGkljsf0g(this.f$0);
    }
}
