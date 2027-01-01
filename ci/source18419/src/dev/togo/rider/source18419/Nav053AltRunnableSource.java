package dev.togo.rider.source18419;

import android.os.Handler;
import android.os.Looper;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.nav.Nav053AltApplyRunnable;
import dev.togo.rider.offlinemap.nav.NavSession;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.OsrmEngine;

/**
 * 18457: نقل Nav053AltRunnable (عنقود C3) من smali إلى سورس
 * Java مترجم، تكافؤ حرفي: run تجيب nav053DestLatLng، وعند
 * وجودها تنشر Nav053AltApplyRunnable على main handler بنتيجة
 * OsrmEngine.alternatives بين النقطتين، وإلا/عند أي Throwable
 * تضبط Nav053.altBusy=false. الغلاف في smali بيحتفظ
 * بالكونستركتور (NavSession) بنفس التوقيع.
 */
public class Nav053AltRunnableSource implements Runnable {
    private final NavSession session;

    protected Nav053AltRunnableSource(NavSession session) {
        this.session = session;
    }

    @Override
    public void run() {
        try {
            double[] dest = this.session.nav053DestLatLng();
            if (dest != null) {
                new Handler(Looper.getMainLooper()).post(
                        new Nav053AltApplyRunnable(this.session,
                                new OsrmEngine().alternatives(
                                        new LatLng(dest[0], dest[1]),
                                        new LatLng(dest[2], dest[3]))));
            } else {
                Nav053.altBusy = false;
            }
        } catch (Throwable unused) {
            Nav053.altBusy = false;
        }
    }
}
