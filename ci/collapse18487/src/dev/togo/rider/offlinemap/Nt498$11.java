package dev.togo.rider.offlinemap;

import android.view.View;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$11 implements View.OnClickListener {

    protected final NotificationCenter.Item val$n;

    public Nt498$11(NotificationCenter.Item val$n) {
        this.val$n = val$n;
    }

    @Override
    public void onClick(View view) {
        Nt498.access$1900(val$n);
    }
}
