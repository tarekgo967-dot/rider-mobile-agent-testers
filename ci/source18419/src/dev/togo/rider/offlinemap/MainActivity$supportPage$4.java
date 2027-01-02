package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$supportPage$4 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public final class MainActivity$supportPage$4 extends Lambda implements Function1 {
    public final MainActivity this$0;

    public MainActivity$supportPage$4(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MainActivity.access$loadSupportState(this.this$0);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
