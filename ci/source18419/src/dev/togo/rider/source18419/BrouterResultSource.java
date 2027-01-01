package dev.togo.rider.source18419;

import kotlin.jvm.internal.DefaultConstructorMarker;

/**
 * 18445: نقل جسم BrouterEngine$Result التجريدي من smali إلى سورس Java مترجم:
 * كونستركتور خاص وكونستركتور synthetic بـDefaultConstructorMarker
 * بنفس التوقيع؛ الغلاف في smali يرث BrouterResultSource وبيحتفظ بالاتنين.
 */
public abstract class BrouterResultSource {
    protected BrouterResultSource() {
    }

    public BrouterResultSource(DefaultConstructorMarker marker) {
        this();
    }
}
