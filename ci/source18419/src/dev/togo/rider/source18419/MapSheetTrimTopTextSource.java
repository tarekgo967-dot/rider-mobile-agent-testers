package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/** 18470: نقل MapSheet$TrimTopText حرفيًا (قص أعلى النص
 * بمقدار trimTop: قياس أنقص وترجمة رسم سالبة)؛ الغلاف بنفس
 * الاسم رُفع علمه من package final إلى public final فقط
 * لعبور الباكدجة. فحص context بعد super كما يفرض Java
 * (الأصل قبل super؛ نفس الرفض عند null). */
public class MapSheetTrimTopTextSource extends TextView {
    private int trimTop;

    protected MapSheetTrimTopTextSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getTrimTop() {
        return this.trimTop;
    }

    public final void setTrimTop(int v) {
        this.trimTop = v;
        requestLayout();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec,
            int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.trimTop > 0) {
            setMeasuredDimension(getMeasuredWidth(),
                    RangesKt.coerceAtLeast(
                            getMeasuredHeight() - this.trimTop, 1));
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.trimTop <= 0) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -this.trimTop);
        super.onDraw(canvas);
        canvas.restore();
    }
}
