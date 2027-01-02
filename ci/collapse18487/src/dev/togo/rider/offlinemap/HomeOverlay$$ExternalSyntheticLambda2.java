package dev.togo.rider.offlinemap;

import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$$ExternalSyntheticLambda2 implements View.OnClickListener {

    public final HomeOverlay.Strip f$0;
    public final String f$1;
    public final Function0 f$2;

    public HomeOverlay$$ExternalSyntheticLambda2(HomeOverlay.Strip strip, String text,
            Function0 onAction) {
        this.f$0 = strip;
        this.f$1 = text;
        this.f$2 = onAction;
    }

    @Override
    public final void onClick(View view) {
        HomeOverlay.$r8$lambda$lC0Tu3dVotxZfbKzOtSETGUdMx8(this.f$0, this.f$1, this.f$2, view);
    }
}
