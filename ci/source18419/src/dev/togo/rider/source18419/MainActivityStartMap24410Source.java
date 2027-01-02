package dev.togo.rider.source18419;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapMarkers;
import dev.togo.rider.offlinemap.ReturnPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$24$4$10 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap24410Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap24410Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        ReturnPoint.INSTANCE.clear(this.this$0);
        Toast.makeText(this.this$0,
                "\u062a\u0645 \u0645\u0633\u062d \u0645\u0643\u0627\u0646 \u0627\u0644\u0631\u062c\u0648\u0639",
                0).show();
        Log.i("RiderOfflineMap", "return-point cleared source=marker");
        MapMarkers markers =
                MainActivity.access$getMarkers$p(this.this$0);
        if (markers != null) {
            markers.setReturnPoint(null, null, null);
        }
        return Unit.INSTANCE;
    }
}
