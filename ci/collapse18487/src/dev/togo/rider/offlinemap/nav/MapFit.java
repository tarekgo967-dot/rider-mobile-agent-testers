package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MapFit {

    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    private static boolean fitted;
    public MapFit() {
        super();
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static final void fitStops(org.maplibre.android.maps.MapLibreMap a0, java.util.List a1, android.view.View a2) {
        dev.togo.rider.source18419.RemainingSmall18482Source.MapFitSmall.fitStops(a0, a1, a2);
        return;
    }
}
