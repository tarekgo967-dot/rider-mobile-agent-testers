package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.source18419.*;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NavSession$Resume101 implements Runnable {

    public final NavSession session;

    public NavSession$Resume101(NavSession session) {
        this.session = session;
    }

    @Override
    public void run() {
        this.session.navResume101();
    }
}
