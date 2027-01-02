package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openSettings$page$1$9 extends Lambda implements Function0 {

    public final MainActivity this$0;
    public final SettingsPage $it;

    public MainActivity$openSettings$page$1$9(MainActivity this$0, SettingsPage it) {
        super(0);
        this.this$0 = this$0;
        this.$it = it;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$refreshAlarmPermissions(this.this$0, this.$it);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
