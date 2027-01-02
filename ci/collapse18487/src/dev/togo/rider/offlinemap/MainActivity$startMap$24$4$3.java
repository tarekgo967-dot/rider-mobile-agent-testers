package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$24$4$3 extends Lambda implements Function1 {

    public final dev.togo.rider.offlinemap.nav.NavSession $session;

    public MainActivity$startMap$24$4$3(dev.togo.rider.offlinemap.nav.NavSession session) {
        super(1);
        this.$session = session;
    }

    public final void invoke(boolean z) {
        this.$session.setFollow(z);
    }

    @Override
    public Object invoke(Object a0) {
        invoke(((Boolean) a0).booleanValue());
        return Unit.INSTANCE;
    }
}
