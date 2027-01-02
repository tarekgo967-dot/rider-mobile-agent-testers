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

/** 18472: نقل MainActivity$openOrders$page$1$8 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenOrdersPage18Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityOpenOrdersPage18Source(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        String str = phone;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt) || charAt == '+') {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        Log.i("RiderOfflineMap", "order-call tapped digits=" + sb2.length());
        if (sb2.length() > 0) {
            MainActivity mainActivity = this.this$0;
            try {
                mainActivity.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + sb2)));
        
            } catch (Throwable th) {
                ResultKt.createFailure(th); // constructor-impl هوية مهملة في الأصل
            }
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
