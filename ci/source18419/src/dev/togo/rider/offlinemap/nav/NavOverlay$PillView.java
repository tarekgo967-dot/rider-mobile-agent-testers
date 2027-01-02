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
 * 18463: نقل NavOverlay$PillView (حبة الحالة/البديل في واجهة
 * الملاحة، من الممنوعات شكلًا وأداءً) من smali إلى سورس Java
 * مترجم، نقل حرفي بلا أي تغيير: نفس المقاسات والحشوات والألوان
 * (navy/warn/أبيض) وأيقونة الانعطاف ومحاذاة النص. الغلاف
 * NavOverlay$PillView في smali بنفس الاسم package-private
 * وthis$0 والكونستركتور (NavOverlay, Context) ويرث هذا السورس.
 * jadx فكّ الجسم واتحقق ضد smali tree162.
 */
public final class NavOverlay$PillView extends View {
    private final Paint bg;
    private final Paint fg;
    private final Paint icon;
    private final Paint iconBg;
    private RouteStepView iconStep;
    private boolean navy;
    private String text;
    private Typeface tf;
    protected final NavOverlay this$0;
    private boolean warn;

    private final float iconSize(float d) {
        return d * 24.0f;
    }

        public NavOverlay$PillView(NavOverlay navOverlay, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.this$0 = navOverlay;
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.tf = DEFAULT;
        this.bg = new Paint(1);
        this.fg = new Paint(1);
        this.iconBg = new Paint(1);
        this.icon = new Paint(1);
    }

    public final RouteStepView getIconStep() {
        return this.iconStep;
    }

    public final void setIconStep(RouteStepView routeStepView) {
        this.iconStep = routeStepView;
    }

    public final Typeface getTf() {
        return this.tf;
    }

    public final void setTf(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "<set-?>");
        this.tf = typeface;
    }

    public final boolean getNavy() {
        return this.navy;
    }

    public final void setNavy(boolean z) {
        this.navy = z;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        this.text = str;
        requestLayout();
        invalidate();
    }

    public final boolean getWarn() {
        return this.warn;
    }

    public final void setWarn(boolean z) {
        this.warn = z;
    }

    private final float textSize(float d) {
        if (this.navy) {
            return NavStyle.INSTANCE.altPillTextSp() * d;
        }
        return (this.warn ? 13.0f : 15.0f) * d;
    }

    private final float startPad(float d) {
        return this.navy ? NavStyle.INSTANCE.altPillPadStartDp() * d : 18.0f * d;
    }

    private final float endPad(float d) {
        return this.navy ? NavStyle.INSTANCE.altPillPadEndDp() * d : 18.0f * d;
    }

    private final float heightDp() {
        return this.navy ? NavStyle.INSTANCE.altPillHeightDp() : this.warn ? 22.0f : 34.0f;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float f = getResources().getDisplayMetrics().density;
        this.fg.setTypeface(Typeface.create(this.tf, 1));
        this.fg.setTextSize(textSize(f));
        Paint paint = this.fg;
        String str = this.text;
        if (str == null) {
            str = "";
        }
        float measureText = paint.measureText(str) + startPad(f) + endPad(f);
        if (this.navy) {
            measureText += iconSize(f) + (8.0f * f);
        }
        setMeasuredDimension(View.resolveSize((int) measureText, widthMeasureSpec), View.resolveSize((int) (heightDp() * f), heightMeasureSpec));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = getResources().getDisplayMetrics().density;
        float height = getHeight();
        float f2 = height / 2.0f;
        int i = -1;
        this.bg.setColor(this.navy ? NavStyleSource.PILL_NAVY : this.warn ? NavStyleSource.STATUS_AMBER : -1);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth(), height, f2, f2, this.bg);
        String str = this.text;
        if (str == null) {
            return;
        }
        float width = getWidth() - endPad(f);
        if (this.navy) {
            float iconSize = iconSize(f);
            float width2 = (getWidth() - startPad(f)) - iconSize;
            float f3 = (height - iconSize) / 2.0f;
            this.iconBg.setColor(NavStyleSource.PILL_ICON_BG);
            float f4 = f * 8.0f;
            canvas.drawRoundRect(width2, f3, width2 + iconSize, f3 + iconSize, f4, f4, this.iconBg);
            float f5 = iconSize / 2.0f;
            NavOverlay.drawTurnGlyph$default(this.this$0, canvas, this.iconStep, width2 + f5, f3 + f5, iconSize * 0.78f, false, 32, null);
            width = width2 - f4;
        }
        this.fg.setTypeface(Typeface.create(this.tf, 1));
        this.fg.setTextSize(textSize(f));
        Paint paint = this.fg;
        if (!this.navy && !this.warn) {
            i = -15785416;
        }
        paint.setColor(i);
        this.fg.setTextAlign(this.navy ? Paint.Align.RIGHT : Paint.Align.CENTER);
        float descent = f2 - ((this.fg.descent() + this.fg.ascent()) / 2.0f);
        if (!this.navy) {
            width = getWidth() / 2.0f;
        }
        canvas.drawText(str, width, descent, this.fg);
    }
}
