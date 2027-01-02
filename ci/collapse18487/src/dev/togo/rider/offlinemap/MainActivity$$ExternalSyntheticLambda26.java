package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda26 implements org.maplibre.android.maps.MapLibreMap.OnCameraMoveStartedListener {

    public final MainActivity f$0;

    public MainActivity$$ExternalSyntheticLambda26(MainActivity f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onCameraMoveStarted(int a0) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$grS5a3jOAPdB5Qd9oDKKn3MOggA(this.f$0, a0);
    }
}
