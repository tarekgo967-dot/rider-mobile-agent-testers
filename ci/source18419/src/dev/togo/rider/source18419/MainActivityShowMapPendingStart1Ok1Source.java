package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapPendingView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18473: نقل MainActivity$showMapPending$start$1$ok$1 حرفيًا؛ الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط، وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما smali الأصلي. */
public class MainActivityShowMapPendingStart1Ok1Source extends Lambda implements Function2 {
    public final MainActivity this$0;
    public final MapPendingView $pending;

    protected MainActivityShowMapPendingStart1Ok1Source(MainActivity this_0, MapPendingView pending) {
        super(2);
        this.this$0 = this_0;
        this.$pending = pending;
    }

    public final void invoke(int percent, long megabytes) {
        this.this$0.runOnUiThread(
                new dev.togo.rider.offlinemap.MainActivity$showMapPending$start$1$ok$1$$ExternalSyntheticLambda0(
                        this.this$0, this.$pending, percent, megabytes));
    }

    @Override
    public Object invoke(Object a0, Object a1) {
        invoke(((Number) a0).intValue(), ((Number) a1).longValue());
        return Unit.INSTANCE;
    }

    public static final void invoke$lambda$0(MainActivity this$0,
            MapPendingView $pending, int percent, long megabytes) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($pending, "$pending");
        if (!this$0.isDestroyed() && !this$0.isFinishing()) {
            $pending.progress(percent, megabytes);
        }
    }
}
