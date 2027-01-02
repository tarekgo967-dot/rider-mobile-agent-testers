package dev.togo.rider.source18419;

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
 * 18463: نقل NavOverlay$MarkersView (دبابيس المحطات وسهم
 * الاتجاه على الخريطة، من الممنوعات شكلًا وأداءً) من smali إلى
 * سورس Java مترجم، نقل حرفي بلا أي تغيير. الغلاف
 * NavOverlay$MarkersView في smali بنفس الاسم package-private
 * وthis$0 والكونستركتور (NavOverlay, Context) ويرث هذا السورس.
 * onDraw فشلت في jadx (BlockProcessor) فأُعيد بناؤها من smali
 * tree162 حرفيًا بما فيه باتشا 18384/18385: فرع رسم المحطات
 * على Canvas ميت في smali (goto مباشر لفرع السهم، المحطات
 * تُرسم مرة واحدة بطبقة StopPins GL) فلا يُعاد ككود غير قابل
 * للوصول، والسلوك مطابق: getFollow يُنادى ويُهمل، وسهم Canvas
 * احتياطي فقط حتى تُثبّت طبقة GL (arrowGl101) بثوابت الباتش
 * حرفيًا. screenPoints كما هي بحدودها.
 */
public class NavOverlayMarkersViewSource extends View {
    private final Paint border;
    private final Paint fill;
    private final Paint number;
    private Function2 project;
    private NavState state;
    protected final NavOverlay this$0;

        protected NavOverlayMarkersViewSource(NavOverlay navOverlay, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.this$0 = navOverlay;
        boolean z = false;
        this.state = new NavState(false, false, 0.0d, null, null, 0.0d, null, null, null, null, null, z, z, false, null, null, 0.0d, 0.0d, null, false, 0.0d, 2097151, null);
        this.fill = new Paint(1);
        this.border = new Paint(1);
        this.number = new Paint(1);
    }

    public final Function2 getProject() {
        return this.project;
    }

    public final void setProject(Function2 function2) {
        this.project = function2;
    }

    public final void apply(NavState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.state = s;
        invalidate();
    }

    public final List screenPoints() {
        Function2 function2 = this.project;
        if (function2 == null) {
            return CollectionsKt.emptyList();
        }
        float f = getResources().getDisplayMetrics().density;
        float f2 = 34.0f * f;
        float bannerMarginTopDp = ((NavStyle.INSTANCE.bannerMarginTopDp() + NavStyle.INSTANCE.bannerHeightDp()) * f) + f2;
        List stations = this.state.getStations();
        ArrayList arrayList = new ArrayList();
        for (Object item : stations) {
            NavStation navStation = (NavStation) item;
            PointF invoke = (PointF) function2.invoke(Double.valueOf(navStation.getLat()), Double.valueOf(navStation.getLng()));
            PointF pointF = invoke == null ? null : new PointF(RangesKt.coerceIn(invoke.x, f2, RangesKt.coerceAtLeast(getWidth() - f2, f2)), RangesKt.coerceIn(invoke.y, bannerMarginTopDp, RangesKt.coerceAtLeast(getHeight() - f2, bannerMarginTopDp)));
            if (pointF != null) {
                arrayList.add(pointF);
            }
        }
        return arrayList;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float d = getResources().getDisplayMetrics().density;
        Function2 fn = this.project;
        if (fn == null) {
            return;
        }
        // 18384: stations drawn once by StopPins GL layer (fixed to
        // map, constant size) like 498 single marker. Canvas copy
        // here lagged a frame behind GL and shook. Always take
        // arrow-only branch (station loop is dead code in smali).
        this.state.getFollow();
        if (Double.isInfinite(this.state.getFixLat())
                || Double.isNaN(this.state.getFixLat())
                || Double.isInfinite(this.state.getFixLng())
                || Double.isNaN(this.state.getFixLng())) {
            return;
        }
        PointF p = (PointF) fn.invoke(
                Double.valueOf(this.state.getFixLat()),
                Double.valueOf(this.state.getFixLng()));
        if (p == null) {
            return;
        }
        // 18385: one GL arrow (rotation/pitch alignment map, tilts
        // with pitch40 like 498 NAVSVG marker); Canvas copy only
        // as fallback until the GL layer is installed, never both.
        if (Nav053.arrowGl101) {
            return;
        }
        d = d * 48.0f / 48.0f;
        float strokeW = 3.0f * d;
        Paint halo = new Paint(1);
        halo.setColor(0x262563eb);
        halo.setStyle(Paint.Style.FILL);
        canvas.drawCircle(p.x, p.y, 22.0f * d, halo);
        double rotation;
        if (this.state.getHeadingUp()) {
            Double heading = this.state.getHeading();
            rotation = HeadingArrow.INSTANCE.rotationHeadingUp(
                    heading != null ? heading.doubleValue()
                            : this.state.getMapBearing(),
                    this.state.getMapBearing());
        } else {
            Double heading = this.state.getHeading();
            rotation = HeadingArrow.INSTANCE.rotationNorthUp(
                    heading != null ? heading.doubleValue() : 0.0d);
        }
        float smooth = NavOverlay.access$smoothRotation(
                this.this$0, (float) rotation);
        canvas.save();
        canvas.rotate(smooth, p.x, p.y);
        Path path = new Path();
        path.moveTo(onDraw$ax(p, d, 24.0f), onDraw$ay(p, d, 5.0f));
        path.lineTo(onDraw$ax(p, d, 38.0f), onDraw$ay(p, d, 40.0f));
        path.lineTo(onDraw$ax(p, d, 24.0f), onDraw$ay(p, d, 33.0f));
        path.lineTo(onDraw$ax(p, d, 10.0f), onDraw$ay(p, d, 40.0f));
        path.close();
        float shadowDy = getResources().getDisplayMetrics().density
                * 3.0f;
        canvas.translate(0.0f, shadowDy);
        this.fill.setColor(0x40000000);
        canvas.drawPath(path, this.fill);
        canvas.translate(0.0f, -shadowDy);
        this.fill.setColor(-0xd95e5);
        canvas.drawPath(path, this.fill);
        this.border.setColor(-1);
        this.border.setStyle(Paint.Style.STROKE);
        this.border.setStrokeWidth(strokeW);
        this.border.setStrokeJoin(Paint.Join.ROUND);
        canvas.drawPath(path, this.border);
        this.border.setStyle(Paint.Style.FILL);
        canvas.restore();
    }

    private static final float onDraw$ax(PointF pointF, float f, float f2) {
        return pointF.x + ((f2 - 24.0f) * f);
    }

    private static final float onDraw$ay(PointF pointF, float f, float f2) {
        return pointF.y + ((f2 - 24.0f) * f);
    }
}
