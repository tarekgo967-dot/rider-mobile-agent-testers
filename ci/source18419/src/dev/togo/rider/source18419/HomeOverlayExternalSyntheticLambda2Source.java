package dev.togo.rider.source18419;

import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;
import kotlin.jvm.functions.Function0;

/** 18468: نقل HomeOverlay$$ExternalSyntheticLambda2 حرفيًا؛
 * الغلاف بنفس الاسم public final synthetic والكونستركتور
 * يرث هذا السورس، وf$0 public لعبور الباكدجة، والتفويض
 * لـ$r8$lambda في الرئيسي بنفس التوقيع. */
public class HomeOverlayExternalSyntheticLambda2Source implements View.OnClickListener {
    public final HomeOverlay.Strip f$0;
    public final String f$1;
    public final Function0 f$2;

    protected HomeOverlayExternalSyntheticLambda2Source(HomeOverlay.Strip strip, String text,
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
