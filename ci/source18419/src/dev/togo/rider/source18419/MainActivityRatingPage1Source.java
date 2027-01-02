package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.RatingPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$ratingPage$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityRatingPage1Source extends Lambda implements Function0 {
    public final RatingPage $it;

    protected MainActivityRatingPage1Source(RatingPage it) {
        super(0);
        this.$it = it;
    }

    @Override
    public final Object invoke() {
        this.$it.close();
        return Unit.INSTANCE;
    }
}
