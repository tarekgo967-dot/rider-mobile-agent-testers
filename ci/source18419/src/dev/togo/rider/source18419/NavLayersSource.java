package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.StopPins;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.Style;
import org.maplibre.android.style.layers.LineLayer;
import org.maplibre.android.style.layers.PropertyFactory;
import org.maplibre.android.style.sources.GeoJsonSource;

/**
 * 18462: نقل NavLayers (طبقات خطوط الملاحة على الخريطة: leg/trip/
 * alternatives، الخريطة من الممنوعات شكلًا وأداءً) من smali إلى
 * سورس Java مترجم، نقل حرفي بلا أي تغيير: نفس أسماء المصادر
 * والطبقات والألوان والعروض والشفافية وترتيب الطبقات تحت
 * rider-stops-layer ومنطق homeFirstLeg/isPin/nearDeg وحدوده
 * (1e-6 و0.002 و0.0012) ونصوص GeoJSON. الغلاف NavLayers في
 * smali يرث هذا السورس ويحتفظ بـINSTANCE وclinit والكونستركتور
 * الخاص؛ الثوابت وحالة homePins/lastTrip/legFromNav هنا. ثلاث
 * لامبدات (lineJson$coords$1 وupdateAlternatives$features$2
 * وcoords$1) اتحذفت وحلّت محلها مجهول Java بنفس السلوك.
 * jadx فكّ الكلاس (237 سطرًا) واتحقق ضد smali tree161؛
 * ALTERNATIVE_LINE رقم حرفي -7035976 من smali، وحلقة isPin
 * الفارغة في updateTrip حرفية كما في smali بلا أثر.
 */
public class NavLayersSource {
    private static final String ALTS_CASING_LAYER = "nav-alts-casing";
    private static final String ALTS_LINE_LAYER = "nav-alts-line";
    private static final String ALTS_SOURCE = "nav-alts";
    private static final String CASING_LAYER = "nav-leg-casing";
    private static final String LEG_SOURCE = "nav-leg";
    private static final String LINE_LAYER = "nav-leg-line";
    private static final String TRIP_LAYER = "nav-trip-line";
    private static final String TRIP_SOURCE = "nav-trip";
    private static List homePins;
    private static List lastTrip;
    private static boolean legFromNav;
        private static final int ALTERNATIVE_CASING = -1;
    private static final int ALTERNATIVE_LINE = -7035976;

    private final boolean homeFirstLeg(List list) {
        List list2;
        return (legFromNav || (list2 = homePins) == null || list2.isEmpty() || list.size() < 2 || isPin((LatLng) list.get(0))) ? false : true;
    }

    private final boolean isPin(LatLng latLng) {
        List list = homePins;
        if (list == null) {
            return false;
        }
        double latitude = latLng.getLatitude();
        double longitude = latLng.getLongitude();
        for (Object item : list) {
            LatLng latLng2 = (LatLng) item;
            if (Math.abs(latitude - latLng2.getLatitude()) <= 1.0E-6d && Math.abs(longitude - latLng2.getLongitude()) <= 1.0E-6d) {
                return true;
            }
        }
        return false;
    }

    private final boolean nearDeg(LatLng latLng, LatLng latLng2, double d) {
        return Math.abs(latLng.getLatitude() - latLng2.getLatitude()) <= d && Math.abs(latLng.getLongitude() - latLng2.getLongitude()) <= d;
    }

    private final void writeSource(Style style, String str, List list) {
        GeoJsonSource geoJsonSource = (GeoJsonSource) style.getSourceAs(str);
        if (geoJsonSource != null) {
            geoJsonSource.setGeoJson(lineJson(list));
        }
    }

    public final void refreshTrip(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        List list = lastTrip;
        if (list == null || !homeFirstLeg(list)) {
            return;
        }
        updateTrip(style, list);
    }

