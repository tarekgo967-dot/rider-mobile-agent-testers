package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.ReturnPoint;
import kotlin.Unit;

/** 18473: نقل MainActivity$askReturnPoint$prompt$1$2 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityAskReturnPointPrompt12Source extends Lambda implements Function0 {
    public final ReturnPoint$Point $point;
    public final MainActivity this$0;

    protected MainActivityAskReturnPointPrompt12Source(ReturnPoint$Point point, MainActivity this_0) {
        super(0);
        this.$point = point;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "ret-answer continue id=" + this.$point.getId());
        ReturnPoint.INSTANCE.queue(this.this$0, false);
        if (Nav053.navRunning) {
            this.this$0.nav053NavNext(Nav053.lastDeliveredId);
        }
        return Unit.INSTANCE;
    }
}
