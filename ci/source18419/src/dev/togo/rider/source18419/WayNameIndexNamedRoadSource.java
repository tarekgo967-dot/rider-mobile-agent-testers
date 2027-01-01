package dev.togo.rider.source18419;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/**
 * 18451: نقل WayNameIndex$NamedRoad (package-private) من smali
 * إلى سورس Java مترجم (jadx exit 0 متقاطعًا مع smali tree150).
 * الغلاف بنفس الاسم والكونستركتور العام.
 */
public class WayNameIndexNamedRoadSource {
    private final List lines;
    private final String name;

    public WayNameIndexNamedRoadSource(String name, List lines) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.name = name;
        this.lines = lines;
    }

    public final String getName() {
        return this.name;
    }

    public final double distanceUnitsTo(double px, double py) {
        double d = Double.MAX_VALUE;
        for (Object o : this.lines) {
            double[] dArr = (double[]) o;
            if (dArr.length >= 2) {
                int i = 0;
                if (dArr.length == 2) {
                    double hypot = hypot(px - dArr[0], py - dArr[1]);
                    if (hypot < d) {
                        d = hypot;
                    }
                } else {
                    double d2 = d;
                    while (true) {
                        int i2 = i + 3;
                        if (i2 >= dArr.length) {
                            break;
                        }
                        int i3 = i + 2;
                        double segmentDistance = segmentDistance(px, py, dArr[i], dArr[i + 1], dArr[i3], dArr[i2]);
                        if (segmentDistance < d2) {
                            d2 = segmentDistance;
                        }
                        i = i3;
                    }
                    d = d2;
                }
            }
        }
        return d;
    }

    private final double segmentDistance(double px, double py, double ax, double ay, double bx, double by) {
        double d = bx - ax;
        double d2 = by - ay;
        double d3 = (d * d) + (d2 * d2);
        if (d3 <= 1.0E-9d) {
            return hypot(px - ax, py - ay);
        }
        double coerceIn = RangesKt.coerceIn((((px - ax) * d) + ((py - ay) * d2)) / d3, 0.0d, 1.0d);
        return hypot(px - (ax + (d * coerceIn)), py - (ay + (coerceIn * d2)));
    }

    private final double hypot(double a, double b) {
        return Math.sqrt((a * a) + (b * b));
    }
}
