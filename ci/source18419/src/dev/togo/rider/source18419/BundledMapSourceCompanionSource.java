package dev.togo.rider.source18419;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;

/**
 * 18452: نقل BundledMapSource$Companion من smali (jadx exit 0
 * متقاطعًا مع smali tree151). access$initialTiles باقية في غلاف
 * Companion وتنده initialTiles هنا؛ الثوابت في BundledMapSourceSource.
 */
public class BundledMapSourceCompanionSource {
    protected BundledMapSourceCompanionSource() { }

    public final List initialTiles() {
        double degreesPerPixel = 360.0d / (Math.pow(2.0d, 12.5d) * 512.0d);
        double widthDegrees = BundledMapSourceSource.SCREEN_WIDTH_PX * degreesPerPixel;
        double heightDegrees = degreesPerPixel * BundledMapSourceSource.SCREEN_HEIGHT_PX
                * Math.cos(Math.toRadians(30.0444d));
        IntRange xs = new IntRange(
                initialTiles$tileX(4096, 31.2357d - widthDegrees / 2),
                initialTiles$tileX(4096, widthDegrees / 2 + 31.2357d));
        IntRange ys = new IntRange(
                initialTiles$tileY(4096, heightDegrees / 2 + 30.0444d),
                initialTiles$tileY(4096, 30.0444d - heightDegrees / 2));
        ArrayList tiles = new ArrayList();
        Iterator it = xs.iterator();
        while (it.hasNext()) {
            int x = ((IntIterator) it).nextInt();
            ArrayList column = new ArrayList(
                    CollectionsKt.collectionSizeOrDefault(ys, 10));
            Iterator it2 = ys.iterator();
            while (it2.hasNext()) {
                column.add(new Triple(Integer.valueOf(12), Integer.valueOf(x),
                        Integer.valueOf(((IntIterator) it2).nextInt())));
            }
            CollectionsKt.addAll(tiles, column);
        }
        return tiles;
    }

    private static final int initialTiles$tileX(int n, double lng) {
        return (int) (((lng + 180.0d) / 360.0d) * n);
    }

    private static final int initialTiles$tileY(int n, double lat) {
        double radians = Math.toRadians(lat);
        return (int) (((1 - (Math.log(Math.tan(radians)
                + (1 / Math.cos(radians))) / 3.141592653589793d)) / 2) * n);
    }
}
