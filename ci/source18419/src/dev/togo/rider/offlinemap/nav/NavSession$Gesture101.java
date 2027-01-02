package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavSession;
import org.maplibre.android.maps.MapLibreMap;

/** 18467: نقل NavSession$Gesture101 حرفيًا (18385: سحب
 * المستخدم في الملاحة navPause101 فقط، بلا fit bounds)؛
 * الغلاف بنفس الاسم public final والكونستركتور (NavSession)
 * يرث هذا السورس. session public لعبور الباكدجة. */
public final class NavSession$Gesture101
        implements MapLibreMap.OnCameraMoveStartedListener {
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
