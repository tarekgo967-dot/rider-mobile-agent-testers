package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$3$$ExternalSyntheticLambda0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MainActivity$openProfile$page$1$3$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openProfile$page$1$3 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenProfilePage13Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityOpenProfilePage13Source(MainActivity this$0) {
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
}
