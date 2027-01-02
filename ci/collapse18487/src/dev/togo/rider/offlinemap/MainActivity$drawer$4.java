package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MenuDrawer;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$drawer$4 extends Lambda implements Function0 {

    public final MenuDrawer $drawer;
    public final MainActivity this$0;

    public MainActivity$drawer$4(MenuDrawer drawer, MainActivity this_0) {
        super(0);
        this.$drawer = drawer;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        this.$drawer.close();
        MainActivity.access$openProfile(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
