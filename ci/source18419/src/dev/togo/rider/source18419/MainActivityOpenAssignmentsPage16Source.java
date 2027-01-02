package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openAssignments$page$1$6 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenAssignmentsPage16Source extends Lambda implements Function1 {
    public final MainActivity this$0;
    public final AssignmentsPage $view;

    protected MainActivityOpenAssignmentsPage16Source(MainActivity this$0, AssignmentsPage view) {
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
