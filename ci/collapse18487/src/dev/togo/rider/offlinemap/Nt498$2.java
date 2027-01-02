package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Nt498$2 implements Runnable {


    public Nt498$2() {
    }

    @Override
    public void run() {
        try {
            Nt498.celCheck();
        } catch (Throwable th) {
        }
        Nt498.access$100().postDelayed(this, 5000L);
    }
}
