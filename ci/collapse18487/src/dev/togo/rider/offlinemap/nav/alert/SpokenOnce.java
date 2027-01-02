package dev.togo.rider.offlinemap.nav.alert;

import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class SpokenOnce {


    private final int capacity;
    private final LinkedHashSet seen;

    public SpokenOnce() {
        this(0, 1, null);
    }

    public SpokenOnce(int i) {
        this.capacity = i;
        this.seen = new LinkedHashSet();
    }

    public SpokenOnce(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 64 : i);
    }

    public final boolean canSpeak(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return !this.seen.contains(key);
    }

    public final void commit(String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.seen.size() >= this.capacity && (str = (String) CollectionsKt.firstOrNull(this.seen)) != null) {
            this.seen.remove(str);
        }
        this.seen.add(key);
    }

    public final boolean trySpeak(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!canSpeak(key)) {
            return false;
        }
        commit(key);
        return true;
    }

    public final void forget(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        LinkedHashSet linkedHashSet = this.seen;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (StringsKt.startsWith$default((String) obj, prefix, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        this.seen.removeAll(arrayList);
    }

    public final void clear() {
        this.seen.clear();
    }

    public final int size() {
        return this.seen.size();
    }

    

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.nav.alert.SpokenOnce بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.alert.SpokenOnce.Companion Companion = new dev.togo.rider.offlinemap.nav.alert.SpokenOnce.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }

        public Companion(
                DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String key(String routeKey, String step, int band) {
            Intrinsics.checkNotNullParameter(routeKey, "routeKey");
            Intrinsics.checkNotNullParameter(step, "step");
            return routeKey + "|" + step + "|" + band;
        }
    }
}
