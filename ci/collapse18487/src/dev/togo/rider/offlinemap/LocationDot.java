package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.View;
import dev.togo.rider.source18419.*;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class LocationDot extends View {

    private final Paint dot;
    private final Paint halo;
    private double lat;
    private double lng;
    private boolean navHidden;
    private Function2 project;
    private final Paint ring;

    public LocationDot(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        lat = Double.NaN;
        lng = Double.NaN;
        halo = new Paint(1);
        ring = new Paint(1);
        dot = new Paint(1);
        setWillNotDraw(false);
        setVisibility(8);
    }

    public final void setNavHidden(boolean hidden) {
        navHidden = hidden;
        if (hidden) {
            setVisibility(8);
        } else if (hasFix()) {
            setVisibility(0);
        }
    }

    public final void bindProjection(Function2 projection) {
        project = projection;
        invalidate();
    }

    public final void setFix(double lat, double lng) {
        this.lat = lat;
        this.lng = lng;
        if (!navHidden && getVisibility() != 0) setVisibility(0);
        invalidate();
    }

    public final boolean hasFix() { return !Double.isNaN(lat); }

    @Override protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (Double.isNaN(lat) || Double.isNaN(lng) || project == null) return;
        PointF point = (PointF) project.invoke(
            Double.valueOf(lat), Double.valueOf(lng));
        if (point == null) return;
        float density = getResources().getDisplayMetrics().density;
        halo.setColor(0x332563EB);
        canvas.drawCircle(point.x, point.y, 18.0f * density, halo);
        ring.setColor(-1);
        canvas.drawCircle(point.x, point.y, 10.0f * density, ring);
        dot.setColor(0xFF2563EB);
        canvas.drawCircle(point.x, point.y, density * 6.0f, dot);
    }
}
