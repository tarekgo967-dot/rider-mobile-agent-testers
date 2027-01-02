package org.maplibre.android.camera;
/** Stub تجميع فقط: توقيعات MapLibre الحقيقية من smali. */
public class CameraPosition {
    public final double zoom = 0.0d;
    public final org.maplibre.android.geometry.LatLng target = null;
    public static class Builder {
        public Builder() { }
        public Builder(CameraPosition position) { }
        public Builder target(org.maplibre.android.geometry.LatLng t) {
            return this;
        }
        public Builder bearing(double bearing) { return this; }
        public Builder tilt(double tilt) { return this; }
        public Builder zoom(double zoom) { return this; }
        public CameraPosition build() { return new CameraPosition(); }
    }
}
