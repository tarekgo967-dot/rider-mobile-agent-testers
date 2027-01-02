package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class Typefaces {

    private static Typeface bold;
    private static Typeface medium;
    private static Typeface regular;
    private static Typeface semiBold;

    public Typefaces() {
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (regular != null) {
            return;
        }
        regular = load(context, "fonts/OrdersArabic-400.ttf");
        medium = load(context, "fonts/OrdersArabic-500.ttf");
        Typeface loaded = load(context, "fonts/OrdersArabic-600.ttf");
        if (loaded == null) {
            Log.e("RiderFonts", "font-missing"
                    + " path=fonts/OrdersArabic-600.ttf weight=600"
                    + " fallback=medium");
            loaded = null;
        }
        semiBold = loaded;
        bold = load(context, "fonts/OrdersArabic-700.ttf");
    }

    private final Typeface load(Context context, String path) {
        try {
            return Typeface.createFromAsset(context.getAssets(), path);
        } catch (Exception e) {
            Log.e("RiderFonts", "font-missing path=" + path + " text="
                    + e.getMessage());
            return null;
        }
    }

    public final Typeface regular() {
        Typeface typeface = regular;
        if (typeface != null) {
            return typeface;
        }
        Typeface sansSerif = Typeface.SANS_SERIF;
        Intrinsics.checkNotNullExpressionValue(sansSerif, "SANS_SERIF");
        return sansSerif;
    }

    public final Typeface medium() {
        Typeface typeface = medium;
        return typeface == null ? regular() : typeface;
    }

    public final Typeface semiBold() {
        Typeface typeface = semiBold;
        return typeface == null ? medium() : typeface;
    }

    public final Typeface bold() {
        Typeface typeface = bold;
        return typeface == null ? regular() : typeface;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.Typefaces بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.Typefaces INSTANCE = new dev.togo.rider.offlinemap.Typefaces();
}
