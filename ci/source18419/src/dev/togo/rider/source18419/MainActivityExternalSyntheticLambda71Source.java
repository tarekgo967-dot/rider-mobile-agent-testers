package dev.togo.rider.source18419;
import java.util.List;

import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.MainActivity;
import org.json.JSONObject;

/** 18473: نقل MainActivity$$ExternalSyntheticLambda71 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، واسم $r8 فيه شرطة فجسم الواجهة حرفي في غلاف smali والسورس يحمل f$ والكونستركتور. */
public class MainActivityExternalSyntheticLambda71Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final DataApiClient.Outcome f$1;
    public final String f$2;
    public final List f$3;
    public final Assignments.Result f$4;
    public final JSONObject f$5;
    public final boolean f$10;
    public final Integer f$7;
    public final boolean f$6;
    public final Integer f$9;
    public final boolean f$8;
    public final DataApiClient.Outcome f$11;

    protected MainActivityExternalSyntheticLambda71Source(MainActivity f_0, DataApiClient.Outcome f_1, String f_2, List f_3, Assignments.Result f_4, JSONObject f_5, boolean f_10, Integer f_7, boolean f_6, Integer f_9, boolean f_8, DataApiClient.Outcome f_11) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
        this.f$4 = f_4;
        this.f$5 = f_5;
        this.f$10 = f_10;
        this.f$7 = f_7;
        this.f$6 = f_6;
        this.f$9 = f_9;
        this.f$8 = f_8;
        this.f$11 = f_11;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$uro2nxkrD35mZrjfxrKMrIFOLa8(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11);
    }
}
