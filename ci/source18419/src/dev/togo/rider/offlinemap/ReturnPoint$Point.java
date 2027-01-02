package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.ReturnPoint;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18439: نقل وحدة ReturnPoint$Point (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 8 حقلًا بترتيبها، فحوص
 * Intrinsics على ['id', 'source', 'status', 'queued', 'at']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * ReturnPoint$Point في smali غلاف يرث ReturnPoint$Point.
 */
public final class ReturnPoint$Point {
    protected final String id;
    protected final double lat;
    protected final double lng;
    protected final String source;
    protected final String status;
    protected final String queued;
    protected final String after;
    protected final String at;

    public ReturnPoint$Point(String id, double lat, double lng, String source, String status, String queued, String after, String at) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(queued, "queued");
        Intrinsics.checkNotNullParameter(at, "at");
        this.id = id;
        this.lat = lat;
        this.lng = lng;
        this.source = source;
        this.status = status;
        this.queued = queued;
        this.after = after;
        this.at = at;
    }

    public final String getId() { return id; }
    public final String component1() { return id; }
    public final double getLat() { return lat; }
    public final double component2() { return lat; }
    public final double getLng() { return lng; }
    public final double component3() { return lng; }
    public final String getSource() { return source; }
    public final String component4() { return source; }
    public final String getStatus() { return status; }
    public final String component5() { return status; }
    public final String getQueued() { return queued; }
    public final String component6() { return queued; }
    public final String getAfter() { return after; }
    public final String component7() { return after; }
    public final String getAt() { return at; }
    public final String component8() { return at; }

    public final org.json.JSONObject toJson() throws org.json.JSONException {
        org.json.JSONObject out = new org.json.JSONObject()
            .put("v", 2)
            .put("id", (Object) id)
            .put("lat", lat)
            .put("lng", lng)
            .put("source", (Object) source)
            .put("status", (Object) status)
            .put("queued", (Object) queued)
            .put("after", after != null ? (Object) after
                : org.json.JSONObject.NULL)
            .put("at", (Object) at);
        Intrinsics.checkNotNullExpressionValue(out, "put(...)");
        return out;
    }

    public final ReturnPoint$Point copy(String id, double lat, double lng, String source, String status, String queued, String after, String at) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(queued, "queued");
        Intrinsics.checkNotNullParameter(at, "at");
        return new ReturnPoint$Point(id, lat, lng, source, status, queued, after, at);
    }

    public static ReturnPoint$Point copy$default(ReturnPoint$Point self, String id, double lat, double lng, String source, String status, String queued, String after, String at,
            int mask, Object marker) {
        if ((mask & 1) != 0) id = self.id;
        if ((mask & 2) != 0) lat = self.lat;
        if ((mask & 4) != 0) lng = self.lng;
        if ((mask & 8) != 0) source = self.source;
        if ((mask & 16) != 0) status = self.status;
        if ((mask & 32) != 0) queued = self.queued;
        if ((mask & 64) != 0) after = self.after;
        if ((mask & 128) != 0) at = self.at;
        return self.copy(id, lat, lng, source, status, queued, after, at);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ReturnPoint$Point)) return false;
        ReturnPoint$Point o = (ReturnPoint$Point) other;
        if (!Intrinsics.areEqual(id, o.id)) return false;
        if (Double.compare(lat, o.lat) != 0) return false;
        if (Double.compare(lng, o.lng) != 0) return false;
        if (!Intrinsics.areEqual(source, o.source)) return false;
        if (!Intrinsics.areEqual(status, o.status)) return false;
        if (!Intrinsics.areEqual(queued, o.queued)) return false;
        if (!Intrinsics.areEqual(after, o.after)) return false;
        if (!Intrinsics.areEqual(at, o.at)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = id.hashCode();
        result = result * 31 + Double.hashCode(lat);
        result = result * 31 + Double.hashCode(lng);
        result = result * 31 + source.hashCode();
        result = result * 31 + status.hashCode();
        result = result * 31 + queued.hashCode();
        result = result * 31 + (after != null ? after.hashCode() : 0);
        result = result * 31 + at.hashCode();
        return result;
    }

    @Override public String toString() {
        return "Point(id=" + id
            + ", lat=" + lat
            + ", lng=" + lng
            + ", source=" + source
            + ", status=" + status
            + ", queued=" + queued
            + ", after=" + after
            + ", at=" + at
            + ")";
    }
}
