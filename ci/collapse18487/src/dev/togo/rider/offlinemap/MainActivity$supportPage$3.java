package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SupportPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$supportPage$3 extends Lambda implements Function0 {

    public final SupportPage $page;
    public final MainActivity this$0;

    public MainActivity$supportPage$3(SupportPage page, MainActivity this$0) {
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
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
