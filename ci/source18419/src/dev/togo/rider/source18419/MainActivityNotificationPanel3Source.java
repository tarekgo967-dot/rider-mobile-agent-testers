package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$notificationPanel$3 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityNotificationPanel3Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityNotificationPanel3Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
        return home != null ? home.bellCentreX() : null;
    }
}
