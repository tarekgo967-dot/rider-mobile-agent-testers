package dev.togo.rider.offlinemap.nav;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.util.Log;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.source18419.*;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class RerouteAlert {

    private static MediaPlayer player;

    public RerouteAlert() {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.nav.RerouteAlert INSTANCE = new dev.togo.rider.offlinemap.nav.RerouteAlert();
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void access$r8$lambda$Jg1UsikC_IID70m9UoIiME0nzDM(android.media.MediaPlayer a0) {
        play$lambda$1$lambda$0(a0);
        return;
    }
}
