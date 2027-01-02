package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Copy113 implements android.view.View.OnClickListener {

    protected final android.content.Context ctx;
    protected final String text;

    public Copy113(android.content.Context ctx, String text) {
        this.ctx = ctx;
        this.text = text;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public void onClick(android.view.View a0) {
        android.content.Context v0 = ctx;
        java.lang.String v1 = text;
        dev.togo.rider.source18419.SmallUnitsView.copyAccount(v0, v1);
        return;
    }
}
