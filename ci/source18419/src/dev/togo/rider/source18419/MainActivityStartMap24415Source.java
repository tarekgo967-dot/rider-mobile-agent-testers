package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$15 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap24415Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap24415Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        LocationSource location =
                MainActivity.access$getLocation$p(this.this$0);
        LocationSource.Fix lastFix =
                location != null ? location.getLastFix() : null;
        if (lastFix != null) {
            return lastFix;
        }
        LocationSource location2 =
                MainActivity.access$getLocation$p(this.this$0);
        return location2 != null ? location2.lastKnown() : null;
    }
}
