package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openNotifications$page$1$3 extends Lambda implements Function0<java.lang.Integer> {

    public final MainActivity this$0;

    public MainActivity$openNotifications$page$1$3(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final java.lang.Integer invoke() {
        HomeOverlay homeOverlay;
        homeOverlay = MainActivity.access$getHome$p(this.this$0);
        if (homeOverlay != null) {
            return homeOverlay.bellCentreX();
        }
        return null;
    }
}
