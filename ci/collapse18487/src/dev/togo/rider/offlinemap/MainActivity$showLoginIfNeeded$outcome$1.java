package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$showLoginIfNeeded$outcome$1 extends Lambda implements Function0<java.lang.String> {

    public final MainActivity this$0;

    public MainActivity$showLoginIfNeeded$outcome$1(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final java.lang.String invoke() {
        return SessionGate.INSTANCE.freshJwt(this.this$0,
                Session.INSTANCE.jwt(this.this$0));
    }
}
