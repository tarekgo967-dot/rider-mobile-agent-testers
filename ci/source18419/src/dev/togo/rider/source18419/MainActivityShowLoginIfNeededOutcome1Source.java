package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SessionGate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$showLoginIfNeeded$outcome$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityShowLoginIfNeededOutcome1Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityShowLoginIfNeededOutcome1Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        return SessionGate.INSTANCE.freshJwt(this.this$0,
                Session.INSTANCE.jwt(this.this$0));
    }
}
