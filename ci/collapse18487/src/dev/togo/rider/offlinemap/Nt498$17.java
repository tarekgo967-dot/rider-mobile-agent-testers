package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$17 implements Nt498$Cb {

    protected final Nt498$Cb val$done;

    public Nt498$17(Nt498$Cb val$done) {
        this.val$done = val$done;
    }

    @Override
    public void run(boolean z2) {
        if (!z2) {
            if (val$done != null) {
                val$done.run(false);
            }
        } else {
            Nt498.access$2000();
            if (val$done != null) {
                val$done.run(true);
            }
        }
    }
}
