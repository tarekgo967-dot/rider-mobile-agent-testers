package dev.togo.rider.source18419;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import dev.togo.rider.offlinemap.MapSheet;
import kotlin.jvm.internal.Intrinsics;

/** 18470: نقل MapSheet$showNext$detScroll$1$2 حرفيًا
 * (مخطط دائري الزوايا بنصف قطر dp(18) عبر access$dp في
 * الرئيسي). بلا مراجع خارج ملفه في tree169 (ميت لكن محفوظ).
 * الغلاف بنفس الاسم وكونستركتوره رُفع علمه public فقط،
 * وthis$0 public final لعبور الباكدجة. */
public class MapSheetShowNextDetScroll12Source
        extends ViewOutlineProvider {
    public final MapSheet this$0;

    protected MapSheetShowNextDetScroll12Source(MapSheet this0) {
        this.this$0 = this0;
    }

    @Override
    public void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        int width = view.getWidth();
        int height = view.getHeight();
        outline.setRoundRect(0, 0, width, height,
                MapSheet.access$dp(this.this$0, 18));
    }
}
