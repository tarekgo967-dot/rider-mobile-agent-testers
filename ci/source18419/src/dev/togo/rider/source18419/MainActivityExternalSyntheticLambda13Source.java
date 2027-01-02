package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda13 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda13Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final String f$1;
    public final long f$2;
    public final String f$3;

    protected MainActivityExternalSyntheticLambda13Source(MainActivity f_0, String f_1, long f_2, String f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$r69EbZpDg7zS1cjhFSkHCp9CB4s(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
