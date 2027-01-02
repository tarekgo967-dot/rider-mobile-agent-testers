package dev.togo.rider.source18419;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$4 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap2444Source extends Lambda implements Function0 {
    public final dev.togo.rider.offlinemap.nav.NavSession $session;

    protected MainActivityStartMap2444Source(dev.togo.rider.offlinemap.nav.NavSession session) {
        super(0);
        this.$session = session;
    }

    @Override
    public final Object invoke() {
        this.$session.recenter();
        return Unit.INSTANCE;
    }
}
