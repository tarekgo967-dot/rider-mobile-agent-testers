package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import kotlin.Unit;

/** 18473: نقل MainActivity$notificationPanel$2 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityNotificationPanel2Source extends Lambda implements Function0 {

    protected MainActivityNotificationPanel2Source() {
        super(0);
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "notification-panel closed");
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$notificationPanel$2 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$notificationPanel$2 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$notificationPanel$2();
    }
}
