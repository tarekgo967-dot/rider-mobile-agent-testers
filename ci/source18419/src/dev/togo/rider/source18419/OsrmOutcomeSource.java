package dev.togo.rider.source18419;

import kotlin.jvm.internal.DefaultConstructorMarker;

/**
 * 18445: نقل جسم OsrmEngine$Outcome التجريدي من smali إلى سورس Java مترجم:
 * كونستركتور خاص وكونستركتور synthetic بـDefaultConstructorMarker
 * بنفس التوقيع؛ الغلاف في smali يرث OsrmOutcomeSource وبيحتفظ بالاتنين.
 */
public abstract class OsrmOutcomeSource {
    protected OsrmOutcomeSource() {
    }

    public OsrmOutcomeSource(DefaultConstructorMarker marker) {
        this();
    }
}
