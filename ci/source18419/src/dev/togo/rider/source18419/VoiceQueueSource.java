package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.nav.voice.VoiceQueue;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18446: نقل وحدة VoiceQueue كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس capacity (افتراضي 4 في synthetic ctor بماسك 1)
 * وpending من kotlin ArrayDeque وسلوك submit/finished/failed/
 * advance/dropPending/clear وsubmit$default (mask2 ← false).
 * jadx سمّى current() باسم getPlaying من ميتاداتا الـgetter؛
 * الاسم في smali هو current() فأُعيد حرفيًا.
 * VoiceQueue في smali غلاف يرث VoiceQueueSource وكونستركتوراته
 * الثلاثة بنفس التوقيعات.
 */
/* loaded from: classes.dex */
public class VoiceQueueSource {
    private final int capacity;
    private final ArrayDeque pending;
    private String playing;

    public VoiceQueueSource() {
        this(0, 1, null);
    }

    public VoiceQueueSource(int i) {
        this.capacity = i;
        this.pending = new ArrayDeque();
    }

    public /* synthetic */ VoiceQueueSource(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 4 : i);
    }

    public final boolean isPlaying() {
        return this.playing != null;
    }

    public final String current() {
        return this.playing;
    }

    public final List pending() {
        return CollectionsKt.toList(this.pending);
    }

    public static /* synthetic */ String submit$default(VoiceQueue voiceQueue, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return voiceQueue.submit(str, z);
    }

    public final String submit(String clip, boolean replacePending) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        if (clip.length() == 0) {
            return null;
        }
        if (this.playing == null && this.pending.isEmpty()) {
            this.playing = clip;
            return clip;
        }
        if (replacePending) {
            this.pending.clear();
            this.pending.addLast(clip);
            return null;
        }
        if (this.pending.size() >= this.capacity) {
            return null;
        }
        this.pending.addLast(clip);
        return null;
    }

    public final String finished() {
        this.playing = null;
        return advance();
    }

    public final String failed(String clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        if (Intrinsics.areEqual(clip, this.playing)) {
            this.playing = null;
            return advance();
        }
        this.pending.remove(clip);
        return null;
    }

    private final String advance() {
        String removeFirstOrNull = (String) this.pending.removeFirstOrNull();
        if (removeFirstOrNull == null) {
            return null;
        }
        this.playing = removeFirstOrNull;
        return removeFirstOrNull;
    }

    public final void dropPending(Function1 keep) {
        Intrinsics.checkNotNullParameter(keep, "keep");
        ArrayDeque arrayDeque = this.pending;
        ArrayList arrayList = new ArrayList();
        for (Object item : arrayDeque) {
            String str = (String) item;
            if (((Boolean) keep.invoke(str)).booleanValue()) {
                arrayList.add(str);
            }
        }
        this.pending.clear();
        this.pending.addAll(arrayList);
    }

    public final void clear() {
        this.playing = null;
        this.pending.clear();
    }
}
