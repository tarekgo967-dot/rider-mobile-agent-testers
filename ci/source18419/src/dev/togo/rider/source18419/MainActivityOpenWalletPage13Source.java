package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WalletPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openWallet$page$1$3 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenWalletPage13Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityOpenWalletPage13Source(MainActivity this$0) {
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
