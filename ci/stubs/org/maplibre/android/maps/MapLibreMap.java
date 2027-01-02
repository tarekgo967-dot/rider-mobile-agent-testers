package org.maplibre.android.maps;
/** Stub تجميع فقط: توقيعات MapLibre الحقيقية من smali.
 * 18457: onMapClick بتوقيعها الحقيقي (LatLng) بدل Object. */
public class MapLibreMap {
    public interface OnCameraMoveListener { void onCameraMove(); }
    public interface OnCameraIdleListener { void onCameraIdle(); }
    public interface OnCameraMoveStartedListener {
        void onCameraMoveStarted(int reason);
    }
    public void addOnCameraMoveListener(OnCameraMoveListener l) { }
    public void removeOnCameraMoveListener(OnCameraMoveListener l) { }
    public void addOnCameraIdleListener(OnCameraIdleListener l) { }
    public void removeOnCameraIdleListener(OnCameraIdleListener l) { }
    public void addOnCameraMoveStartedListener(
            OnCameraMoveStartedListener l) { }
    public void removeOnCameraMoveStartedListener(
            OnCameraMoveStartedListener l) { }
    public org.maplibre.android.camera.CameraPosition
            getCameraPosition() { return null; }
    public org.maplibre.android.camera.CameraPosition
            getCameraForLatLngBounds(
                    org.maplibre.android.geometry.LatLngBounds bounds,
                    int[] padding, double bearing, double tilt) {
        return null;
    }
    public void moveCamera(
            org.maplibre.android.camera.CameraUpdate update) { }
    public interface OnMapClickListener {
        boolean onMapClick(org.maplibre.android.geometry.LatLng latLng);
    }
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
    public Projection getProjection() { return null; }
    public java.util.List queryRenderedFeatures(
            android.graphics.PointF point, String... layerIds) {
        return null;
    }
    // 18472 stub تجميع
    public void animateCamera(
            org.maplibre.android.camera.CameraUpdate update) { }
    // 18473 stub تجميع
    public interface OnMapLongClickListener {
        boolean onMapLongClick(org.maplibre.android.geometry.LatLng point);
    }
    // 18475 stub تجميع
    public void triggerRepaint() { }

    public org.maplibre.android.maps.Style getStyle() { return null; }
    public org.maplibre.android.maps.UiSettings getUiSettings() { return null; }
    public void setCameraPosition(org.maplibre.android.camera.CameraPosition p) { }
    public org.maplibre.android.camera.CameraPosition getCameraForLatLngBounds(org.maplibre.android.geometry.LatLngBounds b, int[] padding) { return null; }
    public void addOnMapLongClickListener(OnMapLongClickListener l) { }
    public interface OnMapLongClickListener { boolean onMapLongClick(org.maplibre.android.geometry.LatLng p); }
    public void setMinZoomPreference(double z) { }
    public void setMaxZoomPreference(double z) { }
    public void setStyle(org.maplibre.android.maps.Style.Builder b, org.maplibre.android.maps.Style.OnStyleLoaded l) { }

}
