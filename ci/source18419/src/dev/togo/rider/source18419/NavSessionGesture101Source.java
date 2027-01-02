package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavSession;
import org.maplibre.android.maps.MapLibreMap;

/** 18467: نقل NavSession$Gesture101 حرفيًا (18385: سحب
 * المستخدم في الملاحة navPause101 فقط، بلا fit bounds)؛
 * الغلاف بنفس الاسم public final والكونستركتور (NavSession)
 * يرث هذا السورس. session public لعبور الباكدجة. */
public class NavSessionGesture101Source
        implements MapLibreMap.OnCameraMoveStartedListener {
    public final NavSession session;

    protected NavSessionGesture101Source(NavSession session) {
        this.session = session;
    }

    @Override
    public void onCameraMoveStarted(int i) {
        if (i == 1) {
            this.session.navPause101();
        }
    }
}
