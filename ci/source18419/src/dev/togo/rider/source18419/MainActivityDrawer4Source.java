package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MenuDrawer;
import kotlin.Unit;

/** 18473: نقل MainActivity$drawer$4 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityDrawer4Source extends Lambda implements Function0 {
    public final MenuDrawer $drawer;
    public final MainActivity this$0;

    protected MainActivityDrawer4Source(MenuDrawer drawer, MainActivity this_0) {
        super(0);
        this.$drawer = drawer;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        this.$drawer.close();
        MainActivity.access$openProfile(this.this$0);
        return Unit.INSTANCE;
    }
}
