package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$4 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap4Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap4Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        if (this.this$0.consumeOutsideClose("menu")) {
            return Unit.INSTANCE;
        }
        MainActivity.access$closeOtherPopovers(this.this$0, "menu");
        MainActivity.access$drawer(this.this$0).open();
        return Unit.INSTANCE;
    }
}
