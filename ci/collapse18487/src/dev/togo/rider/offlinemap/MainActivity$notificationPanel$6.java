package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$notificationPanel$6 extends Lambda implements Function1 {


    public MainActivity$notificationPanel$6() {
        super(1);
    }

    public final void invoke(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Log.i("RiderOfflineMap", "notification-panel open id=" + id);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$notificationPanel$6 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MainActivity$notificationPanel$6 INSTANCE = new dev.togo.rider.offlinemap.MainActivity$notificationPanel$6();
}
