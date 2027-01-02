package dev.togo.rider.offlinemap.nav.voice;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث سورس 18446
 * وبيحتفظ بـCompanion وclinit؛ Companion غلاف يرث
 * NavVoicePlayerCompanionSource (18457). */
public class NavVoicePlayer extends dev.togo.rider.source18419.NavVoicePlayerSource {
    private static final Companion Companion = new Companion();
    public NavVoicePlayer(android.content.Context context, String assetsDir) {
        super(context, assetsDir);
    }
    public NavVoicePlayer(android.content.Context context, String assetsDir,
            int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
        super(context, assetsDir, mask, marker);
    }
    public static class Companion
            extends dev.togo.rider.source18419.NavVoicePlayerCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
}
