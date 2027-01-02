package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AboutPage;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$23$controller$1$2 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public final class MainActivity$startMap$23$controller$1$2 extends Lambda implements Function1 {
    public final MainActivity this$0;

    public MainActivity$startMap$23$controller$1$2(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String words) {
        Intrinsics.checkNotNullParameter(words, "words");
        AboutPage about = MainActivity.access$getAbout$p(this.this$0);
        if (about != null) {
            about.setUpdateStatus(words);
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
