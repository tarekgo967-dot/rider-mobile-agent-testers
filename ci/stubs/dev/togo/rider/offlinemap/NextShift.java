package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث سورس 18440. */
public class NextShift extends dev.togo.rider.source18419.NextShiftSource {
    public static final Companion Companion = new Companion(null);
    public static final String TITLE = "\u0627\u0644\u0645\u0646\u0627\u0648\u0628\u0629 \u0627\u0644\u0642\u0627\u062f\u0645\u0629";
    private static final java.util.Locale locale = java.util.Locale.forLanguageTag("ar-EG-u-nu-latn");
    private static final java.util.TimeZone zone = java.util.TimeZone.getTimeZone("Africa/Cairo");
    public static final class Companion
            extends dev.togo.rider.source18419.NextShiftCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) {
            super();
        }
    }
    public static java.util.Locale access$getLocale$cp() { return locale; }
    public static java.util.TimeZone access$getZone$cp() { return zone; }
    public NextShift(String dateLine, String lateLine, String ordersLine, boolean late) { super(dateLine, lateLine, ordersLine, late); }
}
