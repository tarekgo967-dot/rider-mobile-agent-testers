package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationsPage;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openNotifications$page$1$4 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenNotificationsPage14Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityOpenNotificationsPage14Source(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        NotificationsPage notificationsPage2;
        List emptyList;
        notificationsPage2 = MainActivity.access$getNotificationsPage$p(this.this$0);
        if (notificationsPage2 == null || (emptyList = notificationsPage2.unreadIds()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        Log.i("RiderOfflineMap", "notifications-mark-all count=" + emptyList.size());
        MainActivity mainActivity = this.this$0;
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            MainActivity.access$markNotification(mainActivity, (String) it.next(), "read");
        }
        return Unit.INSTANCE;
    }
}
