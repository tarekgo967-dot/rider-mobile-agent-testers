package dev.togo.rider.source18419;
import android.content.SharedPreferences;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda39 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda39Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final String f$1;
    public final SharedPreferences f$2;
    public final String f$3;

    protected MainActivityExternalSyntheticLambda39Source(MainActivity f_0, String f_1, SharedPreferences f_2, String f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$BGn_GegSMiBg4CpkswoqReBXkFY(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
