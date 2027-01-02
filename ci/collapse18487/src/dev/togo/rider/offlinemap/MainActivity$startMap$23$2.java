package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.maplibre.android.maps.MapView;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$23$2 extends Lambda implements Function0 {

    public final MainActivity this$0;
    public final org.maplibre.android.maps.MapView $mapView;

    public MainActivity$startMap$23$2(MainActivity this_0, org.maplibre.android.maps.MapView mapView) {
        super(0);
        this.this$0 = this_0;
        this.$mapView = mapView;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$revealMap(this.this$0, this.$mapView);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
