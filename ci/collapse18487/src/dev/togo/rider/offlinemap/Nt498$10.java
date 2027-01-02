package dev.togo.rider.offlinemap;

import android.util.Log;
import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Iterator;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$10 implements View.OnClickListener {


    public Nt498$10() {
    }

    @Override
    public void onClick(View view) {
        Log.i("RiderOfflineMap", "notification-read-all");
        Iterator it = new ArrayList(Nt498.access$700()).iterator();
        while (it.hasNext()) {
            Nt498.mark((NotificationCenter.Item) it.next(), "read", false, null);
        }
    }
}
