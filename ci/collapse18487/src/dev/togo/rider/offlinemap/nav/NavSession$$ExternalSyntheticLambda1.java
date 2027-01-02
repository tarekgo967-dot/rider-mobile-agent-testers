package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;
import org.maplibre.android.maps.MapLibreMap;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavSession$$ExternalSyntheticLambda1 implements MapLibreMap.OnCameraIdleListener {

    public final NavSession f$0;

    public NavSession$$ExternalSyntheticLambda1(NavSession navSession) {
        this.f$0 = navSession;
    }

    @Override
    public final void onCameraIdle() {
        NavSession.$r8$lambda$S7Ruw6m8bwKtIycCGsAfozkgUNo(this.f$0);
    }
}
