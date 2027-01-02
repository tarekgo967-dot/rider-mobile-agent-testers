package dev.togo.rider.source18419;



/** 18473: نقل MainActivity$$ExternalSyntheticLambda2 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda2Source  implements java.util.concurrent.ThreadFactory {

    protected MainActivityExternalSyntheticLambda2Source() {
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final java.lang.Thread newThread(java.lang.Runnable a0) {
        return dev.togo.rider.offlinemap.MainActivity.$r8$lambda$AVbP_zQ9FERvjCiEIeJuuhUJdds(a0);
    }
}
