package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavRunner;

/**
 * 18451: نقل NavRunner$Failure$NoDestination من smali (الكود
 * والرسالة حرفيان). الغلاف بنفس الاسم والكونستركتور العام.
 */
public final class NavRunner$Failure$NoDestination extends NavRunner.Failure {
    public NavRunner$Failure$NoDestination() {
        super("no-destination", "مفيش محطة للتوجيه", null);
    }
}
