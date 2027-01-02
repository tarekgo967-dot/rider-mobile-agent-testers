package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationsPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openNotifications$page$1$1 extends Lambda implements Function0 {

    public final NotificationsPage $view;

    public MainActivity$openNotifications$page$1$1(NotificationsPage view) {
        super(0);
        this.$view = view;
    }

    @Override
    public final Object invoke() {
        this.$view.close();
        Log.i("RiderOfflineMap", "notifications-closed");
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
