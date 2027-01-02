package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.SettingsPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openSettings$page$1$4 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenSettingsPage14Source extends Lambda implements Function2 {
    public final SettingsPage $it;
    public final MainActivity this$0;

    protected MainActivityOpenSettingsPage14Source(SettingsPage it, MainActivity this$0) {
        super(2);
        this.$it = it;
        this.this$0 = this$0;
    }

    public final void invoke(String key, String link) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(link, "link");
        PlaceStore.Place parseLink = PlaceStore.INSTANCE.parseLink(link);
        if (parseLink == null) {
            this.$it.setPlaceStatus(key, "تعذّرت قراءة الإحداثيات من الرابط — تأكد من الاتصال ومن أن الرابط من خرائط جوجل", true);
            Log.i("RiderOfflineMap", "place-save refused key=" + key + " reason=no-coordinates");
            return;
        }
        PlaceStore.INSTANCE.save(this.this$0, key, parseLink);
        SettingsPage.setPlaceStatus$default(this.$it, key, Intrinsics.areEqual(key, "home") ? "تم حفظ المنزل" : "تم حفظ العمل", false, 4, null);
        Log.i("RiderOfflineMap", "place-save key=" + key + " lat=" + parseLink.getLat() + " lng=" + parseLink.getLng());
        MainActivity.access$renderPlaces(this.this$0, this.$it);
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke((String) a0, (String) a1);
        return Unit.INSTANCE;
    }
}
