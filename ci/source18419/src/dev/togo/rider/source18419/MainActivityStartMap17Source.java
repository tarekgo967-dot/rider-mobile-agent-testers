package dev.togo.rider.source18419;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.WaLink;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18476: نقل MainActivity$startMap$17 حرفيًا من smali tree175 (نصف startMap الثاني)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap17Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityStartMap17Source(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        WaLink waLink = WaLink.INSTANCE;
        String name = RiderProfile.INSTANCE.name(this.this$0);
        if (name == null) {
            name = "";
        }
        String waUrl = waLink.waUrl(phone, name);
        Log.i("RiderOfflineMap",
                "peek-whatsapp number=" + WaLink.INSTANCE.waNum(phone));
        if (waUrl != null) {
            // runCatching في الأصل بُسّطت لtry/catch مكافئة
            try {
                this.this$0.startActivity(new Intent(
                        "android.intent.action.VIEW", Uri.parse(waUrl)));
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
