package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MapSheet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18468: نقل HomeOverlay$5 حرفيًا (طي الشيت: إغلاق الكبسولة إن
 * لم يكن مطويًا، updateLocate، لوج sheet-fold بنفس النص
 * والقيم)؛ الغلاف رُفع علمه وكونستركتوره إلى public فقط،
 * وthis$0 public لعبور الباكدجة. */
public class HomeOverlay5Source extends Lambda implements Function0 {
    public final HomeOverlay this$0;

    protected HomeOverlay5Source(HomeOverlay homeOverlay) {
        super(0);
        this.this$0 = homeOverlay;
    }

    public final void invoke() {
        if (!HomeOverlay.access$getSheet$p(this.this$0).isCollapsed()) {
            HomeOverlay.access$getPeek$p(this.this$0).close();
        }
        HomeOverlay.access$updateLocate(this.this$0);
        MapSheet sheet = HomeOverlay.access$getSheet$p(this.this$0);
        boolean collapsed = sheet.isCollapsed();
        int top = (int) (HomeOverlay.access$getSheet$p(this.this$0).getTop()
                + HomeOverlay.access$getSheet$p(this.this$0)
                        .getTranslationY());
        int offset = HomeOverlay.access$getSheet$p(this.this$0).foldOffset();
        Log.i("RiderOverlay", "sheet-fold collapsed=" + collapsed
                + " top=" + top + " offset=" + offset);
    }

    @Override
    public Object invoke() {
        invoke();
        return Unit.INSTANCE;
    }
}
