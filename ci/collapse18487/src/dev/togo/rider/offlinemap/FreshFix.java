package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.source18419.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class FreshFix implements Function1 {

    private volatile LocationSource.Fix fix;
    private final CountDownLatch latch = new CountDownLatch(1);

    public FreshFix() {}

    public final LocationSource.Fix await() {
        try {
            latch.await(12000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        return fix;
    }

    @Override public Object invoke(Object value) {
        fix = (LocationSource.Fix) value;
        latch.countDown();
        return Unit.INSTANCE;
    }
}
