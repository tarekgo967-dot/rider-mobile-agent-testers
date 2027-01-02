package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavSession;

/** 18467: نقل NavSession$Resume101 حرفيًا؛ الغلاف بنفس الاسم
 * public final والكونستركتور (NavSession) يرث هذا السورس.
 * session public لعبور الباكدجة. */
public class NavSessionResume101Source implements Runnable {
    public final NavSession session;

    protected NavSessionResume101Source(NavSession session) {
        this.session = session;
    }

    @Override
    public void run() {
        this.session.navResume101();
    }
}
