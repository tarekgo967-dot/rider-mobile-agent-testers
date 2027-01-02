package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;

/** 18475: نقل MainActivity$startMap$6$3$$ExternalSyntheticLambda0 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap63ExternalSyntheticLambda0Source  implements java.lang.Runnable {
    public final MainActivity f$0;
    public final String f$1;
    public final String f$2;
    public final String f$3;

    protected MainActivityStartMap63ExternalSyntheticLambda0Source(MainActivity f_0, String f_1, String f_2, String f_3) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
        this.f$3 = f_3;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void run() {
        dev.togo.rider.offlinemap.MainActivity$startMap$6$3.$r8$lambda$H3kMEG072lg7_T3I0LviRlWCORg(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
