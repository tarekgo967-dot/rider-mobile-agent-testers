package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.NotificationPanel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18475: نقل MainActivity$startMap$12 حرفيًا من smali tree174 (نصف startMap الأول)؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. الخريطة بلا أي تغيير محرك/بلاطات/ستايل/سلوك. */
public class MainActivityStartMap12Source extends Lambda implements Function0 {
    public final MainActivity this$0;

    protected MainActivityStartMap12Source(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        if (this.this$0.consumeOutsideClose("notifications")) {
            return Unit.INSTANCE;
        }
        NotificationPanel panel =
                MainActivity.access$notificationPanel(this.this$0);
        if (panel.isPanelOpen()) {
            Log.i("RiderOfflineMap",
                    "notifications-close source=bell");
            panel.close();
        } else {
            Log.i("RiderOfflineMap",
                    "notifications-open source=bell");
            MainActivity.access$closeOtherPopovers(this.this$0,
                    "notifications");
            panel.show(MainActivity
                    .access$getNotificationItems$p(this.this$0));
        }
        // عيب أصلي محفوظ: في smali goto لنهاية الدالة بعد فرعي
        // close/show فالكتلة التالية (591-595) ميتة ولا تُنفذ
        // أبدًا (jadx فشل فيها unreachable blocks)؛ قرارها لطارق
        if (false) {
            if (MainActivity.access$getNotificationItems$p(
                    this.this$0) == null) {
                MainActivity.access$loadNotifications(this.this$0);
            }
            List items = MainActivity
                    .access$getNotificationItems$p(this.this$0);
            List unopened;
            if (items != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    NotificationCenter.Item item =
                            (NotificationCenter.Item) it.next();
                    if (item.getOpenedAt() == null) {
                        arrayList.add(item);
                    }
                }
                unopened = arrayList;
            } else {
                unopened = null;
            }
            if (unopened == null) {
                unopened = CollectionsKt.emptyList();
            }
            Log.i("RiderOfflineMap",
                    "notifications-open mark-opened rows="
                            + unopened.size());
            Iterator it2 = unopened.iterator();
            while (it2.hasNext()) {
                NotificationCenter.Item item =
                        (NotificationCenter.Item) it2.next();
                MainActivity.access$markNotification(this.this$0,
                        item.getId(), "opened");
            }
        }
        return Unit.INSTANCE;
    }
}
