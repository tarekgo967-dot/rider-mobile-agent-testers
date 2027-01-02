package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Safe114$1 implements android.view.View.OnApplyWindowInsetsListener {

    public final int baseTop;
    public final int baseBottom;

    public Safe114$1(int baseTop, int baseBottom) {
        this.baseTop = baseTop;
        this.baseBottom = baseBottom;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public android.view.WindowInsets onApplyWindowInsets(android.view.View a0, android.view.WindowInsets a1) {
        android.view.WindowInsets v0 = dev.togo.rider.source18419.RemainingSmall18482Source.Safe1141Small.onApplyWindowInsets(this, a0, a1);
        return v0;
    }
}
