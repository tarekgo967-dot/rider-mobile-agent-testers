package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RouteOrder;
import dev.togo.rider.offlinemap.SpeedModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18442: نقل وحدة RouteOrder (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس locked بمفاتيح route_order_ids/
 * work_permission/route_locked، ونفس order (locked/empty/road،
 * أقرب جار بمسافة ثم id، وmeasure الافتراضية roadBetween مع
 * MAX_VALUE عند غياب إحداثي أو نتيجة غير منتهية)، ونفس straight.
 * RouteOrder في smali غلاف يرث RouteOrderSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص.
 */
public class RouteOrderSource {
    protected RouteOrderSource() {
    }

    public final List locked(JSONObject state, List openIds) {
        Intrinsics.checkNotNullParameter(openIds, "openIds");
        if (state == null) return null;
        if (!state.has("route_order_ids")) {
            JSONObject workPermission = state.optJSONObject("work_permission");
            if (workPermission != null) state = workPermission;
        }
        if (!state.optBoolean("route_locked", false)) return null;
        JSONArray ids = state.optJSONArray("route_order_ids");
        if (ids == null) return null;
        ArrayList result = new ArrayList(ids.length());
        for (int i = 0; i < ids.length(); i++) {
            String id = ids.optString(i, "");
            Intrinsics.checkNotNull(id);
            if (!id.trim().isEmpty() && openIds.contains(id)) result.add(id);
        }
        for (Object item : openIds) {
            if (!result.contains(item)) return null;
        }
        return result;
    }

    public static RouteOrder$Result order$default(RouteOrder self, List stops,
            String first, List locked, Function2 distance, int mask,
            Object marker) {
        if ((mask & 8) != 0) distance = null;
        return self.order(stops, first, locked, distance);
    }

    public final RouteOrder$Result order(List stops, String first, List locked,
            final Function2 distance) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        ArrayList located = new ArrayList();
        for (Object item : stops) {
            RouteOrder$Stop stop = (RouteOrder$Stop) item;
            if (stop.getLat() != null && stop.getLng() != null) {
                located.add(stop);
            }
        }
        int withoutPosition = stops.size() - located.size();
        if (locked != null && !locked.isEmpty()) {
            ArrayList result = new ArrayList(locked);
            for (Object item : located) {
                String id = ((RouteOrder$Stop) item).getId();
                if (!locked.contains(id)) result.add(id);
            }
            return new RouteOrder$Result(result, "locked", withoutPosition);
        }
        if (located.isEmpty()) {
            return new RouteOrder$Result(Collections.emptyList(), "empty",
                withoutPosition);
        }
        Function2 measure = distance != null ? distance : new Function2() {
            @Override public Object invoke(Object a, Object b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                RouteOrder$Stop from = (RouteOrder$Stop) a;
                RouteOrder$Stop to = (RouteOrder$Stop) b;
                double value = Double.MAX_VALUE;
                if (from.getLat() != null && from.getLng() != null
                        && to.getLat() != null && to.getLng() != null) {
                    value = SpeedModel.roadBetween(
                        from.getLat().doubleValue(),
                        from.getLng().doubleValue(),
                        to.getLat().doubleValue(), to.getLng().doubleValue());
                    if (!Double.isFinite(value)) value = Double.MAX_VALUE;
                }
                return Double.valueOf(value);
            }
        };
        String basis = "road";
        LinkedHashMap byId = new LinkedHashMap();
        ArrayList remaining = new ArrayList(located.size());
        for (Object item : located) {
            RouteOrder$Stop stop = (RouteOrder$Stop) item;
            byId.put(stop.getId(), stop);
            remaining.add(stop.getId());
        }
        ArrayList result = new ArrayList(remaining.size());
        String start = first;
        if (start != null && !remaining.contains(start)) start = null;
        if (start == null) {
            for (Object item : remaining) {
                String id = (String) item;
                if (start == null || id.compareTo(start) < 0) start = id;
            }
        }
        if (start != null) {
            result.add(start);
            remaining.remove(start);
        }
        while (!remaining.isEmpty()) {
            RouteOrder$Stop current = (RouteOrder$Stop) byId.get(
                result.get(result.size() - 1));
            ArrayList candidates = new ArrayList(remaining.size());
            for (Object item : remaining) {
                String id = (String) item;
                double value;
                if (current == null) {
                    value = 0.0d;
                } else {
                    Object target = byId.get(id);
                    Intrinsics.checkNotNull(target);
                    value = ((Double) measure.invoke(current, target))
                        .doubleValue();
                }
                candidates.add(new Pair(id, Double.valueOf(value)));
            }
            Collections.sort(candidates, new Comparator() {
                @Override public int compare(Object a, Object b) {
                    Pair left = (Pair) a;
                    Pair right = (Pair) b;
                    int byDistance = ((Double) left.getSecond())
                        .compareTo((Double) right.getSecond());
                    if (byDistance != 0) return byDistance;
                    return ((String) left.getFirst())
                        .compareTo((String) right.getFirst());
                }
            });
            String next = (String) ((Pair) candidates.get(0)).getFirst();
            result.add(next);
            remaining.remove(next);
        }
        return new RouteOrder$Result(result, basis, withoutPosition);
    }

    public static final double access$straight(RouteOrder self,
            RouteOrder$Stop a, RouteOrder$Stop b) {
        return ((RouteOrderSource) self).straight(a, b);
    }

    private final double straight(RouteOrder$Stop a, RouteOrder$Stop b) {
        if (a.getLat() == null || a.getLng() == null || b.getLat() == null
                || b.getLng() == null) {
            return Double.MAX_VALUE;
        }
        double lat1 = a.getLat().doubleValue();
        double lng1 = a.getLng().doubleValue();
        double lat2 = b.getLat().doubleValue();
        double lng2 = b.getLng().doubleValue();
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double halfLat = dLat / 2;
        double halfLng = dLng / 2;
        return 2 * 6371000.0d * Math.asin(Math.min(1.0d, Math.sqrt(
            Math.sin(halfLat) * Math.sin(halfLat)
            + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
            * Math.sin(halfLng) * Math.sin(halfLng))));
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.RouteOrder بنفس الترتيب
    public static dev.togo.rider.offlinemap.RouteOrder clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.RouteOrder();
    }
}
