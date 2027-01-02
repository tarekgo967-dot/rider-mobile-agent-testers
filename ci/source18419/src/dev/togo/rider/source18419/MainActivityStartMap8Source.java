package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.helper.ShareHelper;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$8 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap8Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap8Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        String currentOrderId =
                MainActivity.access$getCurrentOrderId$p(this.this$0);
        if (currentOrderId == null) {
            currentOrderId = "-";
        }
        ShareHelper.open(this.this$0, currentOrderId);
        Log.i("RiderOfflineMap",
                "amount-share tapped order=" + currentOrderId);
        return Unit.INSTANCE;
    }
}
