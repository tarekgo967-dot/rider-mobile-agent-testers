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
 * 18463: نقل NavOverlay$BannerView (بانر إرشاد الملاحة، واجهة
 * ملاحة من الممنوعات شكلًا وأداءً) من smali إلى سورس Java مترجم،
 * نقل حرفي بلا أي تغيير: نفس الألوان والمقاسات والنصوص ولفّ
 * الإرشاد وزر الإغلاق وأيقونة الانعطاف/الوصول. الغلاف
 * NavOverlay$BannerView في smali بنفس الاسم package-private
 * وthis$0 والكونستركتور (NavOverlay, Context) ويرث هذا السورس؛
 * الرئيسي NavOverlay نفسه لا ينقل في هذا البناء. jadx فكّ الجسم
 * واتحقق ضد smali tree162؛ apply فشلت في jadx فأُعيد بناؤها من
 * smali حرفيًا، وdigitsFace عبر access$getDigitsFace$p كما في
 * smali لا الوصول المباشر في jadx.
 */
public final class NavOverlay$BannerView extends View {
    private boolean arrived;
    private final Paint bg;
    private final Paint closeDisc;
    private final RectF closeRect;
    private final Paint disc;
    private String distance;
    private final Paint iconTile;
    private String instruction;
    private Function0 onClose;
    private RouteStepView step;
    private final Paint stroke;
    private final Paint text;
    private Typeface tf;
    protected final NavOverlay this$0;

        public NavOverlay$BannerView(NavOverlay navOverlay, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.this$0 = navOverlay;
        Paint paint = new Paint(1);
        paint.setColor(NavStyleSource.CLOSE_DISC);
        this.closeDisc = paint;
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.tf = DEFAULT;
        this.bg = new Paint(1);
        this.disc = new Paint(1);
        this.iconTile = new Paint(1);
        this.text = new Paint(1);
        this.stroke = new Paint(1);
        this.distance = "";
        this.instruction = "";
        this.closeRect = new RectF();
    }

    public final Typeface getTf() {
        return this.tf;
    }

