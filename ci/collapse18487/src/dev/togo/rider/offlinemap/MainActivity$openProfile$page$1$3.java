package dev.togo.rider.offlinemap;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openProfile$page$1$3 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$openProfile$page$1$3(MainActivity this$0) {
        super(0);
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap",
                "profile-delete refused reason=not-available");
        new AlertDialog.Builder(this.this$0)
                .setTitle("حذف الحساب")
                .setMessage("حذف الحساب غير متاح من التطبيق حاليًا — تواصل مع الإدارة.")
                .setPositiveButton("حسنًا",
                        new MainActivity$openProfile$page$1$3$$ExternalSyntheticLambda0())
                .show();
        return Unit.INSTANCE;
    }

    public static final void invoke$lambda$0(DialogInterface dialog, int which) {
        dialog.dismiss();
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
    public static void access$r8$lambda$JtxOeEudPLexC3qkSdXyjG_jOBc(android.content.DialogInterface a0, int a1) {
        invoke$lambda$0(a0, a1);
        return;
    }
}
