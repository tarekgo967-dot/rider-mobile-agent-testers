package dev.togo.rider.offlinemap.nav;
import dev.togo.rider.source18419.NavStyleSource;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.MotionEvent;
import android.view.View;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.nav.ControlKind;
import dev.togo.rider.offlinemap.nav.HeadingArrow;
import dev.togo.rider.offlinemap.nav.NavFormat;
import dev.togo.rider.offlinemap.nav.NavOverlay;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.offlinemap.nav.NavStation;
import dev.togo.rider.offlinemap.nav.NavStyle;
import dev.togo.rider.offlinemap.nav.RouteStepView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import androidx.core.content.ContextCompat;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/**
 * 18463: نقل NavOverlay$ControlView (أزرار تحكم الملاحة: صوت/
 * سرعة/متابعة/نظرة عامة/إعادة تمركز، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا أي
 * تغيير: نفس اللمس متعدد الأصابع والقياس 0.9689062f والأيقونات
 * والألوان وقوس السرعة والبوصلة. الغلاف NavOverlay$ControlView
 * في smali بنفس الاسم package-private وthis$0 والكونستركتور
 * (NavOverlay, Context) ويرث هذا السورس؛ WhenMappings الأصلي
 * يتيم بعد النقل فيُحذف ويحل محله switch Java بنفس الترتيب.
 * jadx فكّ الجسم واتحقق ضد smali tree162؛ متغير r1 في drawSpeed
 * عيب jadx أُصلح لمتغير toIntOrNull نفسه كما في smali.
 */
