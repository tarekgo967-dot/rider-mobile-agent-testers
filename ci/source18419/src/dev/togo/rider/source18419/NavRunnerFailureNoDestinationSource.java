package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavRunner;

/**
 * 18451: نقل NavRunner$Failure$NoDestination من smali (الكود
 * والرسالة حرفيان). الغلاف بنفس الاسم والكونستركتور العام.
 */
public class NavRunnerFailureNoDestinationSource extends NavRunner.Failure {
    public NavRunnerFailureNoDestinationSource() {
        super("no-destination", "مفيش محطة للتوجيه", null);
    }
}
