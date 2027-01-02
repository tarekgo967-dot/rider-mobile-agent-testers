package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.LocationDot;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import org.maplibre.android.maps.MapLibreMap;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda29 implements org.maplibre.android.maps.Style.OnStyleLoaded {

    public final MainActivity f$0;
    public final MapLibreMap f$1;
    public final HomeOverlay f$2;
    public final LocationDot f$3;

    public MainActivity$$ExternalSyntheticLambda29(MainActivity f_0, MapLibreMap f_1, HomeOverlay f_2, LocationDot f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onStyleLoaded(org.maplibre.android.maps.Style a0) {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$6nCRUCdqbdi3H6Zos_G9a6C54Hc(this.f$0, this.f$1, this.f$2, this.f$3, a0);
    }
}
