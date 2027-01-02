package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openWallet$page$1$3 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$openWallet$page$1$3(MainActivity this$0) {
        super(1);
        this.this$0 = this$0;
    }

    public final void invoke(WalletPage.Period period) {
        Intrinsics.checkNotNullParameter(period, "period");
        MainActivity.access$loadWallet(this.this$0, period);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((WalletPage.Period) a0);
        return Unit.INSTANCE;
    }
}
