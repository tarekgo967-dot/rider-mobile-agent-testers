package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.SmallUnitsView;

import android.content.Context;
import android.content.DialogInterface;
import dev.togo.rider.offlinemap.Typefaces;

/**
 * 18455: نقل بقايا Stations106 من smali إلى سورس Java
 * مترجم؛ الجسم منقول أصلًا في SmallUnitsView فهذا نقل
 * الغلاف فقط بنفس توقيع confirm وTypefaces.bold().
 */
public class Stations106 {
    public Stations106() {
    }

    public static void confirm(Context context, String str, String str2,
            DialogInterface.OnClickListener listener) {
        SmallUnitsView.stationConfirm(context, str, str2, listener,
                Typefaces.INSTANCE.bold());
    }
}
