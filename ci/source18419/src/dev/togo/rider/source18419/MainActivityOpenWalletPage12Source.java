package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.WalletPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openWallet$page$1$2 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenWalletPage12Source extends Lambda implements Function0 {
    public final MainActivity this$0;
    public final WalletPage $it;

    protected MainActivityOpenWalletPage12Source(MainActivity this$0, WalletPage it) {
        super(0);
        this.this$0 = this$0;
        this.$it = it;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$loadWallet(this.this$0, this.$it.getCurrentPeriod());
        return Unit.INSTANCE;
    }
}
