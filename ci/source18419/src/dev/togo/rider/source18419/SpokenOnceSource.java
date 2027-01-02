package dev.togo.rider.source18419;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18446: نقل وحدة SpokenOnce كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس capacity (افتراضي 64 في synthetic ctor بماسك 1)
 * وseen LinkedHashSet وإخلاء الأقدم عند الامتلاء في commit وforget
 * بالبادئة. حقل Companion الستاتيك وclinit فضلوا في غلاف smali
 * بنفس التوقيع، وCompanion نفسه غلاف يرث SpokenOnceCompanionSource.
 * SpokenOnce في smali غلاف يرث SpokenOnceSource وكونستركتوراته
 * الثلاثة بنفس التوقيعات.
 */
/* loaded from: classes.dex */
public class SpokenOnceSource {

    private final int capacity;
    private final LinkedHashSet seen;

    public SpokenOnceSource() {
        this(0, 1, null);
    }

    public SpokenOnceSource(int i) {
        this.capacity = i;
        this.seen = new LinkedHashSet();
    }

    public /* synthetic */ SpokenOnceSource(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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
    public static dev.togo.rider.offlinemap.nav.alert.SpokenOnce.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.nav.alert.SpokenOnce.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
