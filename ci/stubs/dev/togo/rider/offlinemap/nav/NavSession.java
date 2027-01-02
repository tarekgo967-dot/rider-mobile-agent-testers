package dev.togo.rider.offlinemap.nav;
/** Stub تجميع فقط: الغلاف الحقيقي NavSession في smali يرث
 * NavSessionSource (18467) بنفس الاسم والكونستركتورات؛
 * access$/$r8/$default موروثة من السورس بنفس التوقيعات. */
public final class NavSession
        extends dev.togo.rider.source18419.NavSessionSource {
    public NavSession(org.maplibre.android.maps.MapLibreMap map,
            NavOverlay overlay,
            dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer voice) {
        super(map, overlay, voice);
    }
    public NavSession(org.maplibre.android.maps.MapLibreMap map,
            NavOverlay overlay,
            dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer voice,
            int mask,
            kotlin.jvm.internal.DefaultConstructorMarker marker) {
        super(map, overlay, voice, mask, marker);
    }
}
