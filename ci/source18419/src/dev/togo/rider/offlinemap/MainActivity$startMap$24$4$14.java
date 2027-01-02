package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$14 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public final class MainActivity$startMap$24$4$14 extends Lambda implements Function1 {
    public final MainActivity this$0;

    public MainActivity$startMap$24$4$14(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(LocationSource$Fix fix) {
        Intrinsics.checkNotNullParameter(fix, "fix");
        MainActivity.access$onLocationFix(this.this$0, fix);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((LocationSource$Fix) a0);
        return Unit.INSTANCE;
    }
}
