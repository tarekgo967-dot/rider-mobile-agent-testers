package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18462: نقل MapMarkers (رسم دبابيس الخريطة: بيت/شغل/نقطة رجوع،
 * الخريطة من الممنوعات شكلًا وأداءً) من smali إلى سورس Java مترجم،
 * نقل حرفي بلا أي تغيير: نفس الألوان والمقاسات والأشكال (بيت
 * وشنطة ورجوع) ومنطق التسليح/المسح (retmk-arm/retmk-clear بنفس
 * نصوص اللوج و5000ms) والرؤية. الغلاف MapMarkers في smali يرث
 * هذا السورس ويحتفظ بـCompanion وclinit والكونستركتور بنفس
 * التوقيعات؛ Companion فارغ جسمه في MapMarkersCompanionSource.
 * jadx فكّ الكلاس (253 سطرًا) واتحقق ضد smali tree161.
 */
public class MapMarkersSource extends View {
    private static final String TAG = "rider-markers";
    private String activeKey;
    private final RectF armRect;
    private final float d;
    private final Paint edge;
    private final Paint fill;
    private final Paint glyph;
    private double homeLat;
    private double homeLng;
    private Function0 onReturnCleared;
    private Function2 project;
    private long retArmUntil;
    private boolean retArmVisible;
    private String retId;
    private double retLat;
    private double retLng;
    private final RectF retRect;
    private final Paint shadow;
    private double workLat;
    private double workLng;

    
    protected MapMarkersSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = getResources().getDisplayMetrics().density;
        this.homeLat = Double.NaN;
        this.homeLng = Double.NaN;
        this.workLat = Double.NaN;
        this.workLng = Double.NaN;
        this.retLat = Double.NaN;
        this.retLng = Double.NaN;
        this.fill = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.edge = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.glyph = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-1946157056);
        this.shadow = paint3;
        this.retRect = new RectF();
        this.armRect = new RectF();
        setWillNotDraw(false);
        setVisibility(8);
        setClickable(true);
    }

    private final float dp(float v) {
        return v * this.d;
    }

    public final Function0 getOnReturnCleared() {
        return this.onReturnCleared;
    }

    public final void setOnReturnCleared(Function0 function0) {
        this.onReturnCleared = function0;
    }

    public final void bindProjection(Function2 p) {
        this.project = p;
        invalidate();
    }

    public final void setPlaces(Pair home, Pair work, String active) {
        this.homeLat = home != null ? ((Double) home.getFirst()).doubleValue() : Double.NaN;
        this.homeLng = home != null ? ((Double) home.getSecond()).doubleValue() : Double.NaN;
        this.workLat = work != null ? ((Double) work.getFirst()).doubleValue() : Double.NaN;
        this.workLng = work != null ? ((Double) work.getSecond()).doubleValue() : Double.NaN;
        this.activeKey = active;
        refreshVisibility();
    }

    public final void setReturnPoint(Double lat, Double lng, String id) {
        this.retLat = lat != null ? lat.doubleValue() : Double.NaN;
        this.retLng = lng != null ? lng.doubleValue() : Double.NaN;
        this.retId = id;
        if (lat == null) {
            this.retArmVisible = false;
        }
        refreshVisibility();
    }

    private final void refreshVisibility() {
        setVisibility((Double.isNaN(this.homeLat) && Double.isNaN(this.workLat) && Double.isNaN(this.retLat)) ? 8 : 0);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Function2 function2 = this.project;
        if (function2 == null) {
            return;
        }
        if (!Double.isNaN(this.homeLat)) {
            destMark(canvas, (PointF) function2.invoke(Double.valueOf(this.homeLat), Double.valueOf(this.homeLng)), "home", Intrinsics.areEqual(this.activeKey, "home"));
        }
        if (!Double.isNaN(this.workLat)) {
            destMark(canvas, (PointF) function2.invoke(Double.valueOf(this.workLat), Double.valueOf(this.workLng)), "work", Intrinsics.areEqual(this.activeKey, "work"));
        }
        if (Double.isNaN(this.retLat)) {
            return;
        }
        returnMark(canvas, (PointF) function2.invoke(Double.valueOf(this.retLat), Double.valueOf(this.retLng)));
    }

    private final void destMark(Canvas canvas, PointF point, String key, boolean active) {
        if (point == null) {
            return;
        }
        float dp = dp(14.0f);
        canvas.drawCircle(point.x, point.y + dp(1.0f), dp(1.5f) + dp, this.shadow);
        this.fill.setColor(-15788246);
        canvas.drawCircle(point.x, point.y, dp, this.fill);
        this.edge.setColor(-1);
        this.edge.setStrokeWidth(dp(1.5f));
        canvas.drawCircle(point.x, point.y, dp, this.edge);
        this.glyph.setColor(-1);
        if (Intrinsics.areEqual(key, "home")) {
            Path path = new Path();
            path.moveTo(point.x - dp(6.0f), point.y);
            path.lineTo(point.x, point.y - dp(6.0f));
            path.lineTo(point.x + dp(6.0f), point.y);
            path.lineTo(point.x + dp(4.5f), point.y);
            path.lineTo(point.x + dp(4.5f), point.y + dp(6.0f));
            path.lineTo(point.x - dp(4.5f), point.y + dp(6.0f));
            path.lineTo(point.x - dp(4.5f), point.y);
            path.close();
            canvas.drawPath(path, this.glyph);
        } else {
            canvas.drawRoundRect(new RectF(point.x - dp(6.0f), point.y - dp(2.0f), point.x + dp(6.0f), point.y + dp(6.0f)), dp(1.5f), dp(1.5f), this.glyph);
            this.edge.setColor(-1);
            this.edge.setStrokeWidth(dp(1.6f));
            canvas.drawArc(new RectF(point.x - dp(3.0f), point.y - dp(6.0f), point.x + dp(3.0f), point.y + dp(1.0f)), 180.0f, 180.0f, false, this.edge);
        }
        if (active) {
            this.edge.setColor(-429290);
            this.edge.setStrokeWidth(dp(2.0f));
            canvas.drawCircle(point.x, point.y, dp + dp(2.0f), this.edge);
        }
    }

    private final void returnMark(Canvas canvas, PointF point) {
        if (point == null) {
            return;
        }
        float dp = dp(15.0f);
        this.retRect.set(point.x - dp, point.y - dp, point.x + dp, point.y + dp);
        canvas.drawRoundRect(new RectF(this.retRect.left, this.retRect.top + dp(1.0f), this.retRect.right, this.retRect.bottom + dp(1.0f)), dp(8.0f), dp(8.0f), this.shadow);
        this.fill.setColor(-15788246);
        canvas.drawRoundRect(this.retRect, dp(8.0f), dp(8.0f), this.fill);
        this.edge.setColor(-1);
        this.edge.setStrokeWidth(dp(1.5f));
        canvas.drawRoundRect(this.retRect, dp(8.0f), dp(8.0f), this.edge);
        this.edge.setColor(-429290);
        this.edge.setStrokeWidth(dp(2.2f));
        Path path = new Path();
        path.moveTo(point.x - dp(5.0f), point.y - dp(4.0f));
        path.lineTo(point.x - dp(5.0f), point.y + dp(4.0f));
        path.moveTo(point.x - dp(5.0f), point.y + dp(4.0f));
        path.lineTo(point.x + dp(5.0f), point.y + dp(4.0f));
        path.moveTo(point.x + dp(5.0f), point.y + dp(4.0f));
        path.lineTo(point.x + dp(1.0f), point.y);
        path.moveTo(point.x + dp(5.0f), point.y + dp(4.0f));
        path.lineTo(point.x + dp(1.0f), point.y + dp(8.0f));
        canvas.drawPath(path, this.edge);
        if (this.retArmVisible && System.currentTimeMillis() < this.retArmUntil) {
            float dp2 = dp(30.0f);
            float f = dp2 / 2.0f;
            this.armRect.set(point.x + dp + dp(4.0f), point.y - f, point.x + dp + dp(4.0f) + dp2, point.y + f);
            this.fill.setColor(-972089558);
            canvas.drawRoundRect(this.armRect, dp(15.0f), dp(15.0f), this.fill);
            this.edge.setColor(-1);
            this.edge.setStrokeWidth(dp(2.0f));
            float centerX = this.armRect.centerX();
            float centerY = this.armRect.centerY();
            canvas.drawLine(centerX - dp(5.0f), centerY - dp(5.0f), centerX + dp(5.0f), centerY + dp(5.0f), this.edge);
            canvas.drawLine(centerX - dp(5.0f), centerY + dp(5.0f), centerX + dp(5.0f), centerY - dp(5.0f), this.edge);
            postInvalidateDelayed(200L);
            return;
        }
        if (this.retArmVisible) {
            this.retArmVisible = false;
            Log.i(TAG, "retmk-arm hidden reason=timeout");
            invalidate();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            float x = event.getX();
            float y = event.getY();
            return (this.retArmVisible && this.armRect.contains(x, y)) || (!Double.isNaN(this.retLat) && this.retRect.contains(x, y));
        }
        if (action != 1) {
            return true;
        }
        float x2 = event.getX();
        float y2 = event.getY();
        if (this.retArmVisible && this.armRect.contains(x2, y2)) {
            String str = this.retId;
            Log.i(TAG, "retmk-clear tapped id=" + (str != null ? str : "-"));
            this.retArmVisible = false;
            this.retLat = Double.NaN;
            this.retLng = Double.NaN;
            invalidate();
            Function0 function0 = this.onReturnCleared;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (Double.isNaN(this.retLat) || !this.retRect.contains(x2, y2)) {
            return false;
        }
        this.retArmVisible = true;
        this.retArmUntil = System.currentTimeMillis() + 5000;
        String str2 = this.retId;
        Log.i(TAG, "retmk-arm shown id=" + (str2 != null ? str2 : "-") + " forMs=5000");
        invalidate();
        return true;
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.MapMarkers بنفس الترتيب
    public static dev.togo.rider.offlinemap.MapMarkers.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.MapMarkers.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
