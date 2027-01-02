package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openNotifications$page$1$5 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenNotificationsPage15Source extends Lambda implements Function2 {
    public final MainActivity this$0;

    protected MainActivityOpenNotificationsPage15Source(MainActivity this$0) {
        super(2);
        this.this$0 = this$0;
    }

    public final void invoke(String id, String event) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(event, "event");
        MainActivity.access$markNotification(this.this$0, id, event);
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke((String) a0, (String) a1);
        return Unit.INSTANCE;
    }
}
