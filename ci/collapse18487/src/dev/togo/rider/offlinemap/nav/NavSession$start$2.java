package dev.togo.rider.offlinemap.nav;

import android.graphics.PointF;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.geometry.LatLng;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavSession$start$2 extends Lambda
        implements Function2 {

    public final NavSession this$0;

    public NavSession$start$2(NavSession navSession) {
        super(2);
        this.this$0 = navSession;
    }

    public final PointF invoke(double lat, double lng) {
        try {
            return NavSession.access$getMap$p(this.this$0).getProjection()
                    .toScreenLocation(new LatLng(lat, lng));
        } catch (Throwable th) {
            return null;
        }
    }

    @Override
    public Object invoke(Object lat, Object lng) {
        return invoke(((Number) lat).doubleValue(),
                ((Number) lng).doubleValue());
    }
}
