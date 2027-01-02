package dev.togo.rider.source18419;

import android.os.Build;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$8 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage18Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityOpenSettingsPage18Source(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "settings-exact-open tapped");
        if (Build.VERSION.SDK_INT >= 31) {
            MainActivity.access$openSystemScreen(this.this$0, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM", "exact");
        }
        return Unit.INSTANCE;
    }
}
