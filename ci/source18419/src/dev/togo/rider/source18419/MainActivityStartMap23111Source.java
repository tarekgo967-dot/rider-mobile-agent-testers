package dev.togo.rider.source18419;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/** 18476: نقل MainActivity$startMap$23$1$1$1 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap23111Source extends Lambda implements Function1 {
    protected MainActivityStartMap23111Source() {
        super(1);
    }

    public final void invoke(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String str = version;
        if (StringsKt.isBlank(str)) {
            str = "-";
        }
        Log.i("RiderOfflineMap",
                "map-refresh-finished version=" + (Object) str);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$startMap$23$1$1$1();
    }
}
