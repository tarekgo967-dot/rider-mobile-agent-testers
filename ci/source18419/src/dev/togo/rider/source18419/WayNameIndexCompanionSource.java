package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.WayNameIndex;

/**
 * 18451: نقل WayNameIndex$Companion (package-private) من smali
 * إلى سورس Java مترجم. getZOOMS ترجع ZOOMS عبر
 * access$getZOOMS$cp بنفس الاسم كما في الأصل.
 */
public class WayNameIndexCompanionSource {
    public WayNameIndexCompanionSource() {
    }

    public final int[] getZOOMS() {
        return WayNameIndex.access$getZOOMS$cp();
    }
}
