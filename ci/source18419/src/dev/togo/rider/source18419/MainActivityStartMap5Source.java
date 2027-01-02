package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$5 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap5Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap5Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$confirmDelivery(this.this$0);
        return Unit.INSTANCE;
    }
}
