package dev.togo.rider.offlinemap;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.WaLink;
import dev.togo.rider.source18419.*;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$17 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$startMap$17(MainActivity this_0) {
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
