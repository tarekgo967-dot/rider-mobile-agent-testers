package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavRunner;

/**
 * 18451: نقل NavRunner$Failure$NoFix من smali (الكود والرسالة
 * حرفيان). الغلاف بنفس الاسم والكونستركتور العام.
 */
public class NavRunnerFailureNoFixSource extends NavRunner.Failure {
    public NavRunnerFailureNoFixSource() {
        super("no-fix", "بانتظار إشارة GPS", null);
    }
}
