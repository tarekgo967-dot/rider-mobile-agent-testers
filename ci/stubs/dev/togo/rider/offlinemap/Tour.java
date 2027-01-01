package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث سورس 18447. */
public class Tour extends dev.togo.rider.source18419.TourSource {
    public static final Companion Companion = new Companion(null);
    public Tour(android.content.Context context) { super(context); }
    public static class Companion extends dev.togo.rider.source18419.TourCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(); }
    }
    public static class Step extends dev.togo.rider.source18419.TourStepSource {
        public Step(String icon, String title, String text, String target, boolean menu) { super(icon, title, text, target, menu); }
        public Step(String icon, String title, String text, String target, boolean menu, int mask,
                kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super(icon, title, text, (mask & 8) != 0 ? null : target, (mask & 16) != 0 ? false : menu);
        }
    }
}
