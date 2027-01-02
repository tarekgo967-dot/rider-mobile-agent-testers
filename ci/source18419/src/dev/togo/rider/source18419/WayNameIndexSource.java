package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.LocalTileArchive;
import dev.togo.rider.offlinemap.WayNameIndex;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18451: نقل WayNameIndex كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree150). jadx فشل في فك tileAt
 * (bad-code dump) فأُعيدت من smali: مفتاح كاش
 * (z<<58)|(x<<29)|y، قراءة archive.tile، لوجا tile-read-failed/
 * tile-decode-failed مرة واحدة، بديل DecodedTile(4096, emptyList)،
 * ومسح الكاش لو size>64 قبل الإدخال. الغلاف يحتفظ بـCompanion
 * والثوابت وZOOMS وclinit وaccess$getZOOMS$cp؛ صادرها الوحيد
 * LocalTileArchive.tile بتوقيعه الحرفي (لم يُنقل). الأنواع
 * الداخلية package-private فلا يصلها السورس من باكدج أخرى:
 * الاستخدام الداخلي بأنواع السورس نفسها والغلافات باقية بنفس
 * الأسماء (فرق هوية كلاس داخلي خاص فقط).
 */
public class WayNameIndexSource {
    public static final int CACHE_TILES = 64;
    public static final double DEFAULT_RADIUS_METERS = 40.0d;
    public static final double EARTH_CIRCUMFERENCE_METERS = 4.0075016686E7d;
    public static final String LAYER_ROADS = "transportation";
    public static final String LAYER_ROAD_NAMES = "transportation_name";
    public static final String TAG = "WayNameIndex";
    private static final int[] ZOOMS = {16, 15, 14};

    private final LocalTileArchive archive;
    private final HashMap cache;
    private boolean decodeFailureLogged;
    private boolean fallbackLogged;
    private boolean readFailureLogged;

    public WayNameIndexSource(LocalTileArchive archive) {
        Intrinsics.checkNotNullParameter(archive, "archive");
        this.archive = archive;
        this.cache = new HashMap();
    }

    private static <T extends Throwable> void sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    private final int zigzag(int value) {
        return (-(value & 1)) ^ (value >>> 1);
    }

    public static String nameAt$default(WayNameIndex wayNameIndex, double d, double d2, double d3, int i, Object obj) {
        if ((i & 4) != 0) {
            d3 = 40.0d;
        }
        return wayNameIndex.nameAt(d, d2, d3);
    }

    public final String nameAt(double lat, double lng, double radiusMeters) {
        for (int i : ZOOMS) {
            String nameAtZoom = nameAtZoom(lat, lng, i, radiusMeters);
            if (nameAtZoom != null) {
                if (i != ArraysKt.first(ZOOMS) && !this.fallbackLogged) {
                    this.fallbackLogged = true;
                    Log.i(TAG, "zoom-fallback z=" + i + " lat=" + lat + " lng=" + lng);
                }
                return nameAtZoom;
            }
        }
        return null;
    }

