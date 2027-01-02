package dev.togo.rider.source18419;

import android.graphics.PointF;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.MapLibreMap;

/** 18476: نقل MainActivity$startMap$24$4$9 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2449Source extends Lambda implements Function2 {
    public final MainActivity this$0;
    public final MapLibreMap $map;

    protected MainActivityStartMap2449Source(MainActivity this_0, MapLibreMap map) {
        super(2);
        this.this$0 = this_0;
        this.$map = map;
    }

    public final PointF invoke(double d, double d2) {
        // runCatching + getOrNull في الأصل بُسّطت لtry/catch
        // مكافئة: نجاح يرجع نسخة PointF وفشل يرجع null
        try {
            PointF screenLocation = this.$map.getProjection()
                    .toScreenLocation(new LatLng(d, d2));
            Intrinsics.checkNotNullExpressionValue(screenLocation,
                    "toScreenLocation(...)");
            return new PointF(screenLocation.x, screenLocation.y);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
            return null;
        }
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        return invoke(((Number) a0).doubleValue(),
                ((Number) a1).doubleValue());
    }
}
