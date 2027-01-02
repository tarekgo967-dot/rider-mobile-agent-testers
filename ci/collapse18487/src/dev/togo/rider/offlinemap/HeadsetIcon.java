package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\010\002\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\010\000\030\0002\0020\001B\r\022\006\020\002\032\0020\003\u00a2\006\002\020\004J\020\020\007\032\0020\0102\006\020\t\032\0020\nH\024R\016\020\005\032\0020\006X\u0082\004\u00a2\006\002\n\000\u00a8\006\013"}, d2 = {"Ldev/togo/rider/offlinemap/HeadsetIcon;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "stroke", "Landroid/graphics/Paint;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_release"})
public final class HeadsetIcon extends android.view.View {

    public final android.graphics.Paint stroke;

    public static void checkContext18483(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(
                context, "context");
    }

    public HeadsetIcon(android.content.Context context) {
        super(context);
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(getResources().getDisplayMetrics().density
                * 1.9f * 0.9f);
        paint.setColor(android.graphics.Color.parseColor("#8A4B12"));
        paint.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        this.stroke = paint;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    protected void onDraw(android.graphics.Canvas a0) {
        dev.togo.rider.source18419.RemainingSmall18482Source.HeadsetIconSmall.onDraw(this, a0);
        return;
    }
}
