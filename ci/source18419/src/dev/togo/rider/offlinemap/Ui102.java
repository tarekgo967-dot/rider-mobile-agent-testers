package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.Ui102View;
import dev.togo.rider.source18419.UiButtonView;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Typefaces;

/**
 * 18455: نقل بقايا Ui102 من smali إلى سورس Java مترجم؛
 * الجسم منقول أصلًا في Ui102View/UiButtonView فهذا نقل
 * الغلاف فقط بنفس الحقول والتوقيعات وTypefaces.bold().
 */
public class Ui102
        implements View.OnClickListener, DialogInterface.OnCancelListener {
    public int action;
    public TextView btn;
    public DialogInterface.OnClickListener cancelL;
    public Dialog dlg;
    public int flags;
    public boolean keepOpen;
    public DialogInterface.OnClickListener okL;

    public Ui102(int action) {
        this.action = action;
    }

    public static GradientDrawable bg(Context context, int i, int i2) {
        return Ui102View.bg(context, i, i2);
    }

    public static GradientDrawable bgStroke(
            Context context, int i, int i2, int i3, int i4) {
        return Ui102View.bgStroke(context, i, i2, i3, i4);
    }

    public static TextView button(Context context, String str, int i,
            int i2, int i3, int i4, float f) {
        return UiButtonView.button(context, str, i, i2, i3, i4, f,
                Typefaces.INSTANCE.bold());
    }

    public static int dp(Context context, int i) {
        return Ui102View.dp(context, i);
    }

    public static LinearLayout.LayoutParams lp(int i, int i2) {
        return Ui102View.lp(i, i2);
    }

    public static void noop() {
    }

    public static Dialog sheet(Context context, String str, View view,
            String str2, DialogInterface.OnClickListener okListener,
            String str3, DialogInterface.OnClickListener cancelListener,
            int i, int i2) {
        return Ui102View.sheet(context, str, view, str2, okListener, str3,
                cancelListener, i, i2, Typefaces.INSTANCE.bold());
    }

    public static void toast(Context context, String str) {
        Ui102View.toast(context, str);
    }

    public static TextView tv(
            Context context, String str, float f, int i, boolean z) {
        return Ui102View.tv(context, str, f, i, z,
                Typefaces.INSTANCE.bold());
    }

    public void onCancel(DialogInterface dialogInterface) {
        Ui102View.handleCancel(this.cancelL, dialogInterface);
    }

    public void onClick(View view) {
        Ui102View.handleClick(this.action, this.flags, this.btn, this.okL,
                this.cancelL, this.dlg, this.keepOpen);
    }
}
