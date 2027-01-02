package dev.togo.rider.offlinemap;

import android.util.Log;
import android.widget.Toast;
import dev.togo.rider.helper.BreakHelper;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$startMap$20 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$startMap$20(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        BreakFlag.ManualEnd manualEnd =
                BreakFlag.INSTANCE.manualEnd(this.this$0);
        boolean paused = manualEnd.getPaused();
        boolean workPermission = manualEnd.getWorkPermission();
        String error = manualEnd.getError();
        if (error == null) {
            error = "-";
        }
        Log.i("RiderOfflineMap", "break-end paused=" + paused
                + " work_permission=" + workPermission
                + " error=" + error);
        if (manualEnd.getError() != null) {
            Toast.makeText(this.this$0,
                    "\u062a\u0639\u0630\u0631 \u0625\u0646\u0647\u0627\u0621 \u0627\u0644\u0627\u0633\u062a\u0631\u0627\u062d\u0629. \u062d\u0627\u0648\u0644 \u062a\u0627\u0646\u064a.",
                    1).show();
        }
        BreakHelper.cancelReminder(this.this$0);
        MainActivity.access$renderMapSheet(this.this$0);
        return Unit.INSTANCE;
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
