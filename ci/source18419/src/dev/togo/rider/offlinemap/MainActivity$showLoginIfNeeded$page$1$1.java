package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$showLoginIfNeeded$page$1$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public final class MainActivity$showLoginIfNeeded$page$1$1 extends Lambda implements Function2 {
    public final LoginPage $it;
    public final MainActivity this$0;

    public MainActivity$showLoginIfNeeded$page$1$1(MainActivity this_0, LoginPage it) {
        super(2);
        this.this$0 = this_0;
        this.$it = it;
    }

    public final void invoke(String id, String pw) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pw, "pw");
        MainActivity.access$attemptLogin(this.this$0, this.$it, id, pw);
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke((String) a0, (String) a1);
        return Unit.INSTANCE;
    }
}
