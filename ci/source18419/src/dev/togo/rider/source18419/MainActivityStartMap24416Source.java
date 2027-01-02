package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WayNameIndex;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$16 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap24416Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap24416Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        BundledMapSource source =
                MainActivity.access$getSource$p(this.this$0);
        WayNameIndex wayNames =
                source != null ? source.wayNames() : null;
        Log.i("RiderOfflineMap", "nav-names index=".concat(
                wayNames == null ? "null" : "ready"));
        return wayNames;
    }
}
