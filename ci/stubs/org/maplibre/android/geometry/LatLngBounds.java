package org.maplibre.android.geometry;
/** Stub تجميع فقط: توقيعات MapLibre الحقيقية من smali. */
public class LatLngBounds {
    // 18482 stub تجميع: توقيع MapLibre الحقيقي من smali
    public LatLng getCenter() { return new LatLng(0d, 0d); }
    public static class Builder {
        public Builder() { }
        public Builder include(LatLng latLng) { return this; }
        public LatLngBounds build() { return new LatLngBounds(); }
    }

    public static final LatLngBounds INSTANCE = new LatLngBounds();
    public LatLngBounds from(double a, double b, double c, double d) { return new LatLngBounds(); }

}
