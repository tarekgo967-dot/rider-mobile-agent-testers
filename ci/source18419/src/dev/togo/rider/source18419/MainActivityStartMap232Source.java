package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.maps.MapView;

/** 18476: نقل MainActivity$startMap$23$2 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap232Source extends Lambda implements Function0 {
    public final MainActivity this$0;
    public final org.maplibre.android.maps.MapView $mapView;

    protected MainActivityStartMap232Source(MainActivity this_0, org.maplibre.android.maps.MapView mapView) {
        super(0);
        this.this$0 = this_0;
        this.$mapView = mapView;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$revealMap(this.this$0, this.$mapView);
        return Unit.INSTANCE;
    }
}
