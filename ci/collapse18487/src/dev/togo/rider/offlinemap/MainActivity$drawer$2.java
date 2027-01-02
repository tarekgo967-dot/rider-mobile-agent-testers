package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MenuPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$drawer$2 extends Lambda implements Function1 {

    public final MainActivity this$0;

    public MainActivity$drawer$2(MainActivity this_0) {
        super(1);
        this.this$0 = this_0;
    }

    public final void invoke(MenuPage target) {
        Intrinsics.checkNotNullParameter(target, "target");
        Log.i("RiderOfflineMap", "drawer-page=" + target.name() + " open=" + target.getOpen());
        switch (dev.togo.rider.offlinemap.MainActivity$drawer$2$WhenMappings
                .$EnumSwitchMapping$0[target.ordinal()]) {
            case 1:
                MainActivity.access$openAssignments(this.this$0);
                break;
            case 2:
                MainActivity.access$openOrders(this.this$0);
                break;
            case 3:
                MainActivity.access$openWallet(this.this$0);
                break;
            case 4:
                MainActivity.access$openAccount(this.this$0);
                break;
            case 5:
                MainActivity.access$aboutPage(this.this$0).open();
                break;
            case 6:
                MainActivity.access$destSheet(this.this$0).show();
                break;
            case 7:
                MainActivity.access$openSupport(this.this$0);
                break;
            case 8:
                MainActivity.access$openProfile(this.this$0);
                break;
            case 9:
                MainActivity.access$openSettings(this.this$0);
                break;
            default:
                break;
        }
    }

    @Override
    public Object invoke(Object a0) {
        invoke((MenuPage) a0);
        return Unit.INSTANCE;
    }
}
