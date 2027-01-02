package dev.togo.rider.source18419;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPendingView;
import kotlin.Unit;

/** 18473: نقل MainActivity$showMapPending$1 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. إصلاح 18474: super(0) أُضيفت (كانت غائبة؛ Lambda بلا كونستركتور افتراضي وCI لم يعمل بعد). */
public class MainActivityShowMapPending1Source extends Lambda implements Function0 {
    public final MapPendingView $pending;
    public final MapInstaller $installer;
    public final MainActivity this$0;

    protected MainActivityShowMapPending1Source(MapPendingView pending, MapInstaller installer, MainActivity this_0) {
        super(0);
        this.$pending = pending;
        this.$installer = installer;
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        Log.i("RiderOfflineMap", "map-pending retry");
        this.$pending.progress(0, 0L);
        MainActivity.access$showMapPending$start(this.$installer, this.this$0, this.$pending);
        return Unit.INSTANCE;
    }
}
