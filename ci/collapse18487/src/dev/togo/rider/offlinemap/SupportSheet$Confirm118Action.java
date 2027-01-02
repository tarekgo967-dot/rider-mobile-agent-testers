package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class SupportSheet$Confirm118Action extends Lambda
        implements Function0 {

    private final SupportSheet sheet;
    private final SupportSheet$showReason$send$1 send;
    private final int mode;

    public SupportSheet$Confirm118Action(SupportSheet sheet,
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
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
