package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.UpdateCardContent;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.offlinemap.UpdateCardText;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18449: نقل وحدة UpdateCardText كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس of بفروع
 * الحالات الـ12 ونصوصها وأزرارها، والكونستركتور الـsynthetic
 * لـUpdateCardContent بنفس الماسكات حرفيًا (108/8/104/120/96/
 * 96/104/64/104/104/72 — الماسك بيحكم الافتراضيات: primary
 * الافتراضي true لما بت 32 في الماسك) وof$default بماسكات
 * 2/4/8. jadx سمّى ماسك 104 باسم
 * LocationRequestCompat.QUALITY_LOW_POWER فأُعيد رقميًا من smali.
 * UpdateCardText في smali غلاف يرث UpdateCardTextSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص. الوارد من سورس
 * classes5.dex (UpdateControllerSource) بتوقيعات حرفية.
 */
public class UpdateCardTextSource {
    protected UpdateCardTextSource() {
    }

    public static UpdateCardContent of$default(UpdateCardText self,
            UpdateCardState state, String detail, Float progress, String size,
            int mask, Object marker) {
        if ((mask & 2) != 0) {
            detail = null;
        }
        if ((mask & 4) != 0) {
            progress = null;
        }
        if ((mask & 8) != 0) {
            size = null;
        }
        return self.of(state, detail, progress, size);
    }

    public final UpdateCardContent of(UpdateCardState state, String detail,
            Float progress, String size) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (state) {
            case HIDDEN:
                return null;
            case AVAILABLE:
                return new UpdateCardContent(state, "يوجد تحديث جديد للتطبيق",
                    null, false, "تحديث", false, null, 108, null);
            case DOWNLOADING:
                return new UpdateCardContent(state, "جاري تنزيل التحديث",
                    detail == null ? "0%" : detail, false, "إلغاء", false,
                    Float.valueOf(progress != null ? progress.floatValue() : 0.0f), 8, null);
            case READY:
                return new UpdateCardContent(state, "التحديث اتنزّل", "بيثبّت…",
                    false, "تثبيت", false, null, 104, null);
            case INSTALLING:
                return new UpdateCardContent(state, "جاري التثبيت",
                    "استنى لحظة، متقفلش التطبيق", false, null, false, null, 120, null);
            case DOWNLOAD_FAILED:
                return new UpdateCardContent(state, "فشل تنزيل التحديث",
                    detail == null ? "الشبكة قطعت أثناء التنزيل" : detail,
                    true, "حاول تاني", false, null, 96, null);
            case INSTALL_FAILED:
                return new UpdateCardContent(state, "أندرويد رفض التثبيت",
                    detail == null ? "توقيع مختلف أو رفض" : detail,
                    true, "تثبيت يدوي", false, null, 96, null);
            case OFFLINE:
                return new UpdateCardContent(state, "مفيش إنترنت",
                    "التحديث محتاج اتصال", false, "حاول تاني", false, null, 104, null);
            case NO_SPACE:
                return new UpdateCardContent(state, "مساحة مش كفاية",
                    detail == null ? "المساحة مش كفاية" : detail,
                    true, "تمام", false, null, 64, null);
            case PERMISSION_DENIED:
                return new UpdateCardContent(state, "التثبيت مش مسموح",
                    "فعّل «تثبيت التطبيقات غير المعروفة» من الإعدادات",
                    false, "السماح", false, null, 104, null);
            case METERED:
                return new UpdateCardContent(state, "محتاج واي فاي",
                    detail == null ? "التحديث على بيانات الموبايل" : detail,
                    false, "تنزيل برضه", false, null, 104, null);
            case UNSUPPORTED:
                return new UpdateCardContent(state, "التحديث مش متاح لجهازك",
                    detail == null ? "محتاج أندرويد 7 أو أحدث" : detail,
                    false, "تمام", false, null, 72, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.UpdateCardText بنفس الترتيب
    public static dev.togo.rider.offlinemap.UpdateCardText clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.UpdateCardText();
    }
}
