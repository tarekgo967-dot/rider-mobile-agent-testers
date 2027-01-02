package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda27 implements org.maplibre.android.maps.MapLibreMap.OnMapLongClickListener {

    public final MainActivity f$0;

    public MainActivity$$ExternalSyntheticLambda27(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final boolean onMapLongClick(org.maplibre.android.geometry.LatLng a0) {
        return dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$Zz_apGwL03_FcOe4X_k_YKV_W3c(this.f$0, a0);
    }
}
