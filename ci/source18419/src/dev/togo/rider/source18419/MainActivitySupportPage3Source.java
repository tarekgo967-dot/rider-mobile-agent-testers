package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SupportPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$supportPage$3 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivitySupportPage3Source extends Lambda implements Function0 {
    public final SupportPage $page;
    public final MainActivity this$0;

    protected MainActivitySupportPage3Source(SupportPage page, MainActivity this$0) {
        super(0);
        this.$page = page;
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        this.$page.close();
        MainActivity.access$openOrders(this.this$0);
        return Unit.INSTANCE;
    }
}
