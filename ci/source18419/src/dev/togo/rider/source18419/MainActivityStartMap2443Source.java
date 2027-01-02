package dev.togo.rider.source18419;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$3 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2443Source extends Lambda implements Function1 {
    public final dev.togo.rider.offlinemap.nav.NavSession $session;

    protected MainActivityStartMap2443Source(dev.togo.rider.offlinemap.nav.NavSession session) {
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
