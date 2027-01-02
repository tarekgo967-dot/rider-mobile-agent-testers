package org.maplibre.android.maps;
/** Stub تجميع فقط: توقيعات MapLibre الحقيقية من smali (18457). */
public class Style {
    // 18473 stub تجميع
    public interface OnStyleLoaded { void onStyleLoaded(Style style); }
    public void addImage(String name, android.graphics.Bitmap bitmap) { }
    public void addLayer(org.maplibre.android.style.layers.Layer layer) { }
    public void addSource(org.maplibre.android.style.sources.Source source) { }
    public org.maplibre.android.style.layers.Layer getLayer(String id) {
        return null;
    }
    public org.maplibre.android.style.sources.Source getSource(String id) {
        return null;
    }
    public <T extends org.maplibre.android.style.sources.Source> T
            getSourceAs(String id) {
        return null;
    }
    public void addLayerBelow(org.maplibre.android.style.layers.Layer layer,
            String belowLayerId) { }
    public java.util.List<org.maplibre.android.style.layers.Layer> getLayers() { return null; }
    public boolean removeLayer(String id) { return false; }
    public boolean removeSource(String id) { return false; }

    public static class Builder {
        public Builder fromJson(String json) { return this; }
    }

}
