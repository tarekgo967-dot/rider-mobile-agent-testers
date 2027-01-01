package dev.togo.rider.source18419;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.UpdateCardContent;
import dev.togo.rider.offlinemap.UpdateCardView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/**
 * 18443: نقل وحدة UpdateCardView$CanvasView كاملة (مع Tokens) من smali
 * إلى سورس Java مترجم، تكافؤ سطر بسطر: نفس الألوان والخطوط والمقاسات
 * (Tokens حرفيًا) ونفس layoutCard/onDraw/wrap/clamp/fitDetail ولوج
 * update-card-measure. الغلاف smali UpdateCardView$CanvasView يرث
 * UpdateCardCanvasSource وبيحتفظ بالكونستركتور بنفس التوقيع؛ Tokens
 * القديمة في smali اتحذفت لأن مرجعها الوحيد كان الجسم القديم.
 * press$lambda$6$lambda$5 بنفس التوقيع (الباراميتر CanvasView).
 */
public class UpdateCardCanvasSource extends View {
    private RectF buttonBounds;
    private final Paint buttonPaint;
    private RectF cardBounds;
    private float cardHeight;
    private float cardTop;
    private UpdateCardContent content;
    private List detailLines;
    private final Paint detailPaint;
    private final Paint digitsPaint;
    private final int error;
    private final Paint fillPaint;
    private final int ink;
    private final Rect inkBox;
    private String lastMeasureKey;
    private List lines;
    private final int muted;
    private final int navy;
    private Function1 onButtonRect;
    private final int orange;
    private final int orangePressed;
    private float pressAmount;
    private ValueAnimator pressAnimator;
    private final Paint shadowPaint;
    private final Paint strokePaint;
    private final Paint titlePaint;
    private final int track;

