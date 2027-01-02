package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.RouteBuilder;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import dev.togo.rider.offlinemap.routing.VoiceHintMapper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18445: نقل وحدة RouteBuilder كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الثوابت (111320/25/12) وفروع build/stepsFromHints/
 * stepsFromGeometry/finishSteps/metersAtSeconds/secondsAtMeters/
 * bearing/distanceMeters وbuild$default بماسكه (4 ← 12.0).
 * RouteBuilder في smali غلاف يرث RouteBuilderSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص؛ RawPoint/RawHint (غلافات سورس من قبل)
 * فضلوا في smali، والكومباراتور الداخلي sortedBy اتحذف لأن مرجعه
 * الوحيد كان الجسم القديم والجسم الجديد فيه anonymous Comparator
 * بنفس مقارنة seconds.
 */
/* loaded from: classes.dex */
public class RouteBuilderSource {
    private static final double EARTH_METERS_PER_DEGREE = 111320.0d;
    private static final double GEOMETRY_MIN_TURN_DEGREES = 25.0d;
    private static final double MIN_STEP_SPACING_METERS = 12.0d;

        protected RouteBuilderSource() {
    }

        public static /* synthetic */ BrouterRoute build$default(RouteBuilder routeBuilder, List list, List list2, double d, int i, Object obj) {
        if ((i & 4) != 0) {
            d = MIN_STEP_SPACING_METERS;
        }
        return routeBuilder.build(list, list2, d);
    }

