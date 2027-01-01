package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import dev.togo.rider.offlinemap.Delete102;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PendingDelivery;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.Session;

import org.json.JSONObject;

/**
 * 18426: نقل وحدة Delete102 كاملة (حذف الحساب) من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر. الحقل الستاتيك في smali.
 */
public final class DeleteView implements View.OnClickListener,
        DialogInterface.OnClickListener, Runnable {
    public MainActivity act;
    public int action;
    public Dialog dlg;
    public EditText edit;
    public boolean ok;
    public Typeface bold;

    public DeleteView() {}

    public static void open(MainActivity activity, Typeface bold) {
        if (Delete102.deleting
                || PendingDelivery.INSTANCE.load(activity) != null) {
            Ui102View.toast(activity, "انتظر انتهاء التسجيل");
            return;
        }
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(1);
        content.setLayoutDirection(1);
        content.addView(Ui102View.tv(activity,
            "ستفقد الدخول نهائيًا؛ تبقى عهدتك ومهامك وسجلات الشركة.",
            15f, -0x9b8b75, false, bold));
        EditText edit = new EditText(activity);
        edit.setHint("اكتب: حذف");
        edit.setMinHeight(Ui102View.dp(activity, 46));
        LinearLayout.LayoutParams editLp = Ui102View.lp(-1, -2);
        editLp.topMargin = Ui102View.dp(activity, 12);
        content.addView(edit, editLp);
        DeleteView listener = new DeleteView();
        listener.act = activity;
        listener.edit = edit;
        listener.bold = bold;
        listener.dlg = Ui102View.sheet(activity, "حذف الحساب نهائيًا", content,
            "احذف حسابي", listener, "إلغاء", null, -0x23d9da, 11, bold);
    }

    public static View section(Context context, Typeface bold) {
        LinearLayout root = new LinearLayout(context);
        root.setOrientation(1);
        root.setLayoutDirection(1);
        LinearLayout.LayoutParams rootLp = Ui102View.lp(-1, -2);
        rootLp.topMargin = Ui102View.dp(context, 28);
        root.setLayoutParams(rootLp);
        View divider = new View(context);
        divider.setBackgroundColor(-0x1a1611);
        root.addView(divider, Ui102View.lp(-1, Ui102View.dp(context, 1)));
        TextView note = Ui102View.tv(context,
            "حذف الحساب لا يمحو سجلات الشركة.", 12f, -0x9b8b75, false, bold);
        note.setLineSpacing(0f, 1.8f);
        LinearLayout.LayoutParams noteLp = Ui102View.lp(-1, -2);
        noteLp.topMargin = Ui102View.dp(context, 18);
        root.addView(note, noteLp);
        TextView button = Ui102View.tv(context, "حذف الحساب", 14f, -0x23d9da,
            false, bold);
        button.setGravity(0x11);
        button.setBackground(Ui102View.bgStroke(context, 0, 14, -0x1a1611, 1));
        button.setMinHeight(Ui102View.dp(context, 44));
        button.setClickable(true);
        DeleteView listener = new DeleteView();
        listener.bold = bold;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams buttonLp = Ui102View.lp(-1, -2);
        buttonLp.topMargin = Ui102View.dp(context, 12);
        root.addView(button, buttonLp);
        return root;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        String typed = edit.getText().toString().trim();
        if (!"حذف".equals(typed)) {
            Ui102View.toast(act, "يجب كتابة كلمة «حذف» تمامًا");
            return;
        }
        if (!Delete102.deleting) {
            Delete102.deleting = true;
            action = 1;
            new Thread(this).start();
        }
    }

    @Override
    public void onClick(View view) {
        Context context = view.getContext();
        if (context instanceof MainActivity) {
            open((MainActivity) context, bold);
        }
    }

    @Override
    public void run() {
        if (action == 1) {
            ok = false;
            try {
                String jwt = Session.INSTANCE.jwt(act);
                if (jwt == null) jwt = "";
                ok = new PostgrestClient(jwt)
                    .rpc("delete_my_account", new JSONObject()).getOk();
            } catch (Throwable ignored) {
            }
            action = 2;
            act.runOnUiThread(this);
            return;
        }
        Delete102.deleting = false;
        if (!ok) {
            Ui102View.toast(act,
                "لم يُحذف الحساب. تواصل مع الإدارة أو حاول مجددًا");
            return;
        }
        if (dlg != null) dlg.dismiss();
        OfflineView.clearCache(act);
        act.home102SignOut();
    }
}
