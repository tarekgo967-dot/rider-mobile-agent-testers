package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openProfile$page$1$2 extends Lambda implements Function0 {

    public final ProfilePage $it;
    public final MainActivity this$0;

    public MainActivity$openProfile$page$1$2(ProfilePage it, MainActivity this$0) {
        super(0);
        this.$it = it;
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        this.$it.close();
        MainActivity.access$openSettings(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
