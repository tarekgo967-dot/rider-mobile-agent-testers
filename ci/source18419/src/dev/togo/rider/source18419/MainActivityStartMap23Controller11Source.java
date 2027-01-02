package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$23$controller$1$1 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap23Controller11Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap23Controller11Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        return Boolean.valueOf(
                MainActivity.access$getResumed$p(this.this$0)
                        && !this.this$0.isFinishing()
                        && !this.this$0.isDestroyed());
    }
}
