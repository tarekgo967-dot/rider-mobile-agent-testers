package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.DownloadGuard;
import java.util.Arrays;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/**
 * 18449: نقل وحدة DownloadGuard كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي بلا تغيير وظيفي مقصود. نفس capWrite
 * وoversize وresumePoint (بيرجع 0 دايمًا زي الأصل حرفيًا) وmb
 * (%.1f على 1048576) وrangeMatches (have<=0 true، وإلا regex
 * bytes\s+(\d+)-(\d+)/(\d+|\*) ومقارنة بداية النطاق بـhave)
 * وfailureText بنصوصها الستة وfailureText$default بماسك 8.
 * DownloadGuard في smali غلاف يرث DownloadGuardSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص. Failure enum اتنقلت
 * سورس بنفس الاسم الكامل DownloadGuard$Failure وترتيب clinit
 * الأصلي OVERSIZE/RANGE_MISMATCH/NETWORK/SIZE/SHA/STORE (ساكنة
 * في stub DownloadGuard وبتتdex صراحةً)؛ jadx فشل في استعادة
 * الـenum (Failed to restore enum class) فأُعيد بناؤها من smali.
 * الوارد من سورس classes5.dex (UpdateJobSource وProfileView)
 * بتوقيعات حرفية، وصفر مرجع وارد من smali خارج العنقود.
 */
public class DownloadGuardSource {
    protected DownloadGuardSource() {
    }

    public final int capWrite(long have, long size, int chunk) {
        if (size <= 0) {
            return chunk;
        }
        long remaining = size - have;
        if (remaining <= 0) {
            return 0;
        }
        return remaining < (long) chunk ? (int) remaining : chunk;
    }

    public final boolean oversize(long have, long size) {
        return size > 0 && have > size;
    }

    public final long resumePoint(long have, long size) {
        return 0L;
    }

    public final String mb(long bytes) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%.1f",
            Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final boolean rangeMatches(String contentRange, long have) {
        if (have <= 0) {
            return true;
        }
        if (contentRange == null || StringsKt.isBlank(contentRange)) {
            return false;
        }
        MatchResult find = Regex.find$default(
            new Regex("bytes\\s+(\\d+)-(\\d+)/(\\d+|\\*)"), contentRange, 0, 2, null);
        if (find == null) {
            return false;
        }
        Long start = StringsKt.toLongOrNull((String) find.getGroupValues().get(1));
        return start != null && start.longValue() == have;
    }

    public static String failureText$default(DownloadGuard self,
            DownloadGuard.Failure kind, long downloaded, long size,
            String extra, int mask, Object marker) {
        if ((mask & 8) != 0) {
            extra = null;
        }
        return self.failureText(kind, downloaded, size, extra);
    }

    public final String failureText(DownloadGuard.Failure kind, long downloaded,
            long size, String extra) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (kind) {
            case OVERSIZE:
                return "الملف كبر أثناء التنزيل — بيبدأ من الأول";
            case RANGE_MISMATCH:
                return "السيرفر مكملش من نفس المكان — التنزيل بيبدأ من الأول";
            case NETWORK:
                return "الشبكة قطعت عند " + mb(downloaded) + " من " + mb(size)
                    + " ميجا" + (extra == null ? "" : " · " + extra);
            case SIZE:
                return "الحجم مش مطابق: " + mb(downloaded) + " بدل " + mb(size) + " ميجا";
            case SHA:
                return "البصمة مش مطابقة · " + extra;
            case STORE:
                return "مش قادر أحفظ الملف · " + mb(downloaded) + " ميجا";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.DownloadGuard بنفس الترتيب
    public static dev.togo.rider.offlinemap.DownloadGuard clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.DownloadGuard();
    }
}