    public UpdateCardCanvasSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.navy = Color.rgb(17, 24, 39);
        this.orange = Color.rgb(242, 106, 27);
        this.orangePressed = Color.rgb(198, 80, 16);
        this.ink = -1;
        int rgb = Color.rgb(166, 180, 200);
        this.muted = rgb;
        this.error = Color.rgb(252, 165, 165);
        this.track = Color.rgb(58, 78, 100);
        Paint paint = new Paint(1);
        paint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        paint.setTextLocale(Locale.US);
        this.digitsPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setTypeface(Typefaces.INSTANCE.regular());
        paint2.setTextSize(sp(Tokens.TITLE_SP));
        paint2.setColor(-1);
        this.titlePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTypeface(Typefaces.INSTANCE.regular());
        paint3.setTextSize(sp(Tokens.DETAIL_SP));
        this.detailPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTypeface(Typefaces.INSTANCE.bold());
        paint4.setTextSize(sp(Tokens.BUTTON_SP));
        paint4.setColor(-1);
        this.buttonPaint = paint4;
        this.fillPaint = new Paint(1);
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeWidth(dp(1.0f));
        paint5.setColor(rgb);
        this.strokePaint = paint5;
        this.shadowPaint = new Paint(1);
        this.cardBounds = new RectF();
        this.buttonBounds = new RectF();
        this.lines = CollectionsKt.emptyList();
        this.inkBox = new Rect();
        this.detailLines = CollectionsKt.emptyList();
        setImportantForAccessibility(2);
    }

    private static final class Tokens {
        public static final float BUTTON_HEIGHT = 34.0f;
        public static final float BUTTON_PAD_H = 12.0f;
        public static final float BUTTON_RADIUS = 6.0f;
        public static final float BUTTON_SP = 13.5f;
        public static final float CARD_HEIGHT = 71.0f;
        public static final float CARD_MAX_WIDTH = 280.0f;
        public static final float CARD_RADIUS = 16.0f;
        public static final float CARD_WIDTH_RATIO = 0.623f;
        public static final float DETAIL_GAP = 2.0f;
        public static final float DETAIL_SP = 12.0f;
        public static final float GAP = 12.0f;
        public static final Tokens INSTANCE = new Tokens();
        public static final float LINE = 18.0f;
        public static final float MIN_BUTTON_WIDTH = 64.0f;
        public static final float MIN_CARD_HEIGHT = 48.0f;
        public static final float PAD_H = 12.0f;
        public static final float PAD_V = 5.0f;
        public static final long PRESS_MS = 100L;
        public static final float PRESS_SCALE = 0.03f;
        public static final float PROGRESS_GAP = 6.0f;
        public static final float PROGRESS_HEIGHT = 5.0f;
        public static final float TEXT_MIN = 70.0f;
        public static final float TITLE_SP = 13.5f;
        public static final float TOP_BELOW_STATUS = 72.0f;

        private Tokens() {
        }
    }

    private final float dp(float value) {
        return TypedValue.applyDimension(1, value,
            getResources().getDisplayMetrics());
    }

    private final float sp(float value) {
        return TypedValue.applyDimension(2, value,
            getResources().getDisplayMetrics());
    }

    public final Function1 getOnButtonRect() {
        return this.onButtonRect;
    }

    public final void setOnButtonRect(Function1 function1) {
        this.onButtonRect = function1;
    }

    public final void render(UpdateCardContent next) {
        this.content = next;
        if (getWidth() > 0) {
            layoutCard(getWidth());
        }
        invalidate();
    }

    public final void press(boolean down) {
        ValueAnimator valueAnimator = this.pressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float target = down ? 1.0f : 0.0f;
        float current = this.pressAmount;
        if (current == target) {
            return;
        }
        ValueAnimator animator = ValueAnimator.ofFloat(current, target);
        animator.setDuration(Tokens.PRESS_MS);
        animator.setInterpolator(new DecelerateInterpolator());
        final UpdateCardView.CanvasView self =
            (UpdateCardView.CanvasView) this;
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                UpdateCardCanvasSource.press$lambda$6$lambda$5(
                    self, valueAnimator2);
            }
        });
        animator.start();
        this.pressAnimator = animator;
    }

    public static final void press$lambda$6$lambda$5(
            UpdateCardView.CanvasView this$0w, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0w, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        UpdateCardCanvasSource this$0 = this$0w;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue,
            "null cannot be cast to non-null type kotlin.Float");
        this$0.pressAmount = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final int blend(int from, int to, float amount) {
        float a = RangesKt.coerceIn(amount, 0.0f, 1.0f);
        return Color.rgb(
            (int) (Color.red(from) + ((Color.red(to) - Color.red(from)) * a)),
            (int) (Color.green(from)
                + ((Color.green(to) - Color.green(from)) * a)),
            (int) (Color.blue(from) + ((Color.blue(to) - Color.blue(from)) * a)));
    }

    public final UpdateCardContent current() {
        return this.content;
    }

    private final float cardWidth() {
        return Math.min(dp(Tokens.CARD_MAX_WIDTH),
            getWidth() * Tokens.CARD_WIDTH_RATIO);
    }

    private final String fitDetail(String text, Paint paint, float maxWidth) {
        if (paint.measureText(text) <= maxWidth) {
            return text;
        }
        MatchResult match = Regex.find$default(
            new Regex("([0-9][0-9.,]*)\\s*ميجا"), text, 0, 2, null);
        if (match != null) {
            Double value = StringsKt.toDoubleOrNull(StringsKt.replace$default(
                (String) match.getGroupValues().get(1), ",", "", false, 4, null));
            if (value != null) {
                String format = String.format(Locale.US, "%.1f",
                    Arrays.copyOf(new Object[]{
                        Double.valueOf(value.doubleValue() / 1024.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                String str = format + " جيجا";
                if (paint.measureText(str) <= maxWidth) {
                    return str;
                }
            }
        }
        return ellipsize(text, paint, maxWidth);
    }

    private final String ellipsize(String text, Paint paint, float maxWidth) {
        if (paint.measureText(text) <= maxWidth) {
            return text;
        }
        int length = text.length();
        while (length > 1) {
            String substring = text.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            if (paint.measureText(substring + "…") <= maxWidth) {
                break;
            }
            length--;
        }
        String substring = text.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring + "…";
    }

    private final List wrap(String text, Paint paint, float maxWidth) {
        List words = StringsKt.split$default(text, new char[]{' '},
            false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        String line = "";
        Iterator it = words.iterator();
        while (it.hasNext()) {
            String word = (String) it.next();
            String candidate = line.length() == 0 ? word : line + " " + word;
            if (paint.measureText(candidate) <= maxWidth
                    || line.length() == 0) {
                line = candidate;
            } else {
                arrayList.add(line);
                line = word;
            }
        }
        if (line.length() > 0) {
            arrayList.add(line);
        }
        ArrayList result = new ArrayList(
            CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            result.add(clamp((String) it2.next(), paint, maxWidth));
        }
        return result;
    }

    private final String clamp(String text, Paint paint, float maxWidth) {
        if (maxWidth <= 0.0f) {
            return "";
        }
        if (paint.measureText(text) <= maxWidth) {
            return text;
        }
        int length = text.length();
        while (length > 0) {
            String substring = text.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            if (paint.measureText(substring + "…") <= maxWidth) {
                break;
            }
            length--;
        }
        if (length <= 0) {
            return "";
        }
        String substring = text.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return StringsKt.trimEnd(substring).toString() + "…";
    }

    private final float buttonWidth(String label) {
        return Math.max(dp(Tokens.MIN_BUTTON_WIDTH),
            this.buttonPaint.measureText(label)
                + (2 * dp(Tokens.BUTTON_PAD_H)));
    }

    public final Typeface digitsFaceForTest() {
        Typeface typeface = this.digitsPaint.getTypeface();
        Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
        return typeface;
    }

    public final float detailTextSizeForTest() {
        return this.detailPaint.getTextSize();
    }

    public final RectF cardBoundsForTest() {
        return new RectF(this.cardBounds);
    }

    public final RectF buttonBoundsForTest() {
        return new RectF(this.buttonBounds);
    }

    public final String titleTextForTest() {
        return CollectionsKt.joinToString$default(this.lines, " ",
            null, null, 0, null, null, 62, null);
    }

    public final String detailTextForTest() {
        return CollectionsKt.joinToString$default(this.detailLines, " ",
            null, null, 0, null, null, 62, null);
    }

    public final RectF progressBarForTest() {
        UpdateCardContent content = this.content;
        return (content != null ? content.getProgress() : null) == null
            ? new RectF()
            : new RectF(this.cardBounds.left + dp(Tokens.PAD_H),
                (this.cardBounds.bottom - dp(Tokens.PAD_V))
                    - dp(Tokens.PROGRESS_HEIGHT),
                this.cardBounds.right - dp(Tokens.PAD_H),
                this.cardBounds.bottom - dp(Tokens.PAD_V));
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (this.content == null) {
            setMeasuredDimension(size, 0);
        } else {
            layoutCard(size);
            setMeasuredDimension(size,
                (int) (this.cardTop + this.cardHeight + dp(Tokens.GAP)));
        }
    }

    private final void layoutCard(int parentWidth) {
        UpdateCardContent content = this.content;
        if (content == null) {
            return;
        }
        float width = parentWidth;
        float cardW = Math.min(dp(Tokens.CARD_MAX_WIDTH),
            Tokens.CARD_WIDTH_RATIO * width);
        String button = content.getButton();
        float rawButtonWidth = button != null ? buttonWidth(button) : 0.0f;
        float buttonW = rawButtonWidth > 0.0f
            ? RangesKt.coerceAtLeast(Math.min(rawButtonWidth,
                ((cardW - (2 * dp(Tokens.PAD_H))) - dp(Tokens.TEXT_MIN))
                    - dp(Tokens.GAP)), 0.0f)
            : 0.0f;
        float textW = (cardW - (2 * dp(Tokens.PAD_H)))
            - (buttonW > 0.0f ? dp(Tokens.GAP) + buttonW : 0.0f);
        List take = CollectionsKt.take(
            wrap(content.getTitle(), this.titlePaint, textW), 1);
        ArrayList titleLines = new ArrayList(
            CollectionsKt.collectionSizeOrDefault(take, 10));
        Iterator it = take.iterator();
        while (it.hasNext()) {
            titleLines.add(ellipsize((String) it.next(), this.titlePaint, textW));
        }
        this.lines = titleLines;
        String detail = content.getDetail();
        if (detail != null && content.getProgress() != null
                && !StringsKt.contains$default(detail, "%", false, 2, null)) {
            detail = ((int) (RangesKt.coerceIn(
                content.getProgress().floatValue(), 0.0f, 1.0f) * 100))
                + "% · " + detail;
        }
        this.detailLines = detail == null
            ? CollectionsKt.emptyList()
            : CollectionsKt.listOf(fitDetail(detail, this.detailPaint, textW));
        this.cardHeight = dp(Tokens.CARD_HEIGHT);
        float top = dp(Tokens.TOP_BELOW_STATUS);
        this.cardTop = top;
        this.cardBounds.set((width - cardW) / 2.0f, top,
            (width + cardW) / 2.0f, this.cardHeight + top);
        if (buttonW > 0.0f) {
            float centerY = this.cardBounds.centerY();
            this.buttonBounds.set(this.cardBounds.left + dp(Tokens.PAD_H),
                centerY - (dp(Tokens.BUTTON_HEIGHT) / 2.0f),
                this.cardBounds.left + dp(Tokens.PAD_H) + buttonW,
                centerY + (dp(Tokens.BUTTON_HEIGHT) / 2.0f));
        } else {
            this.buttonBounds.setEmpty();
        }
        Function1 function1 = this.onButtonRect;
        if (function1 != null) {
            function1.invoke(new RectF(this.buttonBounds));
        }
        float density = getResources().getDisplayMetrics().density;
        String key = content.getState() + "|" + parentWidth + "|"
            + ((int) cardW) + "|" + ((int) this.cardHeight) + "|"
            + ((int) buttonW);
        if (Intrinsics.areEqual(key, this.lastMeasureKey)) {
            return;
        }
        this.lastMeasureKey = key;
        Log.i("RiderUpdate", "update-card-measure screen="
            + ((int) (width / density)) + "dp card="
            + ((int) (cardW / density)) + "dp x "
            + ((int) (this.cardHeight / density)) + "dp button="
            + ((int) (buttonW / density)) + "dp x 34dp ratio=0.623 cap=280dp state="
            + content.getState());
    }

    private final void drawLineWithLatinDigits(Canvas canvas, String text,
            float right, float y) {
        this.detailPaint.getTextBounds(text, 0, text.length(), this.inkBox);
        float x = right - this.detailPaint.measureText(text);
        int i = 0;
        while (i < text.length()) {
            boolean digit = Character.isDigit(text.charAt(i))
                || text.charAt(i) == ',' || text.charAt(i) == '.';
            int j = i;
            while (j < text.length()
                    && (Character.isDigit(text.charAt(j))
                        || text.charAt(j) == ','
                        || text.charAt(j) == '.') == digit) {
                j++;
            }
            String substring = text.substring(i, j);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            float measure;
            if (digit) {
                this.digitsPaint.setTextSize(this.detailPaint.getTextSize());
                this.digitsPaint.setColor(this.detailPaint.getColor());
                this.digitsPaint.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(substring, x, y, this.digitsPaint);
                measure = this.digitsPaint.measureText(substring);
            } else {
                this.detailPaint.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(substring, x, y, this.detailPaint);
                measure = this.detailPaint.measureText(substring);
            }
            x += measure;
            i = j;
        }
        this.detailPaint.setTextAlign(Paint.Align.LEFT);
    }

    private final void drawInkCentred(Canvas canvas, String text, Paint paint,
            float cx, float cy) {
        paint.getTextBounds(text, 0, text.length(), this.inkBox);
        canvas.drawText(text, cx - ((this.inkBox.left + this.inkBox.right) / 2.0f),
            cy - ((this.inkBox.top + this.inkBox.bottom) / 2.0f), paint);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        UpdateCardContent content = this.content;
        if (content == null) {
            return;
        }
        float radius = dp(Tokens.CARD_RADIUS);
        this.shadowPaint.setColor(Color.argb(30, 12, 20, 32));
        canvas.drawRoundRect(this.cardBounds.left,
            this.cardBounds.top + dp(2.0f), this.cardBounds.right,
            this.cardBounds.bottom + dp(2.0f), radius, radius, this.shadowPaint);
        this.fillPaint.setColor(this.navy);
        canvas.drawRoundRect(this.cardBounds, radius, radius, this.fillPaint);
        float right = this.cardBounds.right - dp(Tokens.PAD_H);
        float titleH = this.lines.size() * dp(Tokens.LINE);
        boolean hasDetail = !this.detailLines.isEmpty();
        float y = ((this.cardBounds.centerY()
                - ((content.getProgress() != null
                    ? dp(Tokens.PROGRESS_GAP) + dp(Tokens.PROGRESS_HEIGHT)
                    : 0.0f) / 2.0f))
            - ((titleH + (hasDetail
                ? dp(Tokens.DETAIL_GAP)
                    + (this.detailLines.size() * dp(Tokens.LINE))
                : 0.0f)) / 2.0f))
            + (dp(Tokens.LINE) / 2.0f);
        Iterator it = this.lines.iterator();
        while (it.hasNext()) {
            String line = (String) it.next();
            drawInkCentred(canvas, line, this.titlePaint,
                right - (this.titlePaint.measureText(line) / 2.0f), y);
            y += dp(Tokens.LINE);
        }
        if (hasDetail) {
            float detailY = y + dp(Tokens.DETAIL_GAP);
            this.detailPaint.setColor(
                content.getDetailIsError() ? this.error : this.muted);
            Iterator it2 = this.detailLines.iterator();
            while (it2.hasNext()) {
                drawLineWithLatinDigits(canvas, (String) it2.next(), right, detailY);
                detailY += dp(Tokens.LINE);
            }
        }
        if (!this.buttonBounds.isEmpty() && content.getButton() != null) {
            float buttonRadius = dp(Tokens.BUTTON_RADIUS);
            float scale = 1.0f - (this.pressAmount * Tokens.PRESS_SCALE);
            canvas.save();
            canvas.scale(scale, scale, this.buttonBounds.centerX(),
                this.buttonBounds.centerY());
            if (content.getPrimary()) {
                this.fillPaint.setColor(
                    blend(this.orange, this.orangePressed, this.pressAmount));
                canvas.drawRoundRect(this.buttonBounds, buttonRadius,
                    buttonRadius, this.fillPaint);
                this.buttonPaint.setColor(this.ink);
            } else {
                canvas.drawRoundRect(this.buttonBounds, buttonRadius,
                    buttonRadius, this.strokePaint);
                this.buttonPaint.setColor(this.muted);
            }
            drawInkCentred(canvas, content.getButton(), this.buttonPaint,
                this.buttonBounds.centerX(), this.buttonBounds.centerY());
            canvas.restore();
        }
        if (content.getProgress() != null) {
            float width = this.cardBounds.width() - (2 * dp(Tokens.PAD_H));
            float left = this.cardBounds.left + dp(Tokens.PAD_H);
            float top = (this.cardBounds.bottom - dp(Tokens.PAD_V))
                - dp(Tokens.PROGRESS_HEIGHT);
            this.fillPaint.setColor(this.track);
            float end = left + width;
            canvas.drawRoundRect(left, top, end, top + dp(Tokens.PROGRESS_HEIGHT),
                dp(Tokens.DETAIL_GAP), dp(Tokens.DETAIL_GAP), this.fillPaint);
            this.fillPaint.setColor(this.orange);
            canvas.drawRoundRect(
                end - (width * RangesKt.coerceIn(
                    content.getProgress().floatValue(), 0.0f, 1.0f)),
                top, end, top + dp(Tokens.PROGRESS_HEIGHT),
                dp(2.0f), dp(2.0f), this.fillPaint);
        }
    }
}
