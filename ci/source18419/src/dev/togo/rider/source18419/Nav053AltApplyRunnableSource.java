package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.NavSession;
import java.util.List;

/**
 * 18457: نقل Nav053AltApplyRunnable (عنقود C3) من smali إلى
 * سورس Java مترجم، تكافؤ حرفي: run تنادي
 * session.nav053ApplyAlternatives(list) بنفس القائمة. الغلاف
 * في smali بيحتفظ بالكونستركتور (NavSession, List) بنفس
 * التوقيع.
 */
public class Nav053AltApplyRunnableSource implements Runnable {
    private final List list;
    private final NavSession session;

    protected Nav053AltApplyRunnableSource(NavSession session, List list) {
        this.session = session;
        this.list = list;
    }

    @Override
    public void run() {
        this.session.nav053ApplyAlternatives(this.list);
    }
}
