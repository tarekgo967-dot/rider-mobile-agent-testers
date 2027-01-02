package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$$ExternalSyntheticLambda42 implements android.content.DialogInterface.OnClickListener {

    public final OrdersPage.Order f$0;

    public MainActivity$$ExternalSyntheticLambda42(OrdersPage.Order f_0) {
        this.f$0 = f_0;
    }

    // 18482: جسم الواجهة من smali حرفيًا؛ التفويض لـ$r8 في المالك
    @Override
    public final void onClick(android.content.DialogInterface a0, int a1) {
        dev.togo.rider.offlinemap.MainActivity.$r8$lambda$3g_DiuE3ZWP1dudaSEv6W6dxbcs(this.f$0, a0, a1);
    }
}
