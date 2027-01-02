package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.DialogInterface;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Stations106 {

    public Stations106() {
    }

    public static void confirm(Context context, String str, String str2,
            DialogInterface.OnClickListener listener) {
        SmallUnitsView.stationConfirm(context, str, str2, listener,
                Typefaces.INSTANCE.bold());
    }
}
