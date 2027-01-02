package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$renderStops$2 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityRenderStops2Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityRenderStops2Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
        return Boolean.valueOf(home != null && home.foldSheet());
    }
}
