package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18445: نقل وحدة BrouterRoute كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الحقول السبعة بترتيبها وفحوص الكونستركتور الأربعة
 * بنفس النصوص وفروع stepIndexAt/segmentIndexAt/remainingMeters/
 * distanceToNextStep/remainingSeconds. BrouterRoute في smali غلاف
 * يرث BrouterRouteSource وبيحتفظ بالكونستركتور بنفس التوقيع.
 */
/* loaded from: classes.dex */
public class BrouterRouteSource {
    private final double[] cumulativeMeters;
    private final List points;
    private final double[] seconds;
    private final StepSource stepSource;
    private final List steps;
    private final double totalMeters;
    private final double totalSeconds;

    protected BrouterRouteSource(List points, double[] cumulativeMeters, double[] seconds, List steps, double d, double d2, StepSource stepSource) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(cumulativeMeters, "cumulativeMeters");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(stepSource, "stepSource");
        this.points = points;
        this.cumulativeMeters = cumulativeMeters;
        this.seconds = seconds;
        this.steps = steps;
        this.totalMeters = d;
        this.totalSeconds = d2;
        this.stepSource = stepSource;
        if (points.size() < 2) {
            throw new IllegalArgumentException("route needs at least two points".toString());
        }
        if (cumulativeMeters.length != points.size()) {
            throw new IllegalArgumentException("cumulative size mismatch".toString());
        }
        if (seconds.length != points.size()) {
            throw new IllegalArgumentException("seconds size mismatch".toString());
        }
        if (!(!steps.isEmpty())) {
            throw new IllegalArgumentException("route needs at least one step".toString());
        }
    }

    public final List getPoints() {
        return this.points;
    }

    public final double[] getCumulativeMeters() {
        return this.cumulativeMeters;
    }

    public final double[] getSeconds() {
        return this.seconds;
    }

    public final List getSteps() {
        return this.steps;
    }

    public final double getTotalMeters() {
        return this.totalMeters;
    }

    public final double getTotalSeconds() {
        return this.totalSeconds;
    }

    public final StepSource getStepSource() {
        return this.stepSource;
    }

    public final int stepIndexAt(double meters) {
        int i = 0;
        if (meters <= 0.0d) {
            return 0;
        }
        int size = this.steps.size() - 1;
        while (i < size) {
            int i2 = ((i + size) + 1) / 2;
            if (((RouteStep) this.steps.get(i2)).getStartMeters() <= meters) {
                i = i2;
            } else {
                size = i2 - 1;
            }
        }
        return i;
    }

    public final double remainingMeters(double meters) {
        return RangesKt.coerceAtLeast(this.totalMeters - meters, 0.0d);
    }

    public final double distanceToNextStep(double meters) {
        int stepIndexAt = stepIndexAt(meters) + 1;
        return RangesKt.coerceAtLeast((stepIndexAt < this.steps.size() ? ((RouteStep) this.steps.get(stepIndexAt)).getStartMeters() : this.totalMeters) - meters, 0.0d);
    }

    public final double remainingSeconds(double meters) {
        int segmentIndexAt = segmentIndexAt(meters);
        if (segmentIndexAt >= this.points.size() - 1) {
            return 0.0d;
        }
        double[] dArr = this.cumulativeMeters;
        double d = dArr[segmentIndexAt];
        int i = segmentIndexAt + 1;
        double d2 = dArr[i];
        double coerceIn = d2 > d ? RangesKt.coerceIn((meters - d) / (d2 - d), 0.0d, 1.0d) : 0.0d;
        double[] dArr2 = this.seconds;
        double d3 = dArr2[segmentIndexAt];
        return RangesKt.coerceAtLeast(this.totalSeconds - (d3 + ((dArr2[i] - d3) * coerceIn)), 0.0d);
    }

    public final int segmentIndexAt(double meters) {
        int i = 0;
        if (meters <= 0.0d) {
            return 0;
        }
        int size = this.points.size() - 2;
        while (i < size) {
            int i2 = ((i + size) + 1) / 2;
            if (this.cumulativeMeters[i2] <= meters) {
                i = i2;
            } else {
                size = i2 - 1;
            }
        }
        return i;
    }
}
