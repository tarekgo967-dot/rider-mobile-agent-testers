package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.ProfilePage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openProfile$page$1$2 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenProfilePage12Source extends Lambda implements Function0 {
    public final ProfilePage $it;
    public final MainActivity this$0;

    protected MainActivityOpenProfilePage12Source(ProfilePage it, MainActivity this$0) {
        super(0);
        this.$it = it;
        this.this$0 = this$0;
    }

    @Override
    public final Object invoke() {
        this.$it.close();
        MainActivity.access$openSettings(this.this$0);
        return Unit.INSTANCE;
    }
}
