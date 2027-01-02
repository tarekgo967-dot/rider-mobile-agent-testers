package dev.togo.rider.source18419;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.util.Log;
import dev.togo.rider.offlinemap.routing.LatLng;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/**
 * 18446: نقل وحدة RerouteAlert كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا تغيير مرئي/وظيفي مقصود. نفس key (%.5f,%.5f مفصولة ;) وchanged/eligible (reason=deviation) وplay (sfx/reroute.mp3، لوج NavSession) وحقل player الستاتيك؛ لامبدة key$1 والـExternalSyntheticLambda0 اتحذفتا من smali لأن مرجعهما الوحيد كان الجسم القديم والجسم الجديد فيه anonymous بنفس السلوك، و$r8$lambda محفوظة بتوقيعها.
 * RerouteAlert في smali غلاف يرث RerouteAlertSource وبيحتفظ بـINSTANCE وclinit
 * والكونستركتور الخاص بنفس التوقيع الأصلي.
 */
/* loaded from: classes.dex */
public class RerouteAlertSource {
    private static MediaPlayer player;

    protected RerouteAlertSource() {
    }

    private final String key(List points) {
        return CollectionsKt.joinToString$default(points, ";", null, null, 0, null, new Function1() { // from class: dev.togo.rider.offlinemap.nav.RerouteAlert$key$1
            @Override
            public final Object invoke(Object itObj) {
                LatLng it = (LatLng) itObj;
                Intrinsics.checkNotNullParameter(it, "it");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(Locale.US, "%.5f,%.5f", Arrays.copyOf(new Object[]{Double.valueOf(it.getLat()), Double.valueOf(it.getLng())}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            }
        }, 30, null);
    }

    public final boolean changed(List old, List r5) {
        if (old == null || r5 == null || old.size() < 2 || r5.size() < 2) {
            return false;
        }
        return !Intrinsics.areEqual(key(old), key(r5));
    }

    public final boolean eligible(String reason, boolean wasOn, boolean wasFallback, List old, List r6) {
        return Intrinsics.areEqual(reason, "deviation") && wasOn && !wasFallback && old != null && changed(old, r6);
    }

    public final void play(Context context, boolean muted, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (muted) {
            Log.i("NavSession", tag + " skipped=muted");
            return;
        }
        try {
            MediaPlayer mediaPlayer = player;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            AssetFileDescriptor openFd = context.getAssets().openFd("sfx/reroute.mp3");
            Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
            openFd.close();
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: dev.togo.rider.offlinemap.nav.RerouteAlert$$ExternalSyntheticLambda0
                @Override
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    play$lambda$1$lambda$0(mediaPlayer3);
                }
            });
            mediaPlayer2.prepare();
            mediaPlayer2.start();
            player = mediaPlayer2;
            Log.i("NavSession", tag + " played=true");
        } catch (Exception e) {
            Log.i("NavSession", tag + " played=false failed=" + e.getClass().getSimpleName());
        }
    }
    public static final void play$lambda$1$lambda$0(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
        if (player == mediaPlayer) {
            player = null;
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.RerouteAlert بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.RerouteAlert clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.RerouteAlert();
    }
}
