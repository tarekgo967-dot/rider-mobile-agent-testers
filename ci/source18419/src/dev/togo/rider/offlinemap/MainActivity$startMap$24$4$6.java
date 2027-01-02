package dev.togo.rider.offlinemap;
import dev.togo.rider.offlinemap.nav.NavSession;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$6 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public final class MainActivity$startMap$24$4$6 extends Lambda implements Function1 {
    public final dev.togo.rider.offlinemap.nav.NavSession $session;
    public final MainActivity this$0;

    public MainActivity$startMap$24$4$6(dev.togo.rider.offlinemap.nav.NavSession session, MainActivity this_0) {
        super(1);
        this.$session = session;
        this.this$0 = this_0;
    }

    // jadx فشل هنا (code restructure)؛ الجسم من smali حرفيًا
    public final void invoke(int index) {
        boolean switched = this.$session.switchToAlternative(index);
        Log.i("RiderOfflineMap", "nav-alt-chip index=" + index
                + " switched=" + switched);
        if (switched) {
            HomeOverlay home =
                    MainActivity.access$getHome$p(this.this$0);
            if (home != null) {
                home.toastTop(
                        "\u062a\u0645 \u062a\u063a\u064a\u064a\u0631 \u0627\u0644\u0645\u0633\u0627\u0631");
            }
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke(((Number) a0).intValue());
        return Unit.INSTANCE;
    }
}
