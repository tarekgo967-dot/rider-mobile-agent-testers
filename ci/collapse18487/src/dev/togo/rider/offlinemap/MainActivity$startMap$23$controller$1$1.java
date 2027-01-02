package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$23$controller$1$1 extends Lambda implements Function0<java.lang.Boolean> {

    public final MainActivity this$0;

    public MainActivity$startMap$23$controller$1$1(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final java.lang.Boolean invoke() {
        return Boolean.valueOf(
                MainActivity.access$getResumed$p(this.this$0)
                        && !this.this$0.isFinishing()
                        && !this.this$0.isDestroyed());
    }
}
