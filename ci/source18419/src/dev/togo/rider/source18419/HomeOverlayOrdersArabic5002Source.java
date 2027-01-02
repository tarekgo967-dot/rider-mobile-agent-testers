package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Typeface;
import dev.togo.rider.offlinemap.HomeOverlay;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18468: نقل HomeOverlay$ordersArabic500$2 حرفيًا (خط fonts/OrdersArabic-500.ttf،
 * وفشله null بtry/catch مكافئ لrunCatching)؛ الغلاف رُفع
 * علمه وكونستركتوره إلى public فقط، وthis$0/$context
 * public لعبور الباكدجة. */
public class HomeOverlayOrdersArabic5002Source extends Lambda implements Function0 {
    public final HomeOverlay this$0;
    public final Context $context;

    protected HomeOverlayOrdersArabic5002Source(HomeOverlay homeOverlay, Context context) {
        super(0);
        this.this$0 = homeOverlay;
        this.$context = context;
    }

    public final Typeface invoke() {
        try {
            return Typeface.createFromAsset(this.$context.getAssets(),
                    "fonts/OrdersArabic-500.ttf");
        } catch (Throwable th) {
            return null;
        }
    }

    @Override
    public Object invoke() {
        return invoke();
    }
}
