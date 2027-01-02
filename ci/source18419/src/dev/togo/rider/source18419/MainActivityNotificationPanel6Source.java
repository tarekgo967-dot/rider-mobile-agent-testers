package dev.togo.rider.source18419;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18473: نقل MainActivity$notificationPanel$6 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityNotificationPanel6Source extends Lambda implements Function1 {

    protected MainActivityNotificationPanel6Source() {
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
    public static dev.togo.rider.offlinemap.MainActivity$notificationPanel$6 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$notificationPanel$6();
    }
}
