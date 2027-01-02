package dev.togo.rider.source18419;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer;
import dev.togo.rider.offlinemap.nav.voice.VoiceCatalog;
import dev.togo.rider.offlinemap.nav.voice.VoiceQueue;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18446: نقل وحدة NavVoicePlayer كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس TAG=NavVoice والحقول وsay (dropPending عند كليب
 * مناورة، say$default بماسك 2) وstart/finish/fail (retry مرة واحدة)/
 * stopCurrent/releasePlayer/release/stop101 ولوجات voice-count/
 * play/done/fail/retry/stop/missing بنفس النصوص، والـ$r8$lambda
 * الثلاثة (أسماؤها فيها شرطة لا تصح في Java) فضلت في غلاف smali
 * بتوقيعاتها وتفوّض لـstart$lambda$1/2/3 في السورس (وُسّع وصولها
 * private←public لهذا النداء، ووسيط this$0 في start$lambda$2/3 نوعه NavVoicePlayerSource لأن الحقول الخاصة لا تُنال عبر نوع الغلاف في Java). لامبدات ExternalSyntheticLambda0/1/2
 * وsay$2 اتحذفت من smali لأن مرجعها الوحيد كان الجسم القديم والجسم
 * الجديد فيه anonymous بنفس السلوك؛ jadx أخطأ في onError فمرّر
 * this (الليسنر) بدل الخارجي فأُصلح من smali. حقل Companion
 * الستاتيك وclinit وكلاس Companion الـpackage-private فضلوا في
 * smali زي ما هما (فخ IllegalAccessError لو اتنقل باكدج تانية).
 * NavVoicePlayer في smali غلاف يرث NavVoicePlayerSource
 * وكونستركتوراه بنفس التوقيعين (العام والـsynthetic بماسك 2 ←
 * assetsDir=voice).
 */
/* loaded from: classes.dex */
public class NavVoicePlayerSource {
    @Deprecated
    public static final String TAG = "NavVoice";
    private final String assetsDir;
    private final Context context;
    private String current;
    private int cut;
    private int failed;
    private final Handler main;
    private int missing;
    private boolean muted;
    private int played;
    private MediaPlayer player;
    private final VoiceQueue queue;
    private boolean released;
    private final HashSet retried;
    private long startedAt;

    public final void stop101() {
        this.queue.clear();
        stopCurrent("weak-gps");
    }

    public NavVoicePlayerSource(Context context, String assetsDir) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsDir, "assetsDir");
        this.context = context;
        this.assetsDir = assetsDir;
        this.queue = new VoiceQueue(0, 1, null);
        this.main = new Handler(Looper.getMainLooper());
        this.retried = new HashSet();
    }

    public /* synthetic */ NavVoicePlayerSource(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "voice" : str);
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final void setMuted(boolean z) {
        this.muted = z;
        if (z) {
            this.queue.clear();
        }
    }

    public static /* synthetic */ void say$default(NavVoicePlayer navVoicePlayer, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        navVoicePlayer.say(list, z);
    }

    public final void say(List clips, boolean replacePending) {
        String submit;
        Intrinsics.checkNotNullParameter(clips, "clips");
        if (this.released || this.muted) {
            return;
        }
        List list = clips;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (VoiceCatalog.INSTANCE.isManeuverClip((String) it.next())) {
                        this.queue.dropPending(new Function1() {
                            @Override
                            public final Object invoke(Object itObj) {
                                String it2 = (String) itObj;
                                Intrinsics.checkNotNullParameter(it2, "it");
                                return Boolean.valueOf(!VoiceCatalog.INSTANCE.isManeuverClip(it2));
                            }
                        });
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        for (Object item : clips) {
            String str = (String) item;
            if (str.length() != 0 && (submit = this.queue.submit(str, replacePending)) != null) {
                start(submit);
            }
        }
    }

    public static /* synthetic */ void say$default(NavVoicePlayer navVoicePlayer, String[] strArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        navVoicePlayer.say(strArr, z);
    }

    public final void say(String[] clips, boolean replacePending) {
        Intrinsics.checkNotNullParameter(clips, "clips");
        say(ArraysKt.toList(clips), replacePending);
    }

    public final boolean isSpeaking() {
        return this.current != null;
    }

    private final void counters(String tag) {
        Log.i(TAG, "voice-count " + tag + " played=" + this.played + " cut=" + this.cut + " failed=" + this.failed + " missing=" + this.missing);
    }

    private final void start(final String clip) {
        if (this.released) {
            return;
        }
        stopCurrent(null);
        this.current = clip;
        this.startedAt = System.currentTimeMillis();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.player = mediaPlayer;
        try {
            AssetFileDescriptor openFd = this.context.getAssets().openFd(this.assetsDir + "/" + clip + ".ogg");
            Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
            mediaPlayer.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
            openFd.close();
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer$$ExternalSyntheticLambda0
                @Override
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    start$lambda$1(clip, mediaPlayer2);
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer$$ExternalSyntheticLambda1
                @Override
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    start$lambda$2(NavVoicePlayerSource.this, clip, mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer$$ExternalSyntheticLambda2
                @Override
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    return start$lambda$3(clip,
                            NavVoicePlayerSource.this, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.prepareAsync();
        } catch (Throwable th) {
            this.missing++;
            Log.w(TAG, "missing clip=" + clip + " " + th.getClass().getSimpleName());
            counters("clip=" + clip);
            fail(clip);
        }
    }
    public static final void start$lambda$1(String clip, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(clip, "$clip");
        Log.i(TAG, "play clip=" + clip);
        mediaPlayer.start();
    }
    public static final void start$lambda$2(NavVoicePlayerSource this$0, String clip, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(clip, "$clip");
        long currentTimeMillis = System.currentTimeMillis() - this$0.startedAt;
        this$0.played++;
        Log.i(TAG, "done clip=" + clip + " ms=" + currentTimeMillis);
        this$0.counters("clip=" + clip);
        this$0.finish();
    }
    public static final boolean start$lambda$3(String clip, NavVoicePlayerSource this$0, MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(clip, "$clip");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.w(TAG, "fail clip=" + clip + " what=" + i + " extra=" + i2);
        this$0.fail(clip);
        return true;
    }

    private final void finish() {
        String finished = this.queue.finished();
        this.current = null;
        releasePlayer();
        if (finished != null) {
            start(finished);
        }
    }

    private final void fail(String clip) {
        this.failed++;
        if (this.retried.add(clip)) {
            Log.i(TAG, "retry clip=" + clip);
            counters("retry");
            this.current = null;
            releasePlayer();
            start(clip);
            return;
        }
        String failed = this.queue.failed(clip);
        this.current = null;
        releasePlayer();
        if (failed != null) {
            start(failed);
        }
    }

    private final void stopCurrent(String reason) {
        String str = this.current;
        if (str != null && reason != null) {
            this.cut++;
            Log.i(TAG, "stop clip=" + str + " reason=" + reason);
            counters("clip=" + this.current);
        }
        this.current = null;
        releasePlayer();
    }

    private final void releasePlayer() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            return;
        }
        this.player = null;
        try {
            mediaPlayer.reset();
        } catch (Throwable unused) {
        }
        try {
            mediaPlayer.release();
        } catch (Throwable unused2) {
        }
    }

    public final void release() {
        this.released = true;
        this.queue.clear();
        stopCurrent("release");
        this.main.removeCallbacksAndMessages(null);
    }

    

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer$Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer$Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
