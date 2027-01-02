package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openLoginDoor$page$1$1 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public final class MainActivity$openLoginDoor$page$1$1 extends Lambda implements Function2 {
    public final MainActivity this$0;
    public final LoginPage $it;

    public MainActivity$openLoginDoor$page$1$1(MainActivity this$0, LoginPage it) {
        super(2);
        this.this$0 = this$0;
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
