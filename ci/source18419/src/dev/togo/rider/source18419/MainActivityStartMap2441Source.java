package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$1 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2441Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityStartMap2441Source(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(boolean z) {
        HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
        if (home != null) {
            home.setTopBarVisible(!z);
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke(((Boolean) a0).booleanValue());
        return Unit.INSTANCE;
    }
}
