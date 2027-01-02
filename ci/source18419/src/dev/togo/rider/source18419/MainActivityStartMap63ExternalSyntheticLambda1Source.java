package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18475: نقل MainActivity$startMap$6$3$$ExternalSyntheticLambda1 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap63ExternalSyntheticLambda1Source  implements java.lang.Runnable {
    public final dev.togo.rider.offlinemap.DataApiClient$Outcome f$0;
    public final MainActivity f$1;

    protected MainActivityStartMap63ExternalSyntheticLambda1Source(dev.togo.rider.offlinemap.DataApiClient$Outcome f_0, MainActivity f_1) {
        this.f$0 = f_0;
        this.f$1 = f_1;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity$startMap$6$3.access$r8$lambda$NcgeAur_8IgAlwd5Ju7YPLfuODo(this.f$0, this.f$1);
    }
}
