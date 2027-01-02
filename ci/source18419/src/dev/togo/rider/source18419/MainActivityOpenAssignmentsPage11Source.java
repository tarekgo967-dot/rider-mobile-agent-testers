package dev.togo.rider.source18419;

import android.util.Log;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openAssignments$page$1$1 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenAssignmentsPage11Source extends Lambda implements Function0 {
    public final AssignmentsPage $view;

    protected MainActivityOpenAssignmentsPage11Source(AssignmentsPage view) {
        super(0);
        this.$view = view;
    }

    @Override
    public final Object invoke() {
        this.$view.close();
        Log.i("RiderOfflineMap", "assignments-closed");
        return Unit.INSTANCE;
    }
}
