package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$19$1$1 implements Nt498$Cb {

    protected final Nt498$19$1 this$1;

    public Nt498$19$1$1(Nt498$19$1 this$1) {
        this.this$1 = this$1;
    }

    @Override
    public void run(boolean z2) {
        Nt498.renderBadge();
        if (Nt498.access$800()) {
            Nt498.renderPanel();
        }
        Nt498.access$100().postDelayed(new Nt498$19$1$1$1((Nt498$19$1$1) this), 500L);
    }
}