    private final String nameAtZoom(double lat, double lng, int zoom, double radiusMeters) {
        String str = null;
        if (!Double.isInfinite(lat) && !Double.isNaN(lat) && !Double.isInfinite(lng) && !Double.isNaN(lng) && lat > -85.0d && lat < 85.0d) {
            int i3 = 1 << zoom;
            double radians = Math.toRadians(lat);
            double d3 = i3;
            double d4 = ((lng + 180.0d) / 360.0d) * d3;
            double log = ((1.0d - (Math.log(Math.tan(radians) + (1.0d / Math.cos(radians))) / 3.141592653589793d)) / 2.0d) * d3;
            if (!Double.isInfinite(d4) && !Double.isNaN(d4) && !Double.isInfinite(log) && !Double.isNaN(log)) {
                double cos = (Math.cos(radians) * 4.0075016686E7d) / d3;
                if (cos <= 0.0d) {
                    return null;
                }
                int floor = (int) Math.floor(d4);
                int floor2 = (int) Math.floor(log);
                double d5 = Double.MAX_VALUE;
                for (int i4 = -1; i4 < 2; i4++) {
                    for (int i5 = -1; i5 < 2; i5++) {
                        int i7 = floor + i4;
                        int i8 = floor2 + i5;
                        if (i7 < 0 || i8 < 0 || i7 >= i3 || i8 >= i3) {
                            continue;
                        }
                        WayNameIndexDecodedTileSource tileAt = tileAt(i7, i8, zoom);
                        if (tileAt != null) {
                            double extent = tileAt.getExtent();
                            double d6 = cos / extent;
                            double d7 = (d4 - i7) * extent;
                            double d8 = (log - i8) * extent;
                            for (Object o : tileAt.getRoads()) {
                                WayNameIndexNamedRoadSource namedRoad = (WayNameIndexNamedRoadSource) o;
                                double distanceUnitsTo = namedRoad.distanceUnitsTo(d7, d8) * d6;
                                if (distanceUnitsTo <= radiusMeters && distanceUnitsTo < d5 - 0.01d) {
                                    str = namedRoad.getName();
                                    d5 = distanceUnitsTo;
                                }
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    private final WayNameIndexDecodedTileSource tileAt(int tx, int ty, int zoom) {
        long key = ((long) zoom << 58) | ((long) tx << 29) | (long) ty;
        WayNameIndexDecodedTileSource cached = (WayNameIndexDecodedTileSource) this.cache.get(Long.valueOf(key));
        if (cached != null) {
            return cached;
        }
        byte[] raw = null;
        try {
            LocalTileArchive.Tile tile = this.archive.tile(zoom, tx, ty);
            if (tile != null) {
                raw = tile.getData();
            }
        } catch (Throwable th) {
            if (!this.readFailureLogged) {
                this.readFailureLogged = true;
                Log.w(TAG, "tile-read-failed z=" + zoom + " x=" + tx + " y=" + ty + " "
                        + th.getClass().getSimpleName() + ": " + th.getMessage());
            }
            raw = null;
        }
        if (raw == null) {
            return null;
        }
        WayNameIndexDecodedTileSource decoded;
        try {
            decoded = decode(raw);
        } catch (Throwable th) {
            if (!this.decodeFailureLogged) {
                this.decodeFailureLogged = true;
                Log.w(TAG, "tile-decode-failed z=" + zoom + " x=" + tx + " y=" + ty + " "
                        + th.getClass().getSimpleName() + ": " + th.getMessage());
            }
            decoded = new WayNameIndexDecodedTileSource(4096, CollectionsKt.emptyList());
        }
        if (this.cache.size() > 64) {
            this.cache.clear();
        }
        this.cache.put(Long.valueOf(key), decoded);
        return decoded;
    }

    private final WayNameIndexDecodedTileSource decode(byte[] raw) {
        if (raw.length > 2 && raw[0] == 31 && raw[1] == -117) {
            GZIPInputStream gZIPInputStream;
            try {
                gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(raw));
            } catch (Throwable th) {
                // نفس الاستثناء الأصلي بلا تغليف (لوج tile-decode-failed)
                WayNameIndexSource.<RuntimeException>sneakyThrow(th);
                return null;
            }
            try {
                raw = ByteStreamsKt.readBytes(gZIPInputStream);
                CloseableKt.closeFinally(gZIPInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(gZIPInputStream, th);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        WayNameIndexProtoSource proto = new WayNameIndexProtoSource(raw);
        int i = 4096;
        while (proto.hasMore()) {
            int varint = (int) proto.varint();
            int i2 = varint >>> 3;
            int i3 = varint & 7;
            if (i2 == 3 && i3 == 2) {
                WayNameIndexDecodedTileSource decodeLayer = decodeLayer(proto.bytes());
                if (decodeLayer != null) {
                    i = decodeLayer.getExtent();
                    arrayList.addAll(decodeLayer.getRoads());
                }
            } else {
                proto.skip(i3);
            }
        }
        return new WayNameIndexDecodedTileSource(i, arrayList);
    }

    private final WayNameIndexDecodedTileSource decodeLayer(byte[] data) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WayNameIndexProtoSource proto = new WayNameIndexProtoSource(data);
        String str = "";
        int i = 4096;
        while (proto.hasMore()) {
            int varint = (int) proto.varint();
            int i2 = varint >>> 3;
            int i3 = varint & 7;
            if (i2 == 1 && i3 == 2) {
                str = proto.string();
            } else if (i2 == 2 && i3 == 2) {
                arrayList3.add(proto.bytes());
            } else if (i2 == 3 && i3 == 2) {
                arrayList.add(proto.string());
            } else if (i2 == 4 && i3 == 2) {
                arrayList2.add(decodeValue(proto.bytes()));
            } else if (i2 == 5 && i3 == 0) {
                i = (int) proto.varint();
            } else {
                proto.skip(i3);
            }
        }
        if (!Intrinsics.areEqual(str, LAYER_ROADS) && !Intrinsics.areEqual(str, LAYER_ROAD_NAMES)) {
            return new WayNameIndexDecodedTileSource(i, CollectionsKt.emptyList());
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            Intrinsics.checkNotNull(bArr);
            WayNameIndexNamedRoadSource decodeFeature = decodeFeature(bArr, arrayList, arrayList2);
            if (decodeFeature != null) {
                arrayList4.add(decodeFeature);
            }
        }
        return new WayNameIndexDecodedTileSource(i, arrayList4);
    }

    private final String decodeValue(byte[] data) {
        WayNameIndexProtoSource proto = new WayNameIndexProtoSource(data);
        while (proto.hasMore()) {
            int varint = (int) proto.varint();
            int i = varint >>> 3;
            int i2 = varint & 7;
            if (i == 1 && i2 == 2) {
                return proto.string();
            }
            proto.skip(i2);
        }
        return null;
    }

    private final WayNameIndexNamedRoadSource decodeFeature(byte[] data, List keys, List values) {
        String str;
        WayNameIndexProtoSource proto = new WayNameIndexProtoSource(data);
        int[] iArr = null;
        int[] iArr2 = null;
        while (proto.hasMore()) {
            int varint = (int) proto.varint();
            int i = varint >>> 3;
            int i2 = varint & 7;
            if (i == 2 && i2 == 2) {
                iArr = proto.packed();
            } else if (i == 4 && i2 == 2) {
                iArr2 = proto.packed();
            } else {
                proto.skip(i2);
            }
        }
        if (iArr == null || iArr2 == null) {
            return null;
        }
        int i3 = 0;
        String str2 = null;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= iArr.length) {
                if (str2 != null) {
                    return new WayNameIndexNamedRoadSource(str2, lines(iArr2));
                }
                return null;
            }
            int i5 = iArr[i3];
            int i6 = iArr[i4];
            i3 += 2;
            if (i5 >= 0 && i5 < keys.size() && i6 >= 0 && i6 < values.size() && (str = (String) values.get(i6)) != null) {
                String str3 = (String) keys.get(i5);
                if (Intrinsics.areEqual(str3, "name:ar")) {
                    return new WayNameIndexNamedRoadSource(str, lines(iArr2));
                }
                if (Intrinsics.areEqual(str3, "name")) {
                    str2 = str;
                }
            }
        }
    }

    private final List lines(int[] geometry) {
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(8);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < geometry.length) {
            int i4 = i + 1;
            int i5 = geometry[i];
            int i6 = i5 & 7;
            int i7 = i5 >>> 3;
            if (i6 == 1 || i6 == 2) {
                for (int i8 = 0; i8 < i7; i8++) {
                    int i9 = i4 + 1;
                    if (i9 < geometry.length) {
                        i2 += zigzag(geometry[i4]);
                        i4 += 2;
                        i3 += zigzag(geometry[i9]);
                        if (i6 == 1) {
                            ArrayList arrayList3 = arrayList2;
                            if (!arrayList3.isEmpty()) {
                                arrayList.add(CollectionsKt.toDoubleArray(arrayList3));
                                arrayList2 = new ArrayList(8);
                            }
                        }
                        arrayList2.add(Double.valueOf(i2));
                        arrayList2.add(Double.valueOf(i3));
                    }
                }
            } else if (i6 == 7) {
                if (arrayList2.size() >= 4) {
                    arrayList2.add(arrayList2.get(0));
                    arrayList2.add(arrayList2.get(1));
                }
            } else {
                return arrayList;
            }
            i = i4;
        }
        ArrayList arrayList4 = arrayList2;
        if (!arrayList4.isEmpty()) {
            arrayList.add(CollectionsKt.toDoubleArray(arrayList4));
        }
        return arrayList;
    }

    // 18483: clinit WayNameIndex بنفس الترتيب (Companion ثم ZOOMS)
    public static dev.togo.rider.offlinemap.WayNameIndex.Companion
            clinit18483Companion() {
        return new dev.togo.rider.offlinemap.WayNameIndex.Companion(
                (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    public static int[] clinit18483Zooms() {
        return new int[] {16, 15, 14};
    }
}
