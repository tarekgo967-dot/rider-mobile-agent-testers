package dev.togo.rider.offlinemap;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$18 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$startMap$18(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        String replace = new Regex("[^0-9+]").replace(phone, "");
        Log.i("RiderOfflineMap", "peek-call phone=" + replace);
        if (replace.length() > 0) {
            // runCatching في الأصل بُسّطت لtry/catch مكافئة
            try {
                this.this$0.startActivity(new Intent(
                        "android.intent.action.DIAL",
                        Uri.parse("tel:" + replace)));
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
