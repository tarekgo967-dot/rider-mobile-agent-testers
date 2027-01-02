package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.BootView;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Typefaces;

/**
 * 18455: نقل بقايا Boot102 من smali إلى سورس Java
 * مترجم؛ الجسم منقول أصلًا في BootView فهذا نقل
 * الغلاف فقط بنفس الحقول والتوقيعات ونسخ الحقول عند
 * onClick بلا bold كما في smali حرفيًا.
 */
public class Boot102 implements View.OnClickListener {
    public MainActivity act;
    public int action;
    public View menu;
    public String reason;

    public Boot102(int action) {
        this.action = action;
    }

    public static String checkReason(Context context) {
        return BootView.checkReason(context);
    }

    public static boolean holdIfNeeded(MainActivity mainActivity) {
        return BootView.holdIfNeeded(
                mainActivity, Typefaces.INSTANCE.bold());
    }

    private static void menuBtn(MainActivity mainActivity,
            LinearLayout layout, String str, int i, int i2, int i3,
            String str2) {
        BootView.menuBtn(mainActivity, layout, str, i, i2, i3, str2,
                Typefaces.INSTANCE.bold());
    }

    public void onClick(View view) {
        BootView bootView = new BootView(this.action);
        bootView.act = this.act;
        bootView.menu = this.menu;
        bootView.reason = this.reason;
        bootView.onClick(view);
    }
}
