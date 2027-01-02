package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.AboutPage;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$aboutPage$3 extends Lambda implements Function0 {

    public final AboutPage $page;

    public MainActivity$aboutPage$3(AboutPage page) {
        super(0);
        this.$page = page;
    }

    @Override
    public final Object invoke() {
        this.$page.close();
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
