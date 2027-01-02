package dev.togo.rider.offlinemap.nav;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.util.Log;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.nav.NavLayers;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.Style;
import org.maplibre.android.style.expressions.Expression;
import org.maplibre.android.style.layers.PropertyFactory;
import org.maplibre.android.style.layers.SymbolLayer;
import org.maplibre.android.style.sources.GeoJsonSource;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.Point;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class StopPins {

    public static final float BORDER_DP = 3.0f;
    public static final float FIRST_DP = 40.0f;
    public static final float FIRST_NUMBER_SP = 17.0f;
    public static final int INK = -15656921;
    public static final String LAYER = "rider-stops-layer";
    public static final float NUMBER_SP = 14.0f;
    public static final float PIN_DP = 32.0f;
    public static final int PRI = -890341;
    public static final float SHADOW_MARGIN_DP = 6.0f;
    public static final String SOURCE = "rider-stops";
    public static final int WHITE = -1;

    public StopPins() {
    }

    private static Integer cssHex(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        try {
            if (length != 3 && length != 4) {
                if (length != 8) {
                    return null;
                }
                int parseLong = (int) Long.parseLong(str, 16);
                return Integer.valueOf(((parseLong & 255) << 24)
                        | (parseLong >>> 8));
            }
            int parseInt = Integer.parseInt(str, 16);
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                i = (i << 8) | (((parseInt >>> (((length - i2) - 1) * 4))
                        & 15) * 17);
            }
            return Integer.valueOf(length == 3 ? i | -16777216
                    : (i >>> 8) | ((i & 255) << 24));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static final boolean install$lambda$2(MapLibreMap map,
            Function1 onPick, Function0 onMapTap, LatLng latLng) {
        Intrinsics.checkNotNullParameter(map, "$map");
        Intrinsics.checkNotNullParameter(onPick, "$onPick");
        Intrinsics.checkNotNullParameter(onMapTap, "$onMapTap");
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        PointF screenLocation = map.getProjection().toScreenLocation(latLng);
        List queryRenderedFeatures =
                map.queryRenderedFeatures(screenLocation, LAYER);
        float density = Resources.getSystem().getDisplayMetrics().density;
        String picked = null;
        int best = 0;
        for (Object obj : queryRenderedFeatures) {
            Feature feature = (Feature) obj;
            Number numberProperty = feature.getNumberProperty("n");
            if (numberProperty != null) {
                int n = numberProperty.intValue();
                if (n > best) {
                    Point point = (Point) feature.geometry();
                    if (point != null) {
                        PointF pinLocation = map.getProjection()
                                .toScreenLocation(new LatLng(point.latitude(),
                                        point.longitude()));
                        float dx = screenLocation.x - pinLocation.x;
                        float dy = screenLocation.y - pinLocation.y;
                        float dist2 = (dx * dx) + (dy * dy);
                        float radius = (n == 1 ? 20.0f : 16.0f) * density;
                        if (dist2 <= radius * radius) {
                            String id = feature.getStringProperty("id");
                            if (id != null) {
                                picked = id;
                                best = n;
                            }
                        }
                    }
                }
            }
        }
        if (picked == null) {
            return ((Boolean) onMapTap.invoke()).booleanValue();
        }
        Log.i("RiderStops", "nav-stops picked=" + picked);
        onPick.invoke(picked);
        return true;
    }

    public final String imageId(int number) {
        return "stop-pin-" + number;
    }

    public final String features(List stops) throws JSONException {
        Intrinsics.checkNotNullParameter(stops, "stops");
        ArrayList arrayList = new ArrayList(
                CollectionsKt.collectionSizeOrDefault(stops, 10));
        int i = 0;
        for (Object obj : stops) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StopPins.Stop stop = (StopPins.Stop) obj;
            arrayList.add(new JSONObject().put("type", "Feature")
                    .put("geometry", new JSONObject().put("type", "Point")
                            .put("coordinates", new JSONArray()
                                    .put(stop.getLng()).put(stop.getLat())))
                    .put("properties", new JSONObject().put("id", stop.getId())
                            .put("n", i2).put("img", imageId(i2))
                            .put("first", i == 0)));
            i = i2;
        }
        String json = new JSONObject().put("type", "FeatureCollection")
                .put("features", new JSONArray((Collection) arrayList))
                .toString();
        Intrinsics.checkNotNullExpressionValue(json, "toString(...)");
        return json;
    }

    public static /* synthetic */ void install$default(StopPins self,
            MapLibreMap map, Style style, List stops, float density,
            Typeface typeface, Function1 onPick, Function0 onMapTap,
            int mask, Object marker) throws JSONException {
        if ((mask & 64) != 0) {
            onMapTap = new Function0() {
                @Override public Object invoke() {
                    return Boolean.valueOf(false);
                }
            };
        }
        self.install(map, style, stops, density, typeface, onPick, onMapTap);
    }

    public final void install(final MapLibreMap map, Style style, List stops,
            float density, Typeface typeface, final Function1 onPick,
            final Function0 onMapTap) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onMapTap, "onMapTap");
        NavLayers.INSTANCE.registerPins(stops);
        if (stops.isEmpty()) {
            NavLayers.INSTANCE.clear(style);
        } else {
            NavLayers.INSTANCE.refreshTrip(style);
        }
        clear(style);
        if (stops.isEmpty()) {
            Log.i("RiderStops", "nav-stops count=0 rendered=0");
            return;
        }
        Iterator it = stops.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StopPins.Stop stop = (StopPins.Stop) next;
            style.addImage(imageId(i2),
                    bitmap(i2, i == 0, stop.getZoneHex(), density, typeface));
            i = i2;
        }
        style.addSource(new GeoJsonSource(SOURCE, features(stops)));
        style.addLayer(new SymbolLayer(LAYER, SOURCE).withProperties(
                PropertyFactory.iconImage(Expression.get("img")),
                PropertyFactory.iconAllowOverlap(Boolean.valueOf(true)),
                PropertyFactory.iconIgnorePlacement(Boolean.valueOf(true)),
                PropertyFactory.iconAnchor("center"),
                PropertyFactory.symbolSortKey(Expression.get("n")),
                PropertyFactory.symbolZOrder("auto")));
        Log.i("RiderStops", "nav-stops count=" + stops.size()
                + " rendered=" + stops.size());
        Nav053.installClick(map, new MapLibreMap.OnMapClickListener() {
            @Override public boolean onMapClick(LatLng latLng) {
                return StopPins.install$lambda$2(map, onPick, onMapTap,
                        latLng);
            }
        });
        Nav053.maybeFit(map, stops);
    }

    public final void clear(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getLayer(LAYER) != null) {
            style.removeLayer(LAYER);
        }
        if (style.getSource(SOURCE) != null) {
            style.removeSource(SOURCE);
        }
    }

    public final Integer softZone(String hex) {
        if (hex == null) {
            return null;
        }
        String obj = StringsKt.trim(hex).toString();
        String removePrefix = StringsKt.removePrefix(obj, "#");
        if (removePrefix.length() != 6) {
            return cssHex(removePrefix);
        }
        Integer intOrNull = StringsKt.toIntOrNull(removePrefix, 16);
        if (intOrNull == null) {
            return null;
        }
        int intValue = intOrNull.intValue();
        double r = ((intValue >> 16) & 255) / 255.0d;
        double g = ((intValue >> 8) & 255) / 255.0d;
        double b = (intValue & 255) / 255.0d;
        double max = Math.max(r, Math.max(g, b));
        double min = Math.min(r, Math.min(g, b));
        double sum = max + min;
        double lightness = sum / 2.0d;
        double delta = max - min;
        double hue;
        double saturation;
        if (delta > 0.0d) {
            double denom = lightness > 0.5d ? (2 - max) - min : sum;
            saturation = delta / denom;
            double h;
            if (max == r) {
                h = ((g - b) / delta) % 6.0d;
            } else if (max == g) {
                h = ((b - r) / delta) + 2.0d;
            } else {
                h = ((r - g) / delta) + 4.0d;
            }
            hue = h * 60.0d;
            if (hue < 0.0d) {
                hue += 360.0d;
            }
        } else {
            hue = 0.0d;
            saturation = 0.0d;
        }
        double s2 = Math.min(saturation * 0.55d, 0.62d);
        double l2 = Math.min(Math.max(lightness, 0.34d), 0.46d);
        double c = (1 - Math.abs((2 * l2) - 1)) * s2;
        double x = (1 - Math.abs(((hue / 60.0d) % 2) - 1)) * c;
        double m = l2 - (c / 2);
        Triple triple;
        if (hue < 60.0d) {
            triple = new Triple(Double.valueOf(c), Double.valueOf(x),
                    Double.valueOf(0.0d));
        } else if (hue < 120.0d) {
            triple = new Triple(Double.valueOf(x), Double.valueOf(c),
                    Double.valueOf(0.0d));
        } else if (hue < 180.0d) {
            triple = new Triple(Double.valueOf(0.0d), Double.valueOf(c),
                    Double.valueOf(x));
        } else if (hue < 240.0d) {
            triple = new Triple(Double.valueOf(0.0d), Double.valueOf(x),
                    Double.valueOf(c));
        } else if (hue < 300.0d) {
            triple = new Triple(Double.valueOf(x), Double.valueOf(0.0d),
                    Double.valueOf(c));
        } else {
            triple = new Triple(Double.valueOf(c), Double.valueOf(0.0d),
                    Double.valueOf(x));
        }
        // Color.rgb(r,g,b) حسابيًا بنفس النتيجة حرفيًا
        // (-16777216 | r<<16 | g<<8 | b) عشان الاختبار الذهبي
        // يشتغل على JVM من غير android.jar stub.
        int red = RangesKt.coerceIn(MathKt.roundToInt(
                (((Number) triple.component1()).doubleValue() + m) * 255),
                0, 255);
        int green = RangesKt.coerceIn(MathKt.roundToInt(
                (((Number) triple.component2()).doubleValue() + m) * 255),
                0, 255);
        int blue = RangesKt.coerceIn(MathKt.roundToInt(
                (((Number) triple.component3()).doubleValue() + m) * 255),
                0, 255);
        return Integer.valueOf(-16777216 | (red << 16) | (green << 8)
                | blue);
    }

    public final int background(boolean first, String zoneHex) {
        if (first) {
            return PRI;
        }
        Integer softZone = softZone(zoneHex);
        if (softZone != null) {
            return softZone.intValue();
        }
        return INK;
    }

    public static /* synthetic */ Bitmap bitmap$default(StopPins self,
            int number, boolean first, String zoneHex, float density,
            Typeface typeface, int mask, Object marker) {
        if ((mask & 16) != 0) {
            typeface = null;
        }
        return self.bitmap(number, first, zoneHex, density, typeface);
    }

    public final Bitmap bitmap(int number, boolean first, String zoneHex,
            float density, Typeface typeface) {
        int size = MathKt.roundToInt((first ? FIRST_DP : PIN_DP) * density);
        int canvasSize = (MathKt.roundToInt(12.0f * density) * 2) + size;
        Bitmap bitmap = Bitmap.createBitmap(canvasSize, canvasSize,
                Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmap);
        float centre = canvasSize / 2.0f;
        Paint paint = new Paint(1);
        paint.setColor(background(first, zoneHex));
        paint.setStyle(Paint.Style.FILL);
        paint.setShadowLayer((16.0f * density) / 2.0f, 0.0f,
                (4.0f * density) / 2.0f, 1426063360);
        float border = BORDER_DP * density;
        float radius = (size / 2.0f) - (border / 2.0f);
        canvas.drawCircle(centre, centre, radius, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(WHITE);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(border);
        canvas.drawCircle(centre, centre, radius, paint2);
        Paint paint3 = new Paint(1);
        paint3.setColor(WHITE);
        paint3.setTextSize((first ? FIRST_NUMBER_SP : NUMBER_SP) * density);
        paint3.setTextAlign(Paint.Align.CENTER);
        Typeface create = typeface == null ? null : Typeface.create(typeface, 1);
        if (create == null) {
            create = Typeface.create(Typeface.DEFAULT, 1);
        }
        paint3.setTypeface(create);
        paint3.setTextLocale(Locale.US);
        canvas.drawText(String.valueOf(number), centre,
                centre - ((paint3.descent() + paint3.ascent()) / 2.0f),
                paint3);
        return bitmap;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.StopPins بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.StopPins INSTANCE = new dev.togo.rider.offlinemap.nav.StopPins();
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static boolean access$r8$lambda$aJRW0vj_X7UX4MKOJum7gFPT1z0(org.maplibre.android.maps.MapLibreMap a0, kotlin.jvm.functions.Function1 a1, kotlin.jvm.functions.Function0 a2, org.maplibre.android.geometry.LatLng a3) {
        boolean p0 = install$lambda$2(a0, a1, a2, a3);
        return p0;
    }
    public static final class Stop {

        protected final String id;
        protected final double lat;
        protected final double lng;
        protected final String zoneHex;

        public Stop(String id, double lat, double lng, String zoneHex) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.lat = lat;
            this.lng = lng;
            this.zoneHex = zoneHex;
        }

        public final String getId() { return id; }
        public final String component1() { return id; }
        public final double getLat() { return lat; }
        public final double component2() { return lat; }
        public final double getLng() { return lng; }
        public final double component3() { return lng; }
        public final String getZoneHex() { return zoneHex; }
        public final String component4() { return zoneHex; }
        public final dev.togo.rider.offlinemap.nav.StopPins.Stop copy(String id, double lat, double lng, String zoneHex) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new dev.togo.rider.offlinemap.nav.StopPins.Stop(id, lat, lng, zoneHex);
        }

        public static dev.togo.rider.offlinemap.nav.StopPins.Stop copy$default(dev.togo.rider.offlinemap.nav.StopPins.Stop self, String id, double lat, double lng, String zoneHex,
                int mask, Object marker) {
            if ((mask & 1) != 0) id = self.id;
            if ((mask & 2) != 0) lat = self.lat;
            if ((mask & 4) != 0) lng = self.lng;
            if ((mask & 8) != 0) zoneHex = self.zoneHex;
            return self.copy(id, lat, lng, zoneHex);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof dev.togo.rider.offlinemap.nav.StopPins.Stop)) return false;
            dev.togo.rider.offlinemap.nav.StopPins.Stop o = (dev.togo.rider.offlinemap.nav.StopPins.Stop) other;
            if (!Intrinsics.areEqual(id, o.id)) return false;
            if (Double.compare(lat, o.lat) != 0) return false;
            if (Double.compare(lng, o.lng) != 0) return false;
            if (!Intrinsics.areEqual(zoneHex, o.zoneHex)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = id.hashCode();
            result = result * 31 + Double.hashCode(lat);
            result = result * 31 + Double.hashCode(lng);
            result = result * 31 + (zoneHex != null ? zoneHex.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "Stop(id=" + id
                + ", lat=" + lat
                + ", lng=" + lng
                + ", zoneHex=" + zoneHex
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.nav.StopPins.Stop
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Stop(java.lang.String a0, double a1, double a2, java.lang.String a3, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, a2, (mask & 8) != 0 ? null : a3);
        }
    }
}
