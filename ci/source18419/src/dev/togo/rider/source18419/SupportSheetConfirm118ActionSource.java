package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.SupportSheet$showReason$send$1;

import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.SupportSheet$showReason$send$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/**
 * 18458: نقل SupportSheet$Confirm118Action (عنقود C4) حرفيًا:
 * mode غير الصفر ينفّذ send.proceed115() والصفر يخفي بطاقة
 * التأكيد. الغلاف في smali يحتفظ بـinvoke()V ويفوّض لجسم
 * invoke()Object هنا، بنفس التوقيعات الأصلية.
 */
public class SupportSheetConfirm118ActionSource extends Lambda
        implements Function0 {
    private final SupportSheet sheet;
    private final SupportSheet$showReason$send$1 send;
    private final int mode;

    public SupportSheetConfirm118ActionSource(SupportSheet sheet,
            SupportSheet$showReason$send$1 send, int mode) {
        super(0);
        this.sheet = sheet;
        this.send = send;
        this.mode = mode;
    }

    @Override
    public final Object invoke() {
        if (this.mode != 0) {
            this.send.proceed115();
        } else {
            this.sheet.hideDecideConfirm118();
        }
        return Unit.INSTANCE;
    }
}
