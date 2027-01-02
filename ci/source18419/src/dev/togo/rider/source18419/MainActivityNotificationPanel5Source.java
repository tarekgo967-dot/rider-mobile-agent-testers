package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;

/** 18473: نقل MainActivity$notificationPanel$5 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityNotificationPanel5Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityNotificationPanel5Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "notification-read-all");
        MainActivity.access$markAllNotificationsRead(this.this$0);
        return Unit.INSTANCE;
    }
}
