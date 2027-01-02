package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$4;
import dev.togo.rider.offlinemap.Nt498$4$1;
import dev.togo.rider.offlinemap.Nt498$4$2;
import dev.togo.rider.offlinemap.Nt498$4$3;
import dev.togo.rider.offlinemap.Nt498$4$4;

import android.util.Log;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.Nt498$4;
import dev.togo.rider.offlinemap.Nt498$4$1;
import dev.togo.rider.offlinemap.Nt498$4$2;
import dev.togo.rider.offlinemap.Nt498$4$3;
import dev.togo.rider.offlinemap.Nt498$4$4;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.SessionGate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/** 18465: نقل داخلية Nt498$4 (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$4 في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt4984Source implements Runnable {

    protected Nt4984Source() {
    }

    @Override
    public void run() {
        try {
            String ensureFresh = SessionGate.INSTANCE.ensureFresh(Nt498.access$400());
            if (ensureFresh == null || ensureFresh.trim().isEmpty()) {
                ensureFresh = new AuthClient(Nt498.access$400()).refreshJwt(Nt498.access$400());
            }
            if (ensureFresh != null && !ensureFresh.trim().isEmpty()) {
                NotificationCenter.Answer load = NotificationCenter.INSTANCE.load(new PostgrestClient(ensureFresh));
                if (load != null && load.getOk()) {
                    HashSet hashSet = new HashSet();
                    Iterator it = Nt498.access$700().iterator();
                    while (it.hasNext()) {
                        hashSet.add(((NotificationCenter.Item) it.next()).getId());
                    }
                    boolean z2 = Nt498.access$600() == null;
                    List<NotificationCenter.Item> prepared = Nt498.access$900(load.getItems());
                    long currentTimeMillis = System.currentTimeMillis();
                    for (NotificationCenter.Item item : prepared) {
                        String[] strArr = {"opened", "read", "acknowledged", "delivered"};
                        for (int i = 0; i < 4; i++) {
                            String str = strArr[i];
                            Long l = (Long) Nt498.access$1000().get(item.getId() + ":" + str);
                            if (l != null && currentTimeMillis - l.longValue() < 20000L && Nt498.access$1100(item, str) == null) {
                                Nt498.access$1300(item, str, Nt498.access$1200(l.longValue()));
                            }
                        }
                    }
                    Collections.sort(prepared, new Nt498$4$3((Nt498$4) this));
                    Nt498.access$702(prepared);
                    Nt498.access$602(true);
                    Nt498.access$1402(currentTimeMillis);
                    Nt498.access$502(false);
                    Log.i("RiderOfflineMap", "notifications rows=" + prepared.size() + " ok=true code=- unread=" + Nt498.unreadCount(Nt498.access$700()));
                    if (!z2 && !Nt498.access$000()) {
                        for (NotificationCenter.Item item2 : (List<NotificationCenter.Item>) Nt498.access$700()) {
                            if (!hashSet.contains(item2.getId()) && ("high".equals(item2.priority) || "urgent".equals(item2.priority))) {
                                Nt498.access$1500(item2);
                            }
                        }
                    }
                    Iterator it2 = new ArrayList(Nt498.access$700()).iterator();
                    while (it2.hasNext()) {
                        Nt498.mark((NotificationCenter.Item) it2.next(), "delivered", false, null);
                    }
                    if (Nt498.access$800()) {
                        Iterator it3 = new ArrayList(Nt498.access$700()).iterator();
                        while (it3.hasNext()) {
                            Nt498.mark((NotificationCenter.Item) it3.next(), "opened", false, null);
                        }
                    }
                    Nt498.access$100().post(new Nt498$4$4((Nt498$4) this));
                    return;
                }
                Nt498.access$602(false);
                Nt498.access$502(false);
                final String error = load == null ? "SRV" : load.getError();
                Log.i("RiderOfflineMap", "notifications rows=0 ok=false code=" + error + " unread=" + Nt498.unreadCount(Nt498.access$700()));
                Nt498.access$100().post(new Nt498$4$2((Nt498$4) this, error));
                return;
            }
            Nt498.access$502(false);
            Log.i("RiderOfflineMap", "notifications skip reason=no-session");
            Nt498.access$100().post(new Nt498$4$1((Nt498$4) this));
        } catch (Exception e) {
            Nt498.access$502(false);
            Nt498.access$602(false);
            Log.i("RiderOfflineMap", "notifications load failed " + e);
        }
    }
}
