package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import kotlin.Unit;

/** 18473: نقل MainActivity$tour$4 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityTour4Source extends Lambda implements Function0 {

    protected MainActivityTour4Source() {
        super(0);
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "tour-finished");
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$tour$4 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$tour$4 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$tour$4();
    }
}
