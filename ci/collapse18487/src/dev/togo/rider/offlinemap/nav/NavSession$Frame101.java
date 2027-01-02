package dev.togo.rider.offlinemap.nav;

import android.view.Choreographer;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavSession$Frame101 implements Choreographer.FrameCallback {

    public final NavSession session;

    public NavSession$Frame101(NavSession session) {
        this.session = session;
    }

    @Override
    public void doFrame(long j) {
        this.session.navFrame101(j);
    }
}
