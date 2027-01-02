package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapInstaller;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda14 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda14Source  implements java.lang.Runnable {
    public final MapInstaller f$0;

    protected MainActivityExternalSyntheticLambda14Source(MapInstaller f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$R8NAOva_qunIMSBrBS_c5umDdPE(this.f$0);
    }
}
