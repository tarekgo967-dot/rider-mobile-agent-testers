package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;
import org.maplibre.android.maps.MapLibreMap;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavSession$Gesture101 implements MapLibreMap.OnCameraMoveStartedListener {

    public final NavSession session;

    public NavSession$Gesture101(NavSession session) {
        this.session = session;
    }

    @Override
    public void onCameraMoveStarted(int i) {
        if (i == 1) {
            this.session.navPause101();
        }
    }
}