public final class NavOverlay$ControlView extends View {
    private final float ICON_DP;
    private boolean active;
    private final Paint bg;
    private GradientDrawable bgDrawable101;
    private int downId101;
    private final Paint fg;
    private Drawable iconCache101;
    private int iconCacheRes101;
    private ControlKind kind;
    private boolean muted;
    private Function0 onTap;
    private final Paint ring;
    private String text;
    private Typeface tf;
    protected final NavOverlay this$0;

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.onTap == null) {
            return true;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.downId101 = event.getPointerId(event.getActionIndex());
            setScaleX(0.9689062f);
            setScaleY(0.9689062f);
            return true;
        }
        if (actionMasked == 5) {
            return true;
        }
        if (actionMasked != 6) {
            int i = this.downId101;
            if (i < 0 || event.getPointerId(event.getActionIndex()) != i) {
                return true;
            }
            if (actionMasked == 1) {
                float x = event.getX();
                float y = event.getY();
                if (x >= -50.0f && y >= -50.0f && x <= getWidth() + 50.0f && y <= getHeight() + 50.0f) {
                    setScaleX(1.0f);
                    setScaleY(1.0f);
                    this.downId101 = -1;
                    performClick();
                    return true;
                }
            } else if (actionMasked == 2) {
                float x2 = event.getX();
                float y2 = event.getY();
                if (x2 >= -50.0f && y2 >= -50.0f && x2 <= getWidth() + 50.0f && y2 <= getHeight() + 50.0f) {
                    setScaleX(0.9689062f);
                    setScaleY(0.9689062f);
                    return true;
                }
            } else if (actionMasked != 3) {
                return true;
            }
        } else if (event.getPointerId(event.getActionIndex()) != this.downId101) {
            return true;
        }
        this.downId101 = -1;
        setScaleX(1.0f);
        setScaleY(1.0f);
        return true;
    }

    @Override
    public boolean performClick() {
        super.performClick();
        Function0 function0 = this.onTap;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

        public NavOverlay$ControlView(NavOverlay navOverlay, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.this$0 = navOverlay;
        this.kind = ControlKind.MUTE;
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.tf = DEFAULT;
        this.text = "0";
        this.bg = new Paint(1);
        this.fg = new Paint(1);
        this.ring = new Paint(1);
        float f = getContext().getResources().getDisplayMetrics().density;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-1);
        this.bgDrawable101 = gradientDrawable;
        setBackground(gradientDrawable);
        setElevation(4.0f * f);
        this.downId101 = -1;
        this.ICON_DP = 20.0f;
    }

    public final ControlKind getKind() {
        return this.kind;
    }

    public final void setKind(ControlKind controlKind) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(controlKind, "<set-?>");
        this.kind = controlKind;
        if (controlKind == ControlKind.MUTE) {
            str = "صوت التوجيه";
            z = true;
        } else if (controlKind == ControlKind.SPEED) {
            str = "السرعة";
            z = false;
        } else {
            str = "الملاحة";
            z = true;
        }
        setContentDescription(str);
        setClickable(z);
        setFocusable(z);
        GradientDrawable gradientDrawable = this.bgDrawable101;
        if (gradientDrawable != null) {
            if (controlKind != ControlKind.SPEED) {
                setBackground(gradientDrawable);
            } else {
                int i = (int) (1.18f * getResources().getDisplayMetrics().density);
                setBackground(new InsetDrawable((Drawable) this.bgDrawable101, i, i, i, i));
            }
        }
    }

    public final Typeface getTf() {
        return this.tf;
    }

    public final void setTf(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "<set-?>");
        this.tf = typeface;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final void setMuted(boolean z) {
        this.muted = z;
        invalidate();
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean z) {
        this.active = z;
        GradientDrawable gradientDrawable = this.bgDrawable101;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(z ? -890341 : -1);
        }
        invalidate();
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.text = value;
        invalidate();
    }

    public final Function0 getOnTap() {
        return this.onTap;
    }

    public final void setOnTap(Function0 function0) {
        this.onTap = function0;
    }

    private final void drawIcon(Canvas canvas, int res, float cx, float cy, float sideDp, float d, int color) {
        Drawable drawable;
        Drawable drawable2;
        if (this.iconCacheRes101 != res || (drawable2 = this.iconCache101) == null) {
            this.iconCacheRes101 = res;
            drawable = ContextCompat.getDrawable(getContext(), res);
            this.iconCache101 = drawable;
        } else {
            drawable = drawable2;
        }
        if (drawable == null) {
            return;
        }
        float f = (sideDp * d) / 2.0f;
        drawable.setBounds((int) (cx - f), (int) (cy - f), (int) (cx + f), (int) (cy + f));
        drawable.setTint(color);
        drawable.draw(canvas);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = getResources().getDisplayMetrics().density;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(width, height);
        this.bg.setColor(this.active ? -890341 : -1);
        Paint paint = this.bg;
        if (this.kind == ControlKind.SPEED) {
            min *= 0.94610167f;
        }
        canvas.drawCircle(width, height, min, paint);
        if (isFocused()) {
            Paint paint2 = this.ring;
            paint2.setColor(-890341);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(3.0f * f);
            canvas.drawCircle(width, height, min - (1.5f * f), paint2);
        }
        switch (this.kind) {
            case MUTE:
                drawSpeaker(canvas, width, height, min * 0.45f, f);
                return;
            case SPEED:
                drawSpeed(canvas, width, height, min, f);
                return;
            case FOLLOW:
                drawFollow(canvas, width, height, min * 0.55f, f);
                return;
            case OVERVIEW:
                drawOverview(canvas, width, height, min * 0.55f, f);
                return;
            case RECENTER:
                drawRecenter(canvas, width, height, min * 0.55f, f);
                return;
            default:
                return;
        }
    }

    private final void drawSpeaker(Canvas canvas, float cx, float cy, float size, float d) {
        drawIcon(canvas, this.muted ? R.drawable.ic_nav_muted : R.drawable.ic_nav_speaker, cx, cy, this.ICON_DP, d, this.muted ? NavStyleSource.MUTED_RED : -15656921);
    }

    private int speedValue() {
        Integer value = StringsKt.toIntOrNull(this.text);
        return value != null ? value.intValue() : 0;
    }

    private final void drawSpeed(Canvas canvas, float cx, float cy, float radius, float d) {
        float f = d * 0.78571427f;
        float f2 = 24.0f * f;
        float f3 = 5.0f * f;
        this.ring.setColor(-890341);
        this.ring.setStyle(Paint.Style.STROKE);
        this.ring.setStrokeWidth(f3);
        this.ring.setStrokeCap(Paint.Cap.ROUND);
        this.ring.setColor(-1906448);
        canvas.drawCircle(cx, cy, f2, this.ring);
        this.ring.setColor(-890341);
        canvas.drawArc(new RectF(cx - f2, cy - f2, cx + f2, f2 + cy), -90.0f, (RangesKt.coerceIn(speedValue(), 0, 100) / 100.0f) * 360.0f, false, this.ring);
        this.fg.setColor(-15656921);
        this.fg.setTypeface(Typeface.create(this.tf, 1));
        this.fg.setTextSize(16.0f * f);
        this.fg.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(this.text, cx, (3.0f * f) + cy, this.fg);
        this.fg.setTypeface(Typeface.create(this.tf, 0));
        this.fg.setTextSize(8.0f * f);
        this.fg.setColor(-1508829145);
        canvas.drawText("كم/س", cx, cy + (f * 14.0f), this.fg);
    }

    private final void drawFollow(Canvas canvas, float cx, float cy, float size, float d) {
        drawIcon(canvas, R.drawable.ic_nav_arrow, cx, cy, 20.0f, d, this.active ? -1 : -15656921);
    }

    private final void drawOverview(Canvas canvas, float cx, float cy, float size, float d) {
        drawIcon(canvas, (this.active || Nav053.navPaused101) ? R.drawable.ic_nav_fit : R.drawable.ic_nav_arrow, cx, cy, this.ICON_DP, d, this.active ? -1 : -15656921);
    }

    private final void drawRecenter(Canvas canvas, float cx, float cy, float size, float d) {
        this.fg.setColor(-15656921);
        this.fg.setStyle(Paint.Style.STROKE);
        this.fg.setStrokeWidth(2.2f * d);
        this.fg.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawCircle(cx, cy, 0.62f * size, this.fg);
        canvas.drawCircle(cx, cy, 0.2f * size, this.fg);
        for (int i = 0; i < 4; i++) {
            double radians = Math.toRadians((i * 90) + 45);
            double d2 = size;
            double d3 = 0.74f;
            canvas.drawLine(((float) (Math.cos(radians) * d2 * d3)) + cx, ((float) (Math.sin(radians) * d2 * d3)) + cy, ((float) (Math.cos(radians) * d2)) + cx, cy + ((float) (Math.sin(radians) * d2)), this.fg);
        }
        this.fg.setStyle(Paint.Style.FILL);
    }

    private final void drawCompass(Canvas canvas, float cx, float cy, float size, float d) {
        this.fg.setColor(-15656921);
        this.fg.setStyle(Paint.Style.FILL);
        Path path = new Path();
        path.moveTo(cx, cy - size);
        float f = 0.5f * size;
        float f2 = (0.6f * size) + cy;
        path.lineTo(cx + f, f2);
        path.lineTo(cx, cy + (size * 0.25f));
        path.lineTo(cx - f, f2);
        path.close();
        canvas.drawPath(path, this.fg);
    }
}
