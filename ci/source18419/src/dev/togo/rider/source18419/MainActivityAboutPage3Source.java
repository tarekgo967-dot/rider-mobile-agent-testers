package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.AboutPage;
import dev.togo.rider.offlinemap.MainActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18472: نقل MainActivity$aboutPage$3 حرفيًا (مجموعة صفحات MainActivity)؛
 * الغلاف بنفس الاسم رُفع علمه وكونستركتوره إلى public فقط،
 * وحقول الالتقاط public لعبور الباكدجة، ووصول الرئيسي عبر
 * access$ العامة كما smali الأصلي. */
public class MainActivityAboutPage3Source extends Lambda implements Function0 {
    public final AboutPage $page;

    protected MainActivityAboutPage3Source(AboutPage page) {
        super(0);
        this.$page = page;
    }

    @Override
    public final Object invoke() {
        this.$page.close();
        return Unit.INSTANCE;
    }
}