    public final BrouterRoute build(List<RouteBuilder.RawPoint> rawPoints, List<RouteBuilder.RawHint> hints, double minStepSpacingMeters) {
        double[] dArr;
        Pair pair;
        Intrinsics.checkNotNullParameter(rawPoints, "rawPoints");
        Intrinsics.checkNotNullParameter(hints, "hints");
        if (rawPoints.size() < 2) {
            throw new IllegalArgumentException("route needs at least two points".toString());
        }
        List<RouteBuilder.RawPoint> list = rawPoints;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RouteBuilder.RawPoint rawPoint : list) {
            arrayList.add(new LatLng(rawPoint.getLat(), rawPoint.getLng()));
        }
        ArrayList arrayList2 = arrayList;
        double[] dArr2 = new double[rawPoints.size()];
        double[] dArr3 = new double[rawPoints.size()];
        int size = rawPoints.size();
        int i = 0;
        double d = 0.0d;
        double d2 = 0.0d;
        while (i < size) {
            RouteBuilder.RawPoint rawPoint2 = rawPoints.get(i);
            d = i == 0 ? 0.0d : RangesKt.coerceAtLeast(rawPoint2.getMeters(), d);
            d2 = i == 0 ? 0.0d : RangesKt.coerceAtLeast(rawPoint2.getSeconds(), d2);
            dArr2[i] = d;
            dArr3[i] = d2;
            i++;
        }
        double last = ArraysKt.last(dArr2);
        double last2 = ArraysKt.last(dArr3);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : hints) {
            RouteBuilder.RawHint rawHint = (RouteBuilder.RawHint) obj;
            double seconds = rawHint.getSeconds();
            if (!Double.isInfinite(seconds) && !Double.isNaN(seconds) && rawHint.getSeconds() >= 0.0d) {
                arrayList3.add(obj);
            }
        }
        List<RouteBuilder.RawHint> sortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: dev.togo.rider.offlinemap.routing.RouteBuilder$build$$inlined$sortedBy$1
                        @Override
            public final int compare(Object t, Object t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((RouteBuilder.RawHint) t).getSeconds()), Double.valueOf(((RouteBuilder.RawHint) t2).getSeconds()));
            }
        });
        if ((!sortedWith.isEmpty()) && last2 > 0.0d) {
            pair = TuplesKt.to(stepsFromHints(sortedWith, dArr2, dArr3, last, last2, minStepSpacingMeters), StepSource.HINTS);
            dArr = dArr3;
        } else {
            dArr = dArr3;
            pair = TuplesKt.to(stepsFromGeometry(arrayList2, dArr2, dArr3, minStepSpacingMeters), StepSource.GEOMETRY);
        }
        return new BrouterRoute(arrayList2, dArr2, dArr, (List) pair.getFirst(), last, last2, (StepSource) pair.getSecond());
    }

    private final List<RouteStep> stepsFromHints(List<RouteBuilder.RawHint> hints, double[] meters, double[] seconds, double totalMeters, double totalSeconds, double spacing) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to(Double.valueOf(0.0d), VoiceHintMapper.INSTANCE.depart()));
        for (RouteBuilder.RawHint rawHint : hints) {
            int length = meters.length;
            int nodeIndex = rawHint.getNodeIndex();
            double metersAtSeconds = (1 > nodeIndex || nodeIndex >= length) ? metersAtSeconds(seconds, meters, rawHint.getSeconds()) : meters[rawHint.getNodeIndex()];
            if (metersAtSeconds > spacing && metersAtSeconds < totalMeters - spacing && ((Number) ((Pair) CollectionsKt.last((List) arrayList)).getFirst()).doubleValue() < metersAtSeconds - spacing) {
                arrayList.add(TuplesKt.to(Double.valueOf(metersAtSeconds), VoiceHintMapper.INSTANCE.map(rawHint.getCommand(), rawHint.getExit(), rawHint.getAngleDegrees(), rawHint.getRoadName())));
            }
        }
        arrayList.add(TuplesKt.to(Double.valueOf(totalMeters), VoiceHintMapper.INSTANCE.arrive()));
        return finishSteps(arrayList, meters, seconds, totalMeters, totalSeconds);
    }

    private final List<RouteStep> stepsFromGeometry(List<LatLng> points, double[] meters, double[] seconds, double spacing) {
        double last = ArraysKt.last(meters);
        double last2 = ArraysKt.last(seconds);
        ArrayList arrayList = new ArrayList();
        arrayList.add(TuplesKt.to(Double.valueOf(0.0d), VoiceHintMapper.INSTANCE.depart()));
        int size = points.size() - 1;
        for (int i = 1; i < size; i++) {
            double d = meters[i];
            int i2 = i - 1;
            if (d - meters[i2] >= 3.0d) {
                int i3 = i + 1;
                if (meters[i3] - d >= 3.0d) {
                    double bearing = bearing(points.get(i), points.get(i3)) - bearing(points.get(i2), points.get(i));
                    while (bearing > 180.0d) {
                        bearing -= 360.0d;
                    }
                    while (bearing < -180.0d) {
                        bearing += 360.0d;
                    }
                    if (Math.abs(bearing) >= GEOMETRY_MIN_TURN_DEGREES) {
                        double doubleValue = ((Number) ((Pair) CollectionsKt.last((List) arrayList)).getFirst()).doubleValue();
                        double d2 = meters[i];
                        if (doubleValue < d2 - spacing) {
                            arrayList.add(TuplesKt.to(Double.valueOf(d2), VoiceHintMapper.map$default(VoiceHintMapper.INSTANCE, null, 0, Double.valueOf(bearing), null, 8, null)));
                        }
                    }
                }
            }
        }
        arrayList.add(TuplesKt.to(Double.valueOf(last), VoiceHintMapper.INSTANCE.arrive()));
        return finishSteps(arrayList, meters, seconds, last, last2);
    }

    private final List<RouteStep> finishSteps(List starts, double[] meters, double[] seconds, double totalMeters, double totalSeconds) {
        double[] dArr = meters;
        double[] dArr2 = seconds;
        ArrayList arrayList = new ArrayList(starts.size());
        int size = starts.size();
        int i = 0;
        while (i < size) {
            double doubleValue = ((Number) ((Pair) starts.get(i)).getFirst()).doubleValue();
            int i2 = i + 1;
            double doubleValue2 = i2 < starts.size() ? ((Number) ((Pair) starts.get(i2)).getFirst()).doubleValue() : totalMeters;
            arrayList.add(new RouteStep(doubleValue, RangesKt.coerceAtLeast(doubleValue2 - doubleValue, 0.0d), RangesKt.coerceAtLeast((i2 < starts.size() ? secondsAtMeters(dArr, dArr2, doubleValue2) : totalSeconds) - secondsAtMeters(dArr, dArr2, doubleValue), 0.0d), (Maneuver) ((Pair) starts.get(i)).getSecond()));
            dArr = meters;
            dArr2 = seconds;
            i = i2;
        }
        return arrayList;
    }

    public final double metersAtSeconds(double[] seconds, double[] meters, double at) {
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        Intrinsics.checkNotNullParameter(meters, "meters");
        if (seconds.length == 0) {
            return 0.0d;
        }
        if (at <= ArraysKt.first(seconds)) {
            return ArraysKt.first(meters);
        }
        if (at >= ArraysKt.last(seconds)) {
            return ArraysKt.last(meters);
        }
        int length = seconds.length - 1;
        int i = 0;
        while (i < length - 1) {
            int i2 = (i + length) / 2;
            if (seconds[i2] <= at) {
                i = i2;
            } else {
                length = i2;
            }
        }
        double d = seconds[i];
        double d2 = seconds[length];
        if (d2 <= d) {
            return meters[i];
        }
        double coerceIn = RangesKt.coerceIn((at - d) / (d2 - d), 0.0d, 1.0d);
        double d3 = meters[i];
        return d3 + ((meters[length] - d3) * coerceIn);
    }

    public final double secondsAtMeters(double[] meters, double[] seconds, double at) {
        Intrinsics.checkNotNullParameter(meters, "meters");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        if (meters.length == 0) {
            return 0.0d;
        }
        if (at <= ArraysKt.first(meters)) {
            return ArraysKt.first(seconds);
        }
        if (at >= ArraysKt.last(meters)) {
            return ArraysKt.last(seconds);
        }
        int length = meters.length - 1;
        int i = 0;
        while (i < length - 1) {
            int i2 = (i + length) / 2;
            if (meters[i2] <= at) {
                i = i2;
            } else {
                length = i2;
            }
        }
        double d = meters[i];
        double d2 = meters[length];
        if (d2 <= d) {
            return seconds[i];
        }
        double coerceIn = RangesKt.coerceIn((at - d) / (d2 - d), 0.0d, 1.0d);
        double d3 = seconds[i];
        return d3 + ((seconds[length] - d3) * coerceIn);
    }

    public final double bearing(LatLng from, LatLng to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        double radians = Math.toRadians(from.getLat());
        double radians2 = Math.toRadians(to.getLat());
        double radians3 = Math.toRadians(to.getLng() - from.getLng());
        return (Math.toDegrees(Math.atan2(Math.sin(radians3) * Math.cos(radians2), (Math.cos(radians) * Math.sin(radians2)) - ((Math.sin(radians) * Math.cos(radians2)) * Math.cos(radians3)))) + 360.0d) % 360.0d;
    }

    public final double distanceMeters(LatLng from, LatLng to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        return Math.hypot((to.getLat() - from.getLat()) * EARTH_METERS_PER_DEGREE, (to.getLng() - from.getLng()) * EARTH_METERS_PER_DEGREE * Math.cos(Math.toRadians((from.getLat() + to.getLat()) / 2.0d)));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.routing.RouteBuilder بنفس الترتيب
    public static dev.togo.rider.offlinemap.routing.RouteBuilder clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.routing.RouteBuilder();
    }
}
