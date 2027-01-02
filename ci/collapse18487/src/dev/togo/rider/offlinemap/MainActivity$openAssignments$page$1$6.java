package dev.togo.rider.offlinemap;

import android.util.Log;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$openAssignments$page$1$6 extends Lambda implements Function1 {

    public final MainActivity this$0;
    public final AssignmentsPage $view;

    public MainActivity$openAssignments$page$1$6(MainActivity this$0, AssignmentsPage view) {
        super(1);
        this.this$0 = this$0;
        this.$view = view;
    }

    public final void invoke(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Log.i("RiderOfflineMap", "assignments-report id=" + id);
        MainActivity.access$setCurrentOrderId$p(this.this$0, id);
        this.$view.close();
        MainActivity.access$confirmDelivery(this.this$0);
    }

    @Override
    public Object invoke(Object a0) {
        invoke((String) a0);
        return Unit.INSTANCE;
    }
}
