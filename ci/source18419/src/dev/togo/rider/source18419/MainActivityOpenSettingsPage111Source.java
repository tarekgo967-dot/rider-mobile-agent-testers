package dev.togo.rider.source18419;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$11 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage111Source extends Lambda implements Function0 {

    protected MainActivityOpenSettingsPage111Source() {
        super(0);
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-delete-tapped");
        return Unit.INSTANCE;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$openSettings$page$1$11();
    }
}
