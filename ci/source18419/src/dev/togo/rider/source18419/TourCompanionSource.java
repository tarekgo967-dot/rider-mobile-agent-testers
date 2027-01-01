package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.Tour;
import java.util.List;

/**
 * 18447: نقل Tour$Companion من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: getSTEPS ترجع Tour.access$getSTEPS$cp() زي الأصل.
 * Tour$Companion في smali غلاف يرث هذا الكلاس وبيحتفظ
 * بالكونستركتورين (الخاص والـsynthetic بعلامة DefaultConstructorMarker).
 */
public class TourCompanionSource {
    protected TourCompanionSource() {
    }

    public final List<Tour.Step> getSTEPS() {
        return Tour.access$getSTEPS$cp();
    }
}
