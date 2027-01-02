package dev.togo.rider.offlinemap.nav;

import dev.togo.rider.offlinemap.nav.NavSession;

/** 18467: نقل NavSession$Resume101 حرفيًا؛ الغلاف بنفس الاسم
 * public final والكونستركتور (NavSession) يرث هذا السورس.
 * session public لعبور الباكدجة. */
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
