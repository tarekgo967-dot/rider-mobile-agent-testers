package dev.togo.rider.source18419;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$10 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap10Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityStartMap10Source(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        StringBuilder sb = new StringBuilder();
        int length = phone.length();
        for (int i = 0; i < length; i++) {
            char charAt = phone.charAt(i);
            if (Character.isDigit(charAt) || charAt == '+') {
                sb.append(charAt);
            }
        }
        String digits = sb.toString();
        Intrinsics.checkNotNullExpressionValue(digits, "toString(...)");
        Log.i("RiderOfflineMap",
                "map-card call digits=" + digits.length());
        if (digits.length() > 0) {
            // runCatching في الأصل بُسّطت لtry/catch مكافئة
            try {
                this.this$0.startActivity(new Intent(
                        "android.intent.action.DIAL",
                        Uri.parse("tel:" + digits)));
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
