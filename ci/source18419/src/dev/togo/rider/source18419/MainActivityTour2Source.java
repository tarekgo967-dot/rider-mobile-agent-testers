package dev.togo.rider.source18419;

import android.graphics.Rect;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MenuPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/** 18473: نقل MainActivity$tour$2 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityTour2Source extends Lambda implements Function1 {
    public final MainActivity this$0;

    protected MainActivityTour2Source(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final Rect invoke(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!StringsKt.startsWith$default(key, "menu:", false, 2, null)) {
            HomeOverlay home = MainActivity.access$getHome$p(this.this$0);
            return home != null ? home.tourBounds(key) : null;
        }
        String removePrefix = StringsKt.removePrefix(key, (CharSequence) "menu:");
        MenuPage menuPage;
        switch (removePrefix.hashCode()) {
            case -1854767153:
                menuPage = removePrefix.equals("support") ? MenuPage.SUPPORT : null;
                break;
            case -1008770331:
                menuPage = removePrefix.equals("orders") ? MenuPage.ORDERS : null;
                break;
            case -795192327:
                menuPage = removePrefix.equals("wallet") ? MenuPage.WALLET : null;
                break;
            case -309425751:
                menuPage = removePrefix.equals("profile") ? MenuPage.PROFILE : null;
                break;
            default:
                menuPage = null;
                break;
        }
        if (menuPage == null) {
            return null;
        }
        return MainActivity.access$drawer(this.this$0).rowBounds(menuPage);
    }

    @Override
    public Object invoke(Object a0) {
        return invoke((String) a0);
    }
}
