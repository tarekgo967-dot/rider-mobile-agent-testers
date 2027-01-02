package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.SpeedModel;
import dev.togo.rider.source18419.*;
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

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RouteOrder {

    public RouteOrder() {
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

    public static RouteOrder.Result order$default(RouteOrder self, List stops,
            String first, List locked, Function2 distance, int mask,
            Object marker) {
        if ((mask & 8) != 0) distance = null;
        return self.order(stops, first, locked, distance);
    }

    public final RouteOrder.Result order(List stops, String first, List locked,
            final Function2 distance) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        ArrayList located = new ArrayList();
        for (Object item : stops) {
            RouteOrder.Stop stop = (RouteOrder.Stop) item;
            if (stop.getLat() != null && stop.getLng() != null) {
                located.add(stop);
            }
        }
        int withoutPosition = stops.size() - located.size();
        if (locked != null && !locked.isEmpty()) {
            ArrayList result = new ArrayList(locked);
            for (Object item : located) {
                String id = ((RouteOrder.Stop) item).getId();
                if (!locked.contains(id)) result.add(id);
            }
            return new RouteOrder.Result(result, "locked", withoutPosition);
        }
        if (located.isEmpty()) {
            return new RouteOrder.Result(Collections.emptyList(), "empty",
                withoutPosition);
        }
        Function2 measure = distance != null ? distance : new Function2() {
            @Override public Object invoke(Object a, Object b) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                RouteOrder.Stop from = (RouteOrder.Stop) a;
                RouteOrder.Stop to = (RouteOrder.Stop) b;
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
            RouteOrder.Stop stop = (RouteOrder.Stop) item;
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
            RouteOrder.Stop current = (RouteOrder.Stop) byId.get(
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
        return new RouteOrder.Result(result, basis, withoutPosition);
    }

    public static final double access$straight(RouteOrder self,
            RouteOrder.Stop a, RouteOrder.Stop b) {
        return ((RouteOrder) self).straight(a, b);
    }

    private final double straight(RouteOrder.Stop a, RouteOrder.Stop b) {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.RouteOrder INSTANCE = new dev.togo.rider.offlinemap.RouteOrder();
    public static final class Result {

        protected final List ids;
        protected final String basis;
        protected final int withoutPosition;

        public Result(List ids, String basis, int withoutPosition) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            Intrinsics.checkNotNullParameter(basis, "basis");
            this.ids = ids;
            this.basis = basis;
            this.withoutPosition = withoutPosition;
        }

        public final List getIds() { return ids; }
        public final List component1() { return ids; }
        public final String getBasis() { return basis; }
        public final String component2() { return basis; }
        public final int getWithoutPosition() { return withoutPosition; }
        public final int component3() { return withoutPosition; }
        public final RouteOrder.Result copy(List ids, String basis, int withoutPosition) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            Intrinsics.checkNotNullParameter(basis, "basis");
            return new RouteOrder.Result(ids, basis, withoutPosition);
        }

        public static RouteOrder.Result copy$default(RouteOrder.Result self, List ids, String basis, int withoutPosition,
                int mask, Object marker) {
            if ((mask & 1) != 0) ids = self.ids;
            if ((mask & 2) != 0) basis = self.basis;
            if ((mask & 4) != 0) withoutPosition = self.withoutPosition;
            return self.copy(ids, basis, withoutPosition);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof RouteOrder.Result)) return false;
            RouteOrder.Result o = (RouteOrder.Result) other;
            if (!Intrinsics.areEqual(ids, o.ids)) return false;
            if (!Intrinsics.areEqual(basis, o.basis)) return false;
            if (withoutPosition != o.withoutPosition) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = ids.hashCode();
            result = result * 31 + basis.hashCode();
            result = result * 31 + withoutPosition;
            return result;
        }

        @Override public String toString() {
            return "Result(ids=" + ids
                + ", basis=" + basis
                + ", withoutPosition=" + withoutPosition
                + ")";
        }
    }
    public static final class Stop {

        protected final String id;
        protected final Double lat;
        protected final Double lng;

        public Stop(String id, Double lat, Double lng) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.lat = lat;
            this.lng = lng;
        }

        public final String getId() { return id; }
        public final String component1() { return id; }
        public final Double getLat() { return lat; }
        public final Double component2() { return lat; }
        public final Double getLng() { return lng; }
        public final Double component3() { return lng; }
        public final RouteOrder.Stop copy(String id, Double lat, Double lng) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new RouteOrder.Stop(id, lat, lng);
        }

        public static RouteOrder.Stop copy$default(RouteOrder.Stop self, String id, Double lat, Double lng,
                int mask, Object marker) {
            if ((mask & 1) != 0) id = self.id;
            if ((mask & 2) != 0) lat = self.lat;
            if ((mask & 4) != 0) lng = self.lng;
            return self.copy(id, lat, lng);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof RouteOrder.Stop)) return false;
            RouteOrder.Stop o = (RouteOrder.Stop) other;
            if (!Intrinsics.areEqual(id, o.id)) return false;
            if (!Intrinsics.areEqual(lat, o.lat)) return false;
            if (!Intrinsics.areEqual(lng, o.lng)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = id.hashCode();
            result = result * 31 + (lat != null ? lat.hashCode() : 0);
            result = result * 31 + (lng != null ? lng.hashCode() : 0);
            return result;
        }

        @Override public String toString() {
            return "Stop(id=" + id
                + ", lat=" + lat
                + ", lng=" + lng
                + ")";
        }
    }
}
