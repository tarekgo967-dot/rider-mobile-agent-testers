package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda15 implements android.content.DialogInterface.OnClickListener {

    public final MainActivity f$0;
    public final OrdersPage.Order f$1;
    public final Long f$2;

    public MainActivity$$ExternalSyntheticLambda15(MainActivity f_0, OrdersPage.Order f_1, Long f_2) {
        this.f$0 = f_0;
        this.f$1 = f_1;
        this.f$2 = f_2;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.access$r8$lambda$i_kTm45G_Y3dP_WmewYmbcNzlWc(this.f$0, this.f$1, this.f$2, a0, a1);
    }
}
