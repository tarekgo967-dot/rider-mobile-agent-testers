package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/** 18473: نقل MainActivity$notificationPanel$4 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityNotificationPanel4Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityNotificationPanel4Source(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(boolean on) {
        HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
        if (home != null) {
            home.setBellActive(on);
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke(((Boolean) a0).booleanValue());
        return Unit.INSTANCE;
    }
}
