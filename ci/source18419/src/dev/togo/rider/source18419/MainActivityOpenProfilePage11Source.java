package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.ProfilePage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$openProfile$page$1$1 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityOpenProfilePage11Source extends Lambda implements Function0 {
    public final ProfilePage $it;

    protected MainActivityOpenProfilePage11Source(ProfilePage it) {
        super(0);
        this.$it = it;
    }

    @Override
    public final Object invoke() {
        this.$it.close();
        return Unit.INSTANCE;
    }
}
