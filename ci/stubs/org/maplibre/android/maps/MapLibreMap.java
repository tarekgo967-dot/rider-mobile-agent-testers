package org.maplibre.android.maps;
/** Stub تجميع فقط: توقيعات MapLibre الحقيقية من smali. */
public class MapLibreMap {
    public interface OnMapClickListener { boolean onMapClick(Object latLng); }
    public void addOnMapClickListener(OnMapClickListener listener) { }
    public void removeOnMapClickListener(OnMapClickListener listener) { }
    public void setPadding(int left, int top, int right, int bottom) { }
    public org.maplibre.android.camera.CameraPosition
            getCameraForLatLngBounds(
                    org.maplibre.android.geometry.LatLngBounds bounds,
                    int[] padding) { return null; }
    public void animateCamera(
            org.maplibre.android.camera.CameraUpdate update,
            int durationMs) { }
}
