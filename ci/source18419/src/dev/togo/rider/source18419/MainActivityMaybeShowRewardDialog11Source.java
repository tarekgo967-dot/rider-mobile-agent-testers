package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationCenter;
import kotlin.Unit;

/** 18473: نقل MainActivity$maybeShowReward$dialog$1$1 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityMaybeShowRewardDialog11Source extends Lambda implements Function0 {
    public final MainActivity this$0;
    public final NotificationCenter.Item $due;

    protected MainActivityMaybeShowRewardDialog11Source(MainActivity this_0, NotificationCenter.Item due) {
        super(0);
        this.this$0 = this_0;
        this.$due = due;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$getRewardShownIds$p(this.this$0).add(this.$due.getId());
        MainActivity.access$markNotification(this.this$0, this.$due.getId(), "acknowledged");
        Log.i("RiderOfflineMap", "reward-ack id=" + this.$due.getId());
        return Unit.INSTANCE;
    }
}
