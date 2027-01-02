package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.SettingsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/** 18472: نقل MainActivity$openSettings$page$1$2 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage12Source extends Lambda implements Function1 {
    public final SettingsPage $it;
    public final MainActivity this$0;

    protected MainActivityOpenSettingsPage12Source(SettingsPage it, MainActivity this$0) {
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
