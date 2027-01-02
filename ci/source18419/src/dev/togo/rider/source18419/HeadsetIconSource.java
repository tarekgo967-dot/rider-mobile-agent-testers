package dev.togo.rider.source18419;

/** 18483: نقل كونستركتور HeadsetIcon وحقله stroke حرفيًا من
 * smali tree182 (نفس Paint واللون #8A4B12 والمقاس
 * density*1.9*0.9)؛ الغلاف يرث هذا السورس، وفحص Intrinsics
 * قبل super(context) كما الأصل عبر checkContext18483.
 * onDraw في RemainingSmall18482Source كما 18482. */
public class HeadsetIconSource extends android.view.View {
    public final android.graphics.Paint stroke;

    public static void checkContext18483(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(
                context, "context");
    }

    protected HeadsetIconSource(android.content.Context context) {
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
}
