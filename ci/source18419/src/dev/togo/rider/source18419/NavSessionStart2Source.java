package dev.togo.rider.source18419;

import android.graphics.PointF;
import dev.togo.rider.offlinemap.nav.NavSession;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.geometry.LatLng;

/** 18467: نقل NavSession$start$2 حرفيًا (إسقاط lat/lng لشاشة
 * عبر Projection، وفشلها null بtry/catch مكافئ لrunCatching)؛
 * الغلاف بنفس الاسم final والكونستركتور (NavSession) يرث هذا
 * السورس، وthis$0 public لعبور الباكدجة (رفع علم فقط)،
 * وinvoke(DD) وbridge بنفس التوقيعين. */
public class NavSessionStart2Source extends Lambda
        implements Function2 {
    public final NavSession this$0;

    protected NavSessionStart2Source(NavSession navSession) {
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
