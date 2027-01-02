package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.SettingsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$5 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage15Source extends Lambda implements Function1 {
    public final MainActivity this$0;
    public final SettingsPage $it;

    protected MainActivityOpenSettingsPage15Source(MainActivity this$0, SettingsPage it) {
        super(1);
        this.this$0 = this$0;
        this.$it = it;
    }

    public final void invoke(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (PlaceStore.INSTANCE.activate(this.this$0, key)) {
            SettingsPage.setPlaceStatus$default(this.$it, key, Intrinsics.areEqual(key, "home") ? "المنزل هو الوجهة النشطة" : "العمل هو الوجهة النشطة", false, 4, null);
            Log.i("RiderOfflineMap", "place-activate key=" + key + " ok=true");
            MainActivity.access$renderPlaces(this.this$0, this.$it);
        } else {
            this.$it.setPlaceStatus(key, "احفظ الموقع أولًا", true);
            Log.i("RiderOfflineMap", "place-activate refused key=" + key + " reason=not-saved");
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
