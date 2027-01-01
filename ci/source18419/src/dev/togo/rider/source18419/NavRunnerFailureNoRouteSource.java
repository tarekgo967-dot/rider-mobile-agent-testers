package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavRunner;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18451: نقل NavRunner$Failure$NoRoute من smali (الكود والرسالة
 * وdetail حرفية؛ فحص detail بعد super كما في الأصل). الغلاف
 * بنفس الاسم والكونستركتور العام.
 */
public class NavRunnerFailureNoRouteSource extends NavRunner.Failure {
    private final String detail;

    public NavRunnerFailureNoRouteSource(String detail) {
        super("no-route", "مفيش مسار للعنوان ده", null);
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.detail = detail;
    }

    public final String getDetail() {
        return this.detail;
    }
}
