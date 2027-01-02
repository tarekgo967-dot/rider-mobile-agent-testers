package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$4 extends Lambda implements Function0 {

    public final dev.togo.rider.offlinemap.nav.NavSession $session;

    public MainActivity$startMap$24$4$4(dev.togo.rider.offlinemap.nav.NavSession session) {
        super(0);
        this.$session = session;
    }

    @Override
    public final Object invoke() {
        this.$session.recenter();
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
