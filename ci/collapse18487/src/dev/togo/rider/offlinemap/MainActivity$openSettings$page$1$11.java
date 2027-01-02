package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openSettings$page$1$11 extends Lambda implements Function0 {


    public MainActivity$openSettings$page$1$11() {
        super(0);
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-delete-tapped");
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11 بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11 INSTANCE = new dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11();
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
