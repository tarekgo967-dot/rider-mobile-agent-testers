package dev.togo.rider.offlinemap;

import android.view.View;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class WalletRefreshClick implements android.view.View.OnClickListener {

    public final dev.togo.rider.offlinemap.WalletPage page;

    public WalletRefreshClick(
            dev.togo.rider.offlinemap.WalletPage page) {
        this.page = page;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void onClick(android.view.View a0) {
        dev.togo.rider.source18419.RemainingSmall18482Source.WalletRefreshClickSmall.onClick(this, a0);
        return;
    }
}
