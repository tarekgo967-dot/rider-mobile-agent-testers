package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.util.List;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\020\000\n\002\010\002\n\002\020\013\n\000\n\002\020 \n\002\030\002\n\000\010\u00c0\002\030\0002\0020\001B\007\010\002\u00a2\006\002\020\002J\006\020\003\032\0020\004J\014\020\005\032\010\022\004\022\0020\0070\006\u00a8\006\010"}, d2 = {"Ldev/togo/rider/offlinemap/HarnessOrders;", "", "()V", "enabled", "", "rows", "", "Ldev/togo/rider/offlinemap/OrdersPage$Order;", "app_release"})
public final class HarnessOrders {

    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.HarnessOrders INSTANCE = dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall.clinit18483INSTANCE();
    public HarnessOrders() {
        super();
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final boolean enabled() {
        boolean v0 = dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall.enabled(this);
        return v0;
    }
    public final java.util.List rows() {
        java.util.List v0 = dev.togo.rider.source18419.RemainingSmall18482Source.HarnessOrdersSmall.rows(this);
        return v0;
    }
}
