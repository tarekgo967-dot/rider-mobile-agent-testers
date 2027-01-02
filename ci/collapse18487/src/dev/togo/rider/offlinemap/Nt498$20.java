package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$20 implements Nt498$Cb {

    protected final NotificationCenter.Item val$n;

    public Nt498$20(NotificationCenter.Item val$n) {
        this.val$n = val$n;
    }

    @Override
    public void run(boolean z) {
        Nt498.mark(val$n, "read", false, new Nt498$20$1((Nt498$20) this));
    }
}
