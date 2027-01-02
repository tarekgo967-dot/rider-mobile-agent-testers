package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavSession;
import org.maplibre.android.maps.MapLibreMap;

/** 18467: نقل NavSession$$ExternalSyntheticLambda1 حرفيًا؛
 * الغلاف بنفس الاسم public final synthetic والكونستركتور
 * (NavSession) يرث هذا السورس، وf$0 public لعبور الباكدجة. */
public class NavSessionExternalSyntheticLambda1Source
        implements MapLibreMap.OnCameraIdleListener {
    public final NavSession f$0;

    protected NavSessionExternalSyntheticLambda1Source(NavSession navSession) {
        this.f$0 = navSession;
    }

    @Override
    public final void onCameraIdle() {
        NavSession.$r8$lambda$S7Ruw6m8bwKtIycCGsAfozkgUNo(this.f$0);
    }
}
