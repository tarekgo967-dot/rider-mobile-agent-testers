package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.ReturnPoint;
import kotlin.Unit;

/** 18473: نقل MainActivity$askReturnPoint$prompt$1$1 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityAskReturnPointPrompt11Source extends Lambda implements Function0 {
    public final ReturnPoint.Point $point;
    public final MainActivity this$0;

    protected MainActivityAskReturnPointPrompt11Source(ReturnPoint.Point point, MainActivity this_0) {
        super(0);
        this.$point = point;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "ret-answer go-now id=" + this.$point.getId());
        MainActivity.access$navToRet(this.this$0);
        return Unit.INSTANCE;
    }
}
