package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.SettingsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$6 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public final class MainActivity$openSettings$page$1$6 extends Lambda implements Function1 {
    public final MainActivity this$0;
    public final SettingsPage $it;

    public MainActivity$openSettings$page$1$6(MainActivity this$0, SettingsPage it) {
        super(1);
        this.this$0 = this$0;
        this.$it = it;
    }

    public final void invoke(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        PlaceStore.INSTANCE.stop(this.this$0);
        SettingsPage.setPlaceStatus$default(this.$it, key, "الاتجاه التلقائي متوقف", false, 4, null);
        Log.i("RiderOfflineMap", "place-stop key=" + key);
        MainActivity.access$renderPlaces(this.this$0, this.$it);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
