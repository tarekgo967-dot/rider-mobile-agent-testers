package org.maplibre.android.maps;
/** Stub تجميع فقط: MapView الحقيقية في dex وقت التشغيل (18473). */
public class MapView extends android.widget.FrameLayout {
    public MapView(android.content.Context context) { super(context); }
    public interface OnDidFailLoadingMapListener {
        void onDidFailLoadingMap(String error);
    }
    public interface OnDidFinishRenderingFrameListener {
        void onDidFinishRenderingFrame(boolean fully, double fps,
                double frameTime);
    }

    public void onCreate(android.os.Bundle b) { }
    public void onStart() { } public void onResume() { } public void onPause() { }
    public void onStop() { } public void onDestroy() { } public void onLowMemory() { }
    public void onSaveInstanceState(android.os.Bundle b) { }
    public void addOnDidFailLoadingMapListener(OnDidFailLoadingMapListener l) { }
    public void addOnDidFinishRenderingFrameListener(OnDidFinishRenderingFrameListener l) { }
    public void getMapAsync(OnMapReadyCallback l) { }

}
