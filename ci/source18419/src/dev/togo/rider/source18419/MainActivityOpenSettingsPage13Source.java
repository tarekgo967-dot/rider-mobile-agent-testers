package dev.togo.rider.source18419;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$3 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage13Source extends Lambda implements Function0 {

    protected MainActivityOpenSettingsPage13Source() {
        super(0);
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-pick-image-tapped");
        return Unit.INSTANCE;
    }
}
