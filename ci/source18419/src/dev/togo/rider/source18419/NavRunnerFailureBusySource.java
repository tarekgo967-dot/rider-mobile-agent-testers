package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavRunner;

/**
 * 18451: نقل NavRunner$Failure$Busy من smali (الكود والرسالة
 * حرفيان). الغلاف بنفس الاسم والكونستركتور العام.
 */
public class NavRunnerFailureBusySource extends NavRunner.Failure {
    public NavRunnerFailureBusySource() {
        super("busy", "فيه توجيه شغال بالفعل", null);
    }
}
