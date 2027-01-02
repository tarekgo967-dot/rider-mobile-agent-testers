package dev.togo.rider.source18419;

import android.view.Choreographer;
import dev.togo.rider.offlinemap.nav.NavSession;

/** 18467: نقل NavSession$Frame101 حرفيًا؛ الغلاف بنفس الاسم
 * public final والكونستركتور (NavSession) يرث هذا السورس.
 * session public لأن الغلاف في باكدجة أخرى (رفع علم فقط). */
public class NavSessionFrame101Source implements Choreographer.FrameCallback {
    public final NavSession session;

    protected NavSessionFrame101Source(NavSession session) {
        this.session = session;
    }

    @Override
    public void doFrame(long j) {
        this.session.navFrame101(j);
    }
}
