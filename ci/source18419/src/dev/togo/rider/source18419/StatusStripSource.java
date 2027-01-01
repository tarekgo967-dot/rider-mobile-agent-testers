package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import dev.togo.rider.offlinemap.nav.NavStyle;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18453: نقل nav/StatusStrip كاملة من smali إلى سورس Java
 * مترجم (jadx exit 0 متقاطعًا مع smali tree152) بنقل حرفي:
 * نفس المقاسات والألوان وأيقونتي weakFix/offline وقياس النص.
 * واردها NavOverlay فقط ولا صادر.
 */
public class StatusStripSource extends View {
    private final Paint bg;
    private final Paint fg;
    private final float gapDp;
    private final Paint glyph;
    private final float heightDp;
    private final float iconDp;
    private final RectF rect;
    private final Paint shadow;
    private String text;
    private final float textSp;
    private Typeface tf;
    private boolean weakFix;

    public StatusStripSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.weakFix = true;
        this.bg = new Paint(1);
        this.shadow = new Paint(1);
        this.fg = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.glyph = paint;
        this.rect = new RectF();
        this.heightDp = 30.0f;
        this.textSp = 12.5f;
        this.iconDp = 14.0f;
        this.gapDp = 7.0f;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        this.text = str;
        requestLayout();
        invalidate();
    }

    public final boolean getWeakFix() {
        return this.weakFix;
    }

    public final void setWeakFix(boolean z) {
        this.weakFix = z;
        invalidate();
    }

    public final Typeface getTf() {
        return this.tf;
    }

    public final void setTf(Typeface typeface) {
        this.tf = typeface;
        invalidate();
    }

    private final float d() {
        return getResources().getDisplayMetrics().density;
    }

    private final float padH() {
        return d() * 13.0f;
    }

    @Override protected void onMeasure(int widthMeasureSpec,
            int heightMeasureSpec) {
        float d = d();
        this.fg.setTypeface(Typeface.create(this.tf, 0));
        this.fg.setTextSize(this.textSp * d);
        String str = this.text;
        if (str == null) {
            str = "";
        }
        setMeasuredDimension(View.resolveSize((int) (this.fg.measureText(str)
                + (this.iconDp * d) + (this.gapDp * d) + (padH() * 2.0f)),
                widthMeasureSpec),
                View.resolveSize((int) (this.heightDp * d),
                        heightMeasureSpec));
    }

    @Override protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float d = d();
        float width = getWidth();
        float height = getHeight();
        float cy = height / 2.0f;
        String str = this.text;
        if (str == null) {
            return;
        }
        this.shadow.setColor(520819232);
        float dy = d * 2.0f;
        this.rect.set(0.0f, dy, width, height + dy);
        canvas.drawRoundRect(this.rect, cy, cy, this.shadow);
        this.bg.setColor(NavStyle.STATUS_AMBER);
        this.rect.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(this.rect, cy, cy, this.bg);
        float icon = this.iconDp * d;
        float gap = this.gapDp * d;
        this.fg.setTypeface(Typeface.create(this.tf, 0));
        this.fg.setTextSize(this.textSp * d);
        this.fg.setColor(-218103809);
        this.glyph.setColor(-855638017);
        this.glyph.setStrokeWidth(d * 1.35f);
        float iconCx = (width - padH()) - (icon / 2.0f);
        if (this.weakFix) {
            drawWeakFix(canvas, iconCx, cy, icon);
        } else {
            drawOffline(canvas, iconCx, cy, icon);
        }
        this.fg.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText(str, ((width - padH()) - icon) - gap,
                cy - ((this.fg.descent() + this.fg.ascent()) / 2.0f),
                this.fg);
    }

    private final void drawWeakFix(Canvas canvas, float cx, float cy,
            float size) {
        float r = 0.34f * size;
        canvas.drawCircle(cx, cy, r, this.glyph);
        float half = size * 0.5f;
        float inner = r + (0.1f * size);
        canvas.drawLine(cx, cy - half, cx, cy - inner, this.glyph);
        canvas.drawLine(cx, cy + inner, cx, cy + half, this.glyph);
        canvas.drawLine(cx - half, cy, cx - inner, cy, this.glyph);
        canvas.drawLine(cx + inner, cy, cx + half, cy, this.glyph);
        canvas.drawCircle(cx, cy, 0.07f * size, this.glyph);
    }

    private final void drawOffline(Canvas canvas, float cx, float cy,
            float size) {
        float w = 0.92f * size;
        float h = 0.56f * size;
        float left = cx - (w / 2.0f);
        float dy = 0.06f * size;
        float top = (cy - (h / 2.0f)) + dy;
        Path path = new Path();
        float inset = 0.35f * h;
        float startX = left + inset;
        float bottom = top + h;
        path.moveTo(startX, bottom);
        float right = w + left;
        path.lineTo(right - inset, bottom);
        path.quadTo(right, bottom, right, (0.55f * h) + top);
        path.quadTo(right, top, right - (0.45f * h), top);
        path.quadTo(right - (0.75f * h), top, right - (0.85f * h),
                (0.3f * h) + top);
        float small = 0.1f * h;
        path.quadTo((0.2f * h) + left, top + small, small + left,
                (h * 0.5f) + top);
        path.quadTo(left, bottom, startX, bottom);
        canvas.drawPath(path, this.glyph);
        canvas.drawLine(left - dy, bottom + dy, right + dy, top - dy,
                this.glyph);
    }
}
