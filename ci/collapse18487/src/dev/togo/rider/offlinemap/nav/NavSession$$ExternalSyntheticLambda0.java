package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;
import org.maplibre.android.maps.MapLibreMap;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavSession$$ExternalSyntheticLambda0 implements MapLibreMap.OnCameraMoveListener {

    public final NavSession f$0;

    public NavSession$$ExternalSyntheticLambda0(NavSession navSession) {
        this.f$0 = navSession;
    }

    @Override
    public final void onCameraMove() {
        NavSession.$r8$lambda$vNkMyZl9UHiKyft7M7Q51u7gJMU(this.f$0);
    }
}
