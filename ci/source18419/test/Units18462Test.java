import dev.togo.rider.offlinemap.Capsule498;
import dev.togo.rider.offlinemap.MapMarkers;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.Capsule498Source;
import dev.togo.rider.source18419.MapMarkersCompanionSource;
import dev.togo.rider.source18419.MapMarkersSource;
import dev.togo.rider.source18419.NavLayersSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.offlinemap.nav.NavLayers;
import dev.togo.rider.offlinemap.nav.StopPins;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.Style;

/** اختبار وحدات 18462: Capsule498+MapMarkers+NavLayers (كبسولة
 * الأوردرات ورسم الخريطة، من الممنوعات شكلًا وأداءً). قيم ذهبية
 * من smali tree161؛ الرسم الحي والطبقات على الخريطة بوابة Revyl
 * بمقارنة لقطات قبل/بعد. */
public class Units18462Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static OrdersPage.Order order(String id) {
        return new OrdersPage.Order(id, "n", "r", "z", "a", null, null,
                false, "k", null, null, null, null, null, null, null,
                null, null, null, null, null, false, null, null);
    }
    static List<String> ids(List list) {
        List<String> out = new ArrayList<String>();
        for (Object o : list) out.add(((OrdersPage.Order) o).getId());
        return out;
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(Capsule498.class.getSuperclass() == Capsule498Source.class,
           "capsule wrapper");
        ok(MapMarkers.class.getSuperclass() == MapMarkersSource.class,
           "markers wrapper");
        ok(MapMarkers.Companion.class.getSuperclass()
                == MapMarkersCompanionSource.class, "companion wrapper");
        ok(NavLayers.class.getSuperclass() == NavLayersSource.class,
           "navlayers wrapper");
        ok(MapMarkersSource.class.getSuperclass()
                == android.view.View.class, "markers superclass");
        ok(android.view.View.OnClickListener.class
                .isAssignableFrom(Capsule498Source.class),
           "capsule listener");
        ok(MapMarkers.class.getConstructor(android.content.Context.class)
                != null, "markers ctor");
        ok(MapMarkers.class.getDeclaredField("Companion").getType()
                == MapMarkers.Companion.class, "Companion field");
        ok(NavLayers.class.getDeclaredField("INSTANCE").getType()
                == NavLayers.class, "navlayers INSTANCE field");
        ok(Modifier.isPrivate(Capsule498.class
                .getDeclaredConstructor(int.class).getModifiers()),
           "capsule private ctor");
        ok(Modifier.isPrivate(NavLayers.class
                .getDeclaredConstructor().getModifiers()),
           "navlayers private ctor");

        // توقيعات Capsule498 كما في smali
        Class<?> c = Capsule498Source.class;
        for (String s : new String[]{"afterTime", "appointment"}) {
            Method m = c.getMethod(s, String.class);
            ok(m.getReturnType() == String.class
                    && Modifier.isStatic(m.getModifiers()), s);
        }
        ok(c.getMethod("applyPick", List.class).getReturnType()
                == List.class, "applyPick sig");
        ok(c.getMethod("putZone", String.class, String.class) != null,
           "putZone sig");
        ok(c.getMethod("setPicked", String.class) != null, "setPicked sig");
        ok(c.getMethod("zoneColor", String.class).getReturnType()
                == Integer.class, "zoneColor sig");
        ok(c.getMethod("iconButton", android.content.Context.class,
                int.class, String.class).getReturnType()
                == android.widget.FrameLayout.class, "iconButton sig");
        ok(c.getMethod("confirm", android.content.Context.class,
                String.class, String.class,
                android.content.DialogInterface.OnClickListener.class)
                != null, "confirm sig");
        ok(c.getMethod("bottomSheet", android.app.Dialog.class) != null,
           "bottomSheet sig");
        ok(c.getMethod("onClick", android.view.View.class) != null,
           "onClick sig");
        for (String f : new String[]{"ZONES", "pickedId", "dialog",
                "listener", "mode", "phone"}) {
            ok(c.getDeclaredField(f) != null, "capsule field " + f);
        }

        // afterTime ذهبي
        eq(Capsule498.afterTime(null), null, "afterTime null");
        eq(Capsule498.afterTime("null"), null, "afterTime null-text");
        eq(Capsule498.afterTime(""), null, "afterTime empty");
        eq(Capsule498.afterTime("2027-01-02T00:00:00Z"),
           "\u0628\u0639\u062f 02:00", "afterTime cairo");
        eq(Capsule498.afterTime("2027-01-02T10:30:00Z"),
           "\u0628\u0639\u062f 12:30", "afterTime cairo2");
        eq(Capsule498.afterTime("garbage"), "garbage",
           "afterTime invalid passthrough");

        // appointment ذهبي: أيام الأسبوع 2027-01-02..08
        eq(Capsule498.appointment(null), null, "appointment null");
        eq(Capsule498.appointment("null"), null, "appointment null-text");
        eq(Capsule498.appointment("short"), "short",
           "appointment short passthrough");
        String[] days = {"\u0627\u0644\u0633\u0628\u062a",
            "\u0627\u0644\u0623\u062d\u062f",
            "\u0627\u0644\u0627\u062b\u0646\u064a\u0646",
            "\u0627\u0644\u062b\u0644\u0627\u062b\u0627\u0621",
            "\u0627\u0644\u0623\u0631\u0628\u0639\u0627\u0621",
            "\u0627\u0644\u062e\u0645\u064a\u0633",
            "\u0627\u0644\u062c\u0645\u0639\u0629"};
        for (int i = 0; i < 7; i++) {
            String date = "2027-01-0" + (2 + i);
            eq(Capsule498.appointment(date + "T00:00:00"),
               days[i] + " 0" + (2 + i) + "-01-2027",
               "appointment " + date);
        }
        eq(Capsule498.appointment("2027-13-40T00:00:00"),
           "\u0627\u0644\u0623\u0631\u0628\u0639\u0627\u0621 40-13-2027",
           "appointment overflow calendar");

        // applyPick: المختار أولًا والباقي بترتيبه الأصلي
        List<OrdersPage.Order> orders = Arrays.asList(
                order("a"), order("b"), order("c"), order("d"));
        Capsule498.setPicked(null);
        ok(Capsule498.applyPick(orders) == orders, "pick none same list");
        Capsule498.setPicked("c");
        eq(ids(Capsule498.applyPick(orders)),
           Arrays.asList("c", "a", "b", "d"), "pick c first");
        Capsule498.setPicked("a");
        eq(ids(Capsule498.applyPick(orders)),
           Arrays.asList("a", "b", "c", "d"), "pick a first");
        Capsule498.setPicked("d");
        eq(ids(Capsule498.applyPick(orders)),
           Arrays.asList("d", "a", "b", "c"), "pick d first");
        Capsule498.setPicked("missing");
        ok(Capsule498.applyPick(orders) == orders,
           "pick missing same list");
        ok(Capsule498.applyPick(null) == null, "pick null list");
        Capsule498.setPicked(null);
        eq(ids(orders), Arrays.asList("a", "b", "c", "d"),
           "original order untouched");

        // putZone/zoneColor
        eq(Capsule498.zoneColor(null), null, "zone null id");
        eq(Capsule498.zoneColor("nope-18462"), null, "zone unknown");
        Capsule498.putZone(null, "#FF0000");
        Capsule498.putZone("z18462", "#FF0000");
        ok(Capsule498.zoneColor("z18462") != null, "zone color present");
        Capsule498.putZone("z18462b", null);
        eq(Capsule498.zoneColor("z18462b"), null, "zone null hex");

        // توقيعات MapMarkers كما في smali (وارد MainActivity)
        Class<?> m = MapMarkersSource.class;
        ok(m.getMethod("bindProjection",
                kotlin.jvm.functions.Function2.class) != null,
           "bindProjection sig");
        ok(m.getMethod("setPlaces", kotlin.Pair.class, kotlin.Pair.class,
                String.class) != null, "setPlaces sig");
        ok(m.getMethod("setReturnPoint", Double.class, Double.class,
                String.class) != null, "setReturnPoint sig");
        ok(m.getMethod("getOnReturnCleared").getReturnType()
                == kotlin.jvm.functions.Function0.class,
           "getOnReturnCleared sig");
        ok(m.getMethod("setOnReturnCleared",
                kotlin.jvm.functions.Function0.class) != null,
           "setOnReturnCleared sig");
        ok(m.getMethod("onTouchEvent", android.view.MotionEvent.class)
                .getReturnType() == boolean.class, "onTouchEvent sig");
        ok(m.getDeclaredMethod("onDraw", android.graphics.Canvas.class)
                != null, "onDraw sig");
        for (String f : new String[]{"TAG", "activeKey", "armRect", "d",
                "edge", "fill", "glyph", "homeLat", "homeLng",
                "onReturnCleared", "project", "retArmUntil",
                "retArmVisible", "retId", "retLat", "retLng", "retRect",
                "shadow", "workLat", "workLng"}) {
            ok(m.getDeclaredField(f) != null, "markers field " + f);
        }
        Field tag = m.getDeclaredField("TAG");
        tag.setAccessible(true);
        eq(tag.get(null), "rider-markers", "TAG value");

        // توقيعات NavLayers كما في smali (وارد MainActivity/NavSession)
        Class<?> v = NavLayersSource.class;
        ok(v.getMethod("clear", Style.class) != null, "clear sig");
        ok(v.getMethod("install", Style.class, float.class) != null,
           "install sig");
        ok(v.getMethod("refreshTrip", Style.class) != null,
           "refreshTrip sig");
        ok(v.getMethod("registerPins", List.class) != null,
           "registerPins sig");
        ok(v.getMethod("updateAlternatives", Style.class, List.class)
                != null, "updateAlternatives sig");
        ok(v.getMethod("updateLeg", Style.class, List.class) != null,
           "updateLeg sig");
        ok(v.getMethod("updateTrip", Style.class, List.class) != null,
           "updateTrip sig");
        String[][] consts = {
            {"ALTS_CASING_LAYER", "nav-alts-casing"},
            {"ALTS_LINE_LAYER", "nav-alts-line"},
            {"ALTS_SOURCE", "nav-alts"},
            {"CASING_LAYER", "nav-leg-casing"},
            {"LEG_SOURCE", "nav-leg"},
            {"LINE_LAYER", "nav-leg-line"},
            {"TRIP_LAYER", "nav-trip-line"},
            {"TRIP_SOURCE", "nav-trip"}};
        for (String[] pair : consts) {
            Field f = v.getDeclaredField(pair[0]);
            f.setAccessible(true);
            eq(f.get(null), pair[1], "const " + pair[0]);
        }
        Field casing = v.getDeclaredField("ALTERNATIVE_CASING");
        casing.setAccessible(true);
        ok(casing.getInt(null) == -1, "ALTERNATIVE_CASING -1");
        Field altLine = v.getDeclaredField("ALTERNATIVE_LINE");
        altLine.setAccessible(true);
        ok(altLine.getInt(null) == -7035976, "ALTERNATIVE_LINE value");

        // lineJson ذهبي عبر reflection
        NavLayers layers = NavLayers.INSTANCE;
        Method lineJson = v.getDeclaredMethod("lineJson", List.class);
        lineJson.setAccessible(true);
        String empty = "{\"type\":\"FeatureCollection\",\"features\":[]}";
        eq(lineJson.invoke(layers, new ArrayList<LatLng>()), empty,
           "lineJson empty");
        eq(lineJson.invoke(layers,
                Arrays.asList(new LatLng(30.0, 31.0))), empty,
           "lineJson single");
        eq(lineJson.invoke(layers, Arrays.asList(
                new LatLng(30.0, 31.0), new LatLng(30.5, 31.25))),
           "{\"type\":\"Feature\",\"geometry\":{\"type\":\"LineString\","
           + "\"coordinates\":[[31.0,30.0],[31.25,30.5]]},"
           + "\"properties\":{}}", "lineJson two points lng-lat order");

        // registerPins/isPin/homeFirstLeg/nearDeg
        layers.registerPins(Arrays.asList(
                new StopPins.Stop("s1", 30.0, 31.0, null),
                new StopPins.Stop("s2", 30.1, 31.1, null)));
        Method isPin = v.getDeclaredMethod("isPin", LatLng.class);
        isPin.setAccessible(true);
        ok((Boolean) isPin.invoke(layers, new LatLng(30.0, 31.0)),
           "isPin exact");
        ok((Boolean) isPin.invoke(layers,
                new LatLng(30.0000005, 31.0)), "isPin within 1e-6");
        ok(!(Boolean) isPin.invoke(layers, new LatLng(30.001, 31.0)),
           "isPin outside");
        Method near = v.getDeclaredMethod("nearDeg", LatLng.class,
                LatLng.class, double.class);
        near.setAccessible(true);
        ok((Boolean) near.invoke(layers, new LatLng(30.0, 31.0),
                new LatLng(30.001, 31.001), 0.002d), "nearDeg inside");
        ok(!(Boolean) near.invoke(layers, new LatLng(30.0, 31.0),
                new LatLng(30.01, 31.0), 0.002d), "nearDeg outside");
        Method homeFirst = v.getDeclaredMethod("homeFirstLeg", List.class);
        homeFirst.setAccessible(true);
        layers.clear(new Style());
        ok((Boolean) homeFirst.invoke(layers, Arrays.asList(
                new LatLng(29.0, 30.0), new LatLng(30.0, 31.0))),
           "homeFirstLeg true");
        ok(!(Boolean) homeFirst.invoke(layers, Arrays.asList(
                new LatLng(30.0, 31.0), new LatLng(30.1, 31.1))),
           "homeFirstLeg pin first false");
        ok(!(Boolean) homeFirst.invoke(layers,
                Arrays.asList(new LatLng(29.0, 30.0))),
           "homeFirstLeg single false");

        // clear/install/update* على Style stub بلا مصادر: بلا كراش
        Style style = new Style();
        layers.install(style, 2.0f);
        ok(true, "install stub style");
        layers.updateLeg(style, Arrays.asList(
                new LatLng(30.0, 31.0), new LatLng(30.1, 31.1)));
        ok(!(Boolean) homeFirst.invoke(layers, Arrays.asList(
                new LatLng(29.0, 30.0), new LatLng(30.0, 31.0))),
           "legFromNav blocks homeFirstLeg");
        layers.clear(style);
        ok((Boolean) homeFirst.invoke(layers, Arrays.asList(
                new LatLng(29.0, 30.0), new LatLng(30.0, 31.0))),
           "clear resets legFromNav");
        layers.updateAlternatives(style, Arrays.asList(
                Arrays.asList(new LatLng(30.0, 31.0),
                        new LatLng(30.1, 31.1)),
                Arrays.asList(new LatLng(30.0, 31.0))));
        ok(true, "updateAlternatives stub style");
        layers.refreshTrip(style);
        ok(true, "refreshTrip no lastTrip");
        layers.updateTrip(style, Arrays.asList(
                new LatLng(29.0, 30.0), new LatLng(30.0, 31.0)));
        ok(true, "updateTrip stub style");

        System.out.println("Units18462Test OK " + n + " checks");
    }
}
