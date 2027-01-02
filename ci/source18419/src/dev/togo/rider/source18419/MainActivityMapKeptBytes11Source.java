package dev.togo.rider.source18419;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/** 18474: نقل MainActivity$mapKeptBytes$1$1 حرفيًا من smali tree173؛ الغلاف بنفس الاسم والتوقيعات، رفع علم فقط (package->public للغلاف/الكونستركتور حيث كان package) وحقول الالتقاط public في السورس لعبور الباكدجة، ووصول الرئيسي عبر access$ العامة كما الأصل. */
public class MainActivityMapKeptBytes11Source extends Lambda implements Function1 {

    protected MainActivityMapKeptBytes11Source() {
        super(1);
    }

    public final Boolean invoke(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isFile());
    }

    @Override
    public Object invoke(Object a0) {
        return invoke((File) a0);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1 بنفس الترتيب
    public static dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1 clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1();
    }
}
