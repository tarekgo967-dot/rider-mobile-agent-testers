package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapSheet;

/** 18470: نقل MapSheet$$ExternalSyntheticLambda6؛ اسم $r8
 * فيه شرطة لا يقبلها Java فجسم الواجهة حرفي في غلاف smali
 * (الغلاف .implements OnClickListener كما الأصل) والسورس
 * يحمل f$0 والكونستركتور؛ f$0 public لعبور الباكدجة. */
public class MapSheetExternalSyntheticLambda6Source  implements android.view.View.OnClickListener {
    public final MapSheet f$0;

    protected MapSheetExternalSyntheticLambda6Source(MapSheet f0) {
        this.f$0 = f0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.view.View a0) {
        dev.togo.rider.offlinemap.MapSheet.access$r8$lambda$3lE7_9r_pNU0_tuRUoDOZnlWEQc(this.f$0, a0);
    }
}
