package dev.togo.rider.offlinemap;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$6 implements Runnable {


    public Nt498$6() {
    }

    @Override
    public void run() {
        try {
            run$orig111();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntToastFail", th);
        }
    }
    public void run$orig111() {
        Toast.makeText(Nt498.access$400(), "تعذر حفظ الحالة، أعد المحاولة", 0).show();
    }
}
