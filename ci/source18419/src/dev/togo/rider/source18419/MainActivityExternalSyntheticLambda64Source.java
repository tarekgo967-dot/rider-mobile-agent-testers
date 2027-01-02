package dev.togo.rider.source18419;
import java.util.List;

import dev.togo.rider.offlinemap.MainActivity;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda64 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda64Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final List f$1;

    protected MainActivityExternalSyntheticLambda64Source(MainActivity f_0, List f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$udAkxuo5HB1Ek7Rd6kxdh_HiJyg(this.f$0, this.f$1);
    }
}
