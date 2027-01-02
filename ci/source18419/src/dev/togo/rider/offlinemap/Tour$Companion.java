package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.Tour;
import java.util.List;

/**
 * 18447: نقل Tour$Companion من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: getSTEPS ترجع Tour.access$getSTEPS$cp() زي الأصل.
 * Tour$Companion في smali غلاف يرث هذا الكلاس وبيحتفظ
 * بالكونستركتورين (الخاص والـsynthetic بعلامة DefaultConstructorMarker).
 */
public final class Tour$Companion {
    private Tour$Companion() {
    }

    public final List<Tour$Step> getSTEPS() {
        return Tour.access$getSTEPS$cp();
    }
}
