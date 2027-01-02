package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$notificationPanel$3 extends Lambda implements Function0<java.lang.Integer> {

    public final MainActivity this$0;

    public MainActivity$notificationPanel$3(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final java.lang.Integer invoke() {
        HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
        return home != null ? home.bellCentreX() : null;
    }
}
