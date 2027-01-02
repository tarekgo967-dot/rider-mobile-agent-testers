package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openSettings$page$1$2 extends Lambda implements Function1 {

    public final SettingsPage $it;
    public final MainActivity this$0;

    public MainActivity$openSettings$page$1$2(SettingsPage it, MainActivity this$0) {
        super(1);
        this.$it = it;
        this.this$0 = this$0;
    }

    public final void invoke(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt.isBlank(name)) {
            this.$it.setStatus("اكتب الاسم أولًا", true);
            Log.i("RiderOfflineMap", "settings-save-name refused reason=empty");
        } else {
            RiderProfile.INSTANCE.saveName(this.this$0, name);
            SettingsPage.setStatus$default(this.$it, "محفوظ على الجهاز", false, 2, null);
            Log.i("RiderOfflineMap", "settings-save-name len=" + name.length() + " status=saved");
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
