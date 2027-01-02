package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openNotifications$page$1$1 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenNotificationsPage11Source extends Lambda implements Function0 {
    public final NotificationsPage $view;

    protected MainActivityOpenNotificationsPage11Source(NotificationsPage view) {
        super(0);
        this.$view = view;
    }

    @Override
    public final Object invoke() {
        this.$view.close();
        Log.i("RiderOfflineMap", "notifications-closed");
        return Unit.INSTANCE;
    }
}
