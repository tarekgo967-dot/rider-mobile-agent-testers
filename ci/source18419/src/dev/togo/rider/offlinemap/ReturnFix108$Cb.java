package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.SmallUnits18427View;

import dev.togo.rider.offlinemap.LocationSource;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;

/** 18450: ReturnFix108$Cb مفوّض أصلًا إلى SmallUnits18427View.Cb. */
public class ReturnFix108$Cb implements Function1 {
    private final LocationSource$Fix[] holder;
    private final CountDownLatch latch;

    public ReturnFix108$Cb(CountDownLatch latch,
                                LocationSource$Fix[] holder {
        this.latch = latch;
        this.holder = holder;
    }

    @Override public Object invoke(Object value) {
        return new SmallUnits18427View.Cb(latch, holder).invoke(value);
    }
}
