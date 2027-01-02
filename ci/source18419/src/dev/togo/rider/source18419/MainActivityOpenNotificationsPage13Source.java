package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openNotifications$page$1$3 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenNotificationsPage13Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityOpenNotificationsPage13Source(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        HomeOverlay homeOverlay;
        homeOverlay = MainActivity.access$getHome$p(this.this$0);
        if (homeOverlay != null) {
            return homeOverlay.bellCentreX();
        }
        return null;
    }
}
