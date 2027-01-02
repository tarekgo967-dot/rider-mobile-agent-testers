package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Typeface;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class HomeOverlay$ordersArabic500$2 extends Lambda implements Function0<android.graphics.Typeface> {

    public final HomeOverlay this$0;
    public final Context $context;

    public HomeOverlay$ordersArabic500$2(HomeOverlay homeOverlay, Context context) {
        super(0);
        this.this$0 = homeOverlay;
        this.$context = context;
    }

    @Override
    public final android.graphics.Typeface invoke() {
        try {
            return Typeface.createFromAsset(this.$context.getAssets(),
                    "fonts/OrdersArabic-500.ttf");
        } catch (Throwable th) {
            return null;
        }
    }
}
