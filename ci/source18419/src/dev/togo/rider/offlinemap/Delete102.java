package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.DeleteView;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Typefaces;

/**
 * 18455: نقل بقايا Delete102 من smali إلى سورس Java
 * مترجم؛ الجسم منقول أصلًا في DeleteView فهذا نقل
 * الغلاف فقط بنفس الحقول (ومنها deleting الستاتيك)
 * ونسخ الحقول دخولًا وخروجًا كما في smali حرفيًا.
 */
public class Delete102 implements View.OnClickListener,
        DialogInterface.OnClickListener, Runnable {
    public static boolean deleting;
    public MainActivity act;
    public int action;
    public Dialog dlg;
    public EditText edit;
    public boolean ok;

    public Delete102() {
    }

    public static void open(MainActivity mainActivity) {
        DeleteView.open(mainActivity, Typefaces.INSTANCE.bold());
    }

    public static View section(Context context) {
        return DeleteView.section(context, Typefaces.INSTANCE.bold());
    }

    private DeleteView delegate() {
        DeleteView view = new DeleteView();
        view.act = this.act;
        view.action = this.action;
        view.dlg = this.dlg;
        view.edit = this.edit;
        view.ok = this.ok;
        view.bold = Typefaces.INSTANCE.bold();
        return view;
    }

    private void copyBack(DeleteView view) {
        this.action = view.action;
        this.ok = view.ok;
        this.dlg = view.dlg;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        DeleteView view = delegate();
        view.onClick(dialogInterface, i);
        copyBack(view);
    }

    public void onClick(View view) {
        DeleteView delegate = delegate();
        delegate.onClick(view);
        copyBack(delegate);
    }

    public void run() {
        DeleteView view = delegate();
        view.run();
        copyBack(view);
    }
}
