package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$maybeShowReward$dialog$1$2 extends Lambda implements Function0 {

    public final MainActivity this$0;
    public final NotificationCenter.Item $due;

    public MainActivity$maybeShowReward$dialog$1$2(MainActivity this_0, NotificationCenter.Item due) {
        super(0);
        this.this$0 = this_0;
        this.$due = due;
    }

    @Override
    public final Object invoke() {
        MainActivity.access$getRewardShownIds$p(this.this$0).add(this.$due.getId());
        Log.i("RiderOfflineMap", "reward-details-open id=" + this.$due.getId());
        MainActivity.access$notificationPanel(this.this$0)
                .show(MainActivity.access$getNotificationItems$p(this.this$0));
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
