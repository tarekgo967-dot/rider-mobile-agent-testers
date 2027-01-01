package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الكلاس الحقيقي غلاف smali يرث سورس 18440.
 * الكونستركتور الـsynthetic بيطبق ماسك الافتراضيات زي smali
 * حرفيًا (detail null وdetailIsError false وbutton null و
 * primary true وprogress null) عشان اختبارات 18449 الذهبية. */
public class UpdateCardContent extends dev.togo.rider.source18419.UpdateCardContentSource {
    public UpdateCardContent(dev.togo.rider.offlinemap.UpdateCardState state, String title, String detail, boolean detailIsError, String button, boolean primary, Float progress) { super(state, title, detail, detailIsError, button, primary, progress); }
    public UpdateCardContent(dev.togo.rider.offlinemap.UpdateCardState state, String title, String detail, boolean detailIsError, String button, boolean primary, Float progress, int mask,
            kotlin.jvm.internal.DefaultConstructorMarker marker) {
        super(state, title,
            (mask & 4) != 0 ? null : detail,
            (mask & 8) != 0 ? false : detailIsError,
            (mask & 16) != 0 ? null : button,
            (mask & 32) != 0 ? true : primary,
            (mask & 64) != 0 ? null : progress);
    }
}