    public final void registerPins(List stops) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        ArrayList arrayList = new ArrayList();
        Iterator it = stops.iterator();
        while (it.hasNext()) {
            StopPins$Stop stop = (StopPins$Stop) it.next();
            arrayList.add(new LatLng(stop.getLat(), stop.getLng()));
        }
        homePins = arrayList;
    }

    public final void updateLeg(Style style, List points) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(points, "points");
        legFromNav = true;
        writeSource(style, LEG_SOURCE, points);
    }

    public final void updateTrip(Style style, List points) {
        List list;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(points, "points");
        install(style, 1.0f);
        if (legFromNav && (list = lastTrip) != null && list.size() > points.size() + 2 && !points.isEmpty() && isPin((LatLng) points.get(0)) && nearDeg((LatLng) points.get(points.size() - 1), (LatLng) list.get(list.size() - 1), 0.002d)) {
            writeSource(style, TRIP_SOURCE, list);
            return;
        }
        if (legFromNav && points.size() >= 2 && isPin((LatLng) points.get(0))) {
            int size = points.size();
            for (int i = 0; i < size; i++) {
                if (isPin((LatLng) points.get(i))) {
                }
            }
            writeSource(style, TRIP_SOURCE, new ArrayList());
            return;
        }
        lastTrip = new ArrayList(points);
        if (homeFirstLeg(points)) {
            LatLng latLng = (LatLng) homePins.get(0);
            int size2 = points.size();
            for (int i2 = 1; i2 < size2; i2++) {
                if (nearDeg((LatLng) points.get(i2), latLng, 0.0012d)) {
                    legFromNav = false;
                    writeSource(style, LEG_SOURCE, points.subList(0, i2 + 1));
                    writeSource(style, TRIP_SOURCE, points.subList(i2, points.size()));
                    return;
                }
            }
        }
        if (!legFromNav) {
            writeSource(style, LEG_SOURCE, new ArrayList());
        }
        writeSource(style, TRIP_SOURCE, points);
    }

    protected NavLayersSource() {
    }

    public final void install(Style style, float density) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getSource(LEG_SOURCE) == null) {
            style.addSource(new GeoJsonSource(LEG_SOURCE, "{\"type\":\"FeatureCollection\",\"features\":[]}"));
        }
        if (style.getSource(TRIP_SOURCE) == null) {
            style.addSource(new GeoJsonSource(TRIP_SOURCE, "{\"type\":\"FeatureCollection\",\"features\":[]}"));
        }
        if (style.getLayer(TRIP_LAYER) == null) {
            style.addLayer(new LineLayer(TRIP_LAYER, TRIP_SOURCE).withProperties(PropertyFactory.lineColor(-7035976), PropertyFactory.lineWidth(Float.valueOf(5.0f)), PropertyFactory.lineOpacity(Float.valueOf(0.8f)), PropertyFactory.lineJoin("round"), PropertyFactory.lineCap("round")));
        }
        if (style.getSource(ALTS_SOURCE) == null) {
            style.addSource(new GeoJsonSource(ALTS_SOURCE, "{\"type\":\"FeatureCollection\",\"features\":[]}"));
        }
        if (style.getLayer(ALTS_CASING_LAYER) == null) {
            style.addLayerBelow(new LineLayer(ALTS_CASING_LAYER, ALTS_SOURCE).withProperties(PropertyFactory.lineColor(ALTERNATIVE_CASING), PropertyFactory.lineWidth(Float.valueOf(14.0f)), PropertyFactory.lineJoin("round"), PropertyFactory.lineCap("round")), TRIP_LAYER);
        }
        if (style.getLayer(ALTS_LINE_LAYER) == null) {
            style.addLayerBelow(new LineLayer(ALTS_LINE_LAYER, ALTS_SOURCE).withProperties(PropertyFactory.lineColor(ALTERNATIVE_LINE), PropertyFactory.lineWidth(Float.valueOf(8.0f)), PropertyFactory.lineJoin("round"), PropertyFactory.lineCap("round")), TRIP_LAYER);
        }
        if (style.getLayer(CASING_LAYER) == null) {
            LineLayer withProperties = new LineLayer(CASING_LAYER, LEG_SOURCE).withProperties(PropertyFactory.lineColor(-1), PropertyFactory.lineWidth(Float.valueOf(12.0f)), PropertyFactory.lineJoin("round"), PropertyFactory.lineCap("round"));
            if (style.getLayer("rider-stops-layer") != null) {
                style.addLayerBelow(withProperties, "rider-stops-layer");
            } else {
                style.addLayer(withProperties);
            }
        }
        if (style.getLayer(LINE_LAYER) == null) {
            LineLayer withProperties2 = new LineLayer(LINE_LAYER, LEG_SOURCE).withProperties(PropertyFactory.lineColor(-890341), PropertyFactory.lineWidth(Float.valueOf(7.0f)), PropertyFactory.lineJoin("round"), PropertyFactory.lineCap("round"));
            if (style.getLayer("rider-stops-layer") != null) {
                style.addLayerBelow(withProperties2, "rider-stops-layer");
            } else {
                style.addLayer(withProperties2);
            }
        }
    }

    public final void updateAlternatives(Style style, List routes) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(routes, "routes");
        GeoJsonSource geoJsonSource = (GeoJsonSource) style.getSourceAs(ALTS_SOURCE);
        if (geoJsonSource == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : routes) {
            if (((List) obj).size() >= 2) {
                arrayList.add(obj);
            }
        }
        geoJsonSource.setGeoJson("{\"type\":\"FeatureCollection\",\"features\":[" + CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, new Function1() {
            @Override
            public Object invoke(Object arg) {
                List points = (List) arg;
                Intrinsics.checkNotNullParameter(points, "points");
                return "{\"type\":\"Feature\",\"geometry\":{\"type\":\"LineString\",\"coordinates\":[" + CollectionsKt.joinToString$default(points, ",", null, null, 0, null, new Function1() {
                    @Override
                    public Object invoke(Object itArg) {
                        LatLng it = (LatLng) itArg;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return "[" + it.getLongitude() + "," + it.getLatitude() + "]";
                    }
                }, 30, null) + "]},\"properties\":{}}";
            }
        }, 30, null) + "]}");
    }

    public final void clear(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        legFromNav = false;
        lastTrip = null;
        GeoJsonSource geoJsonSource = (GeoJsonSource) style.getSourceAs(LEG_SOURCE);
        if (geoJsonSource != null) {
            geoJsonSource.setGeoJson("{\"type\":\"FeatureCollection\",\"features\":[]}");
        }
        GeoJsonSource geoJsonSource2 = (GeoJsonSource) style.getSourceAs(TRIP_SOURCE);
        if (geoJsonSource2 != null) {
            geoJsonSource2.setGeoJson("{\"type\":\"FeatureCollection\",\"features\":[]}");
        }
        GeoJsonSource geoJsonSource3 = (GeoJsonSource) style.getSourceAs(ALTS_SOURCE);
        if (geoJsonSource3 != null) {
            geoJsonSource3.setGeoJson("{\"type\":\"FeatureCollection\",\"features\":[]}");
        }
    }

    private final String lineJson(List points) {
        if (points.size() < 2) {
            return "{\"type\":\"FeatureCollection\",\"features\":[]}";
        }
        return "{\"type\":\"Feature\",\"geometry\":{\"type\":\"LineString\",\"coordinates\":[" + CollectionsKt.joinToString$default(points, ",", null, null, 0, null, new Function1() {
            @Override
            public Object invoke(Object itArg) {
                LatLng it = (LatLng) itArg;
                Intrinsics.checkNotNullParameter(it, "it");
                return "[" + it.getLongitude() + "," + it.getLatitude() + "]";
            }
        }, 30, null) + "]},\"properties\":{}}";
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.NavLayers بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.NavLayers clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.NavLayers();
    }
}
