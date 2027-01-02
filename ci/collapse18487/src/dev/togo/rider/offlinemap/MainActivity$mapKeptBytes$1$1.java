package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$mapKeptBytes$1$1 extends Lambda implements Function1 {


    public MainActivity$mapKeptBytes$1$1() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1 INSTANCE = new dev.togo.rider.offlinemap.MainActivity$mapKeptBytes$1$1();
}
