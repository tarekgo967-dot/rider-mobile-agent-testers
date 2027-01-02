package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SettingsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$9 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage19Source extends Lambda implements Function0 {
    public final MainActivity this$0;
    public final SettingsPage $it;

    protected MainActivityOpenSettingsPage19Source(MainActivity this$0, SettingsPage it) {
        super(0);
        this.this$0 = this$0;
        this.$it = it;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$refreshAlarmPermissions(this.this$0, this.$it);
        return Unit.INSTANCE;
    }
}
