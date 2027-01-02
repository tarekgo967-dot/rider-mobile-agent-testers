package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$5;
import dev.togo.rider.offlinemap.Nt498$5$1;
import dev.togo.rider.offlinemap.Nt498$Cb;

import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$5;
import dev.togo.rider.offlinemap.Nt498$5$1;
import dev.togo.rider.offlinemap.Nt498$Cb;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.WriteKey;

/** 18465: نقل داخلية Nt498$5 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$5 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4985Source implements Runnable {
    protected final Nt498$Cb val$done;
    protected final String val$ev;
    protected final String val$key;
    protected final boolean val$loud;
    protected final NotificationCenter.Item val$n;

    protected Nt4985Source(String val$key, NotificationCenter.Item val$n, String val$ev, boolean val$loud, Nt498$Cb val$done) {
        this.val$key = val$key;
        this.val$n = val$n;
        this.val$ev = val$ev;
        this.val$loud = val$loud;
        this.val$done = val$done;
    }

    @Override
    public void run() {
        boolean z2 = false;
        try {
            String ensureFresh = SessionGate.INSTANCE.ensureFresh(Nt498.access$400());
            if (ensureFresh == null || ensureFresh.trim().isEmpty()) {
                ensureFresh = new AuthClient(Nt498.access$400()).refreshJwt(Nt498.access$400());
            }
            if (ensureFresh != null && !ensureFresh.trim().isEmpty()) {
                GatewayClient.Answer answer = NotificationCenter.INSTANCE.mark(new PostgrestClient(ensureFresh), val$n.getId(), val$ev, WriteKey.INSTANCE.keyFor(Nt498.access$400(), "notif_mark", val$key, "id=" + val$n.getId() + ";ev=" + val$ev));
                if (answer != null && answer.getOk()) {
                    z2 = true;
                }
                Log.i("RiderOfflineMap", "notification-mark id=" + val$n.getId() + " event=" + val$ev + " ok=" + z2 + " code=" + (answer == null ? "-" : answer.getCode()));
                if (z2) {
                    WriteKey.INSTANCE.clear(Nt498.access$400(), "notif_mark", val$key);
                }
            }
        } catch (Exception e) {
            Log.i("RiderOfflineMap", "notification-mark failed " + e);
        }
        if (z2) {
            long currentTimeMillis = System.currentTimeMillis();
            Nt498.access$1300(val$n, val$ev, Nt498.access$1200(currentTimeMillis));
            Nt498.access$1000().put(val$key, Long.valueOf(currentTimeMillis));
            NotificationCenter.Item find = Nt498.access$300(val$n.getId());
            if (find != null && find != val$n) {
                Nt498.access$1300(find, val$ev, Nt498.access$1200(currentTimeMillis));
            }
        }
        Nt498.access$100().post(new Nt498$5$1((Nt498$5) this, z2));
    }
}
