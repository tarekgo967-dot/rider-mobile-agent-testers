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
}
