package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.StartupSplashView;
import dev.togo.rider.offlinemap.Typefaces;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18453: نقل MapPendingView كاملة من smali إلى سورس Java
 * مترجم (jadx exit 0 متقاطعًا مع smali tree152) بنقل حرفي:
 * نفس النصوص والنسب والألوان وزر إعادة المحاولة وحدوده.
 */
public class MapPendingViewSource extends View {
    private final RectF bounds;
    private volatile boolean failed;
    private volatile long megabytes;
    private Function0 onRetry;
    private final Paint paint;
    private volatile int percent;

    public MapPendingViewSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint(1);
        this.bounds = new RectF();
        setBackgroundColor(StartupSplashView.Companion.getGROUND());
        setClickable(true);
        setFocusable(true);
        setImportantForAccessibility(1);
        setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                if (failed && bounds.contains(view.getX(), view.getY())
                        && onRetry != null) {
                    onRetry.invoke();
                }
            }
        });
    }

    public final Function0 getOnRetry() {
        return this.onRetry;
    }

    public final void setOnRetry(Function0 function0) {
        this.onRetry = function0;
    }

    public final void progress(int percent, long megabytes) {
        this.percent = RangesKt.coerceIn(percent, 0, 100);
        this.megabytes = megabytes;
        this.failed = false;
        setContentDescription("تنزيل الخريطة: " + this.percent + "%");
        invalidate();
    }

    public final void fail() {
        this.failed = true;
        setContentDescription("تعذّر تنزيل الخريطة");
        invalidate();
    }

    @Override protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width == 0.0f || height == 0.0f) {
            return;
        }
        float min = Math.min(width, 1.8f * height);
        this.paint.setTypeface(Typefaces.INSTANCE.bold());
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setColor(-1);
        this.paint.setTextSize(0.052f * min);
        float titleY = height * 0.42f;
        float cx = width * 0.5f;
        canvas.drawText(this.failed ? "تعذّر تنزيل الخريطة"
                : "الخريطة لسه مش منزّلة", cx, titleY, this.paint);
        this.paint.setTypeface(Typefaces.INSTANCE.regular());
        this.paint.setColor(Color.rgb(HomeOverlay.SHEET_APPROX, 200, 212));
        this.paint.setTextSize(0.038f * min);
        String str;
        if (this.failed) {
            str = "التنزيل بيكمل من اللي نزل خلاص";
        } else {
            str = this.megabytes > 0 ? this.percent + "% · فاضل "
                    + (this.megabytes - ((this.megabytes * this.percent) / 100))
                    + " ميجا" : "بنجهّز التنزيل…";
        }
        canvas.drawText(str, cx, (0.075f * min) + titleY, this.paint);
        float barW = min * 0.62f;
        float barH = 0.016666668f * min;
        float barLeft = (width - barW) * 0.5f;
        float barRight = barLeft + barW;
        float barTop = titleY + (0.12f * min);
        float barBottom = barTop + barH;
        float radius = barH * 0.5f;
        this.paint.setColor(StartupSplashView.Companion.getTRACK());
        canvas.drawRoundRect(barLeft, barTop, barRight, barBottom,
                radius, radius, this.paint);
        if (this.failed) {
            float btnH = min * 0.098f;
            float btnTop = barBottom + (0.085f * min);
            float btnBottom = btnTop + btnH;
            this.paint.setColor(StartupSplashView.Companion.getFILL());
            float btnRadius = btnH * 0.28f;
            canvas.drawRoundRect(barLeft, btnTop, barRight, btnBottom,
                    btnRadius, btnRadius, this.paint);
            this.paint.setColor(-1);
            this.paint.setTypeface(Typefaces.INSTANCE.bold());
            this.paint.setTextSize(min * 0.042f);
            canvas.drawText("إعادة المحاولة", cx,
                    (btnTop + (btnH * 0.5f))
                            - ((this.paint.descent() + this.paint.ascent())
                                    * 0.5f),
                    this.paint);
            this.bounds.set(barLeft, btnTop, barRight, btnBottom);
        }
        if (this.percent <= 0 || this.failed) {
            return;
        }
        float fillW = (barW * this.percent) / 100.0f;
        this.paint.setColor(StartupSplashView.Companion.getFILL());
        float min2 = Math.min(radius, 0.5f * fillW);
        canvas.drawRoundRect(barRight - fillW, barTop, barRight, barBottom,
                min2, min2, this.paint);
    }
}