    public final void setTf(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "<set-?>");
        this.tf = typeface;
    }

    public final Function0 getOnClose() {
        return this.onClose;
    }

    public final void setOnClose(Function0 function0) {
        this.onClose = function0;
    }

    public final String currentDistance() {
        return this.distance;
    }

    public final String currentInstruction() {
        return this.instruction;
    }

    public final void apply(NavState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.distance = s.getArrived() ? "\u0648\u0635\u0644\u062a"
                : NavFormat.INSTANCE.distance(s.getDistanceToManeuver());
        String str;
        if (s.getArrived()) {
            String customer = s.getCustomer();
            String trimmed = customer == null ? null
                    : StringsKt.trim((CharSequence) customer).toString();
            if (trimmed != null
                    && StringsKt.isBlank((CharSequence) trimmed)) {
                trimmed = null;
            }
            str = trimmed == null ? "\u0627\u0644\u0639\u0645\u064a\u0644" : trimmed;
        } else if (s.getFallback()) {
            str = "\u0627\u062a\u062c\u0647 \u0646\u062d\u0648 \u0645\u0648\u0642\u0639 "
                    + "\u0627\u0644\u0639\u0645\u064a\u0644 (\u0645\u0644\u0627\u062d\u0629 "
                    + "\u062a\u0642\u0631\u064a\u0628\u064a\u0629)";
        } else {
            RouteStepView step = s.getStep();
            String instruction = step == null ? null
                    : NavFormat.INSTANCE.instructionWithRoad(step)
                            .replace("\u0641\u064a \u0646\u0647\u0627\u064a\u0629 "
                                    + "\u0627\u0644\u0637\u0631\u064a\u0642\u060c ", "");
            str = instruction == null ? "" : instruction;
        }
        this.instruction = str;
        this.step = s.getStep();
        this.arrived = s.getArrived();
        setContentDescription((CharSequence) ("\u0625\u0631\u0634\u0627\u062f "
                + "\u0627\u0644\u0645\u0644\u0627\u062d\u0629: " + this.distance
                + " \u2014 " + this.instruction));
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = getResources().getDisplayMetrics().density;
        float width = getWidth();
        float height = getHeight();
        float bannerRadiusDp = NavStyle.INSTANCE.bannerRadiusDp() * f;
        this.bg.setColor(-15785416);
        canvas.drawRoundRect(0.0f, 0.0f, width, height, bannerRadiusDp, bannerRadiusDp, this.bg);
        float bannerPadVDp = NavStyle.INSTANCE.bannerPadVDp() * f;
        float bannerPadHDp = NavStyle.INSTANCE.bannerPadHDp() * f;
        float f2 = 34.0f * f;
        float f3 = (height - f2) / 2.0f;
        float f4 = bannerPadHDp + f2;
        this.closeRect.set(bannerPadHDp, f3, f4, f3 + f2);
        canvas.drawCircle(this.closeRect.centerX(), this.closeRect.centerY(), f2 / 2.0f, this.closeDisc);
        this.stroke.setColor(-1);
        this.stroke.setStyle(Paint.Style.FILL);
        this.stroke.setTypeface(this.tf);
        this.stroke.setTextSize(16.0f * f);
        this.stroke.setTextAlign(Paint.Align.CENTER);
        canvas.drawText("✕", this.closeRect.centerX(), this.closeRect.centerY() - ((this.stroke.descent() + this.stroke.ascent()) / 2.0f), this.stroke);
        float bannerIconDp = NavStyle.INSTANCE.bannerIconDp() * f;
        float f5 = (width - bannerPadHDp) - bannerIconDp;
        float f6 = (height - bannerIconDp) / 2.0f;
        this.iconTile.setColor(this.arrived ? -15368131 : -890341);
        float bannerIconRadiusDp = NavStyle.INSTANCE.bannerIconRadiusDp() * f;
        canvas.drawRoundRect(f5, f6, f5 + bannerIconDp, f6 + bannerIconDp, bannerIconRadiusDp, bannerIconRadiusDp, this.iconTile);
        if (this.arrived) {
            float f7 = bannerIconDp / 2.0f;
            NavOverlay.drawArriveGlyph$default(this.this$0, canvas, f5 + f7, f6 + f7, bannerIconDp * 0.42f, false, 16, null);
        } else {
            float f8 = bannerIconDp / 2.0f;
            NavOverlay.drawTurnGlyph$default(this.this$0, canvas, this.step, f5 + f8, f6 + f8, f * 42.0f, false, 32, null);
        }
        float f9 = 14.0f * f;
        float f10 = f4 + f9;
        float f11 = f5 - f9;
        this.text.setTypeface(NavOverlay.access$getDigitsFace$p(this.this$0));
        this.text.setTextLocale(Locale.US);
        this.text.setColor(-1);
        this.text.setTextSize(NavStyle.INSTANCE.distanceTextSp() * f);
        this.text.setTextAlign(Paint.Align.RIGHT);
        float textSize = this.text.getTextSize() * 0.85f;
        float f12 = 0.29375f * textSize;
        float instructionLineDp = NavStyle.INSTANCE.instructionLineDp() * f;
        NavStyle.INSTANCE.instructionTextSp();
        float f13 = instructionLineDp * 0.0f;
        float instructionTextSp = NavStyle.INSTANCE.instructionTextSp() * f;
        float textSize2 = this.text.getTextSize();
        Typeface typeface = this.text.getTypeface();
        this.text.setTypeface(this.tf);
        this.text.setTextSize(instructionTextSp);
        float min = Math.min(-this.text.getFontMetrics().ascent, instructionTextSp * 0.82f);
        List wrapWith = wrapWith(this.text, this.instruction, f11 - f10);
        this.text.setTextSize(textSize2);
        this.text.setTypeface(typeface);
        float coerceAtLeast = RangesKt.coerceAtLeast((height - (((textSize + f12) + f13) + (instructionLineDp * wrapWith.size()))) / 2.0f, bannerPadVDp * 0.5f) + textSize;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) this.distance, ' ', 0, false, 6, (Object) null);
        if (indexOf$default < 0) {
            canvas.drawText(this.distance, f11, coerceAtLeast, this.text);
        } else {
            String substring = this.distance.substring(0, indexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String substring2 = this.distance.substring(indexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            float measureText = this.text.measureText(substring);
            this.text.setTypeface(this.tf);
            float measureText2 = this.text.measureText(substring2);
            this.text.setTypeface(NavOverlay.access$getDigitsFace$p(this.this$0));
            this.text.setTextAlign(Paint.Align.LEFT);
            float f14 = f11 - measureText;
            canvas.drawText(substring, f14, coerceAtLeast, this.text);
            this.text.setTypeface(this.tf);
            canvas.drawText(substring2, f14 - measureText2, coerceAtLeast, this.text);
            this.text.setTextAlign(Paint.Align.CENTER);
        }
        this.text.setTypeface(this.tf);
        this.text.setTextSize(NavStyle.INSTANCE.instructionTextSp() * f);
        this.text.setColor(NavStyleSource.INSTRUCTION_TEXT);
        this.text.setTextAlign(Paint.Align.RIGHT);
        float instructionLineDp2 = NavStyle.INSTANCE.instructionLineDp() * f;
        float f15 = coerceAtLeast + f12 + f13 + min;
        Iterator it = wrapWith.iterator();
        while (it.hasNext()) {
            canvas.drawText((String) it.next(), f11, f15, this.text);
            f15 += instructionLineDp2;
        }
    }

    public final int heightFor(int viewWidth, float basePx) {
        float f = getResources().getDisplayMetrics().density;
        float bannerPadHDp = NavStyle.INSTANCE.bannerPadHDp() * f;
        float f2 = 14.0f * f;
        float coerceAtLeast = RangesKt.coerceAtLeast((viewWidth - (((34.0f * f) + bannerPadHDp) + f2)) - ((bannerPadHDp + (NavStyle.INSTANCE.bannerIconDp() * f)) + f2), 1.0f);
        Paint paint = new Paint(1);
        paint.setTypeface(this.tf);
        paint.setTextSize(NavStyle.INSTANCE.instructionTextSp() * f);
        paint.setTextLocale(Locale.US);
        return (int) (basePx + (wrapWith(paint, this.instruction, coerceAtLeast).size() > 1 ? f * 12.0f : 0.0f));
    }

    private final List wrapWith(Paint p, String value, float maxWidth) {
        int i;
        String str = value;
        if (str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        if (p.measureText(value) <= maxWidth) {
            return CollectionsKt.listOf(value);
        }
        List split$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
        int size = split$default.size();
        int i2 = 0;
        do {
            i = i2;
            if (i2 >= size) {
                break;
            }
            i2++;
        } while (p.measureText(CollectionsKt.joinToString$default(split$default.subList(0, i2), " ", null, null, 0, null, null, 62, null)) <= maxWidth);
        if (i == 0) {
            int breakText = p.breakText(value, true, maxWidth - p.measureText("…"), null);
            if (breakText > 0) {
                String substring = value.substring(0, breakText);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                return CollectionsKt.listOf(StringsKt.trimEnd((CharSequence) substring).toString() + "…");
            }
            return CollectionsKt.emptyList();
        }
        String joinToString$default = CollectionsKt.joinToString$default(split$default.subList(0, i), " ", null, null, 0, null, null, 62, null);
        String joinToString$default2 = CollectionsKt.joinToString$default(split$default.subList(i, split$default.size()), " ", null, null, 0, null, null, 62, null);
        if (p.measureText(joinToString$default2) > maxWidth) {
            int breakText2 = p.breakText(joinToString$default2, true, maxWidth - p.measureText("…"), null);
            if (breakText2 > 0) {
                String substring2 = joinToString$default2.substring(0, breakText2);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                joinToString$default2 = StringsKt.trimEnd((CharSequence) substring2).toString() + "…";
            } else {
                joinToString$default2 = "";
            }
        }
        return joinToString$default2.length() == 0 ? CollectionsKt.listOf(joinToString$default) : CollectionsKt.listOf((Object[]) new String[]{joinToString$default, joinToString$default2});
    }

    private final List wrap(String value, float maxWidth) {
        if (value.length() == 0) {
            return CollectionsKt.emptyList();
        }
        if (this.text.measureText(value) <= maxWidth) {
            return CollectionsKt.listOf(value);
        }
        Paint paint = this.text;
        int breakText = paint.breakText(value, true, maxWidth - paint.measureText("…"), null);
        if (breakText <= 0) {
            return CollectionsKt.emptyList();
        }
        String substring = value.substring(0, breakText);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return CollectionsKt.listOf(StringsKt.trimEnd((CharSequence) substring).toString() + "…");
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1 && this.closeRect.contains(event.getX(), event.getY()) && (function0 = this.onClose) != null) {
            function0.invoke();
        }
        return true;
    }
}
