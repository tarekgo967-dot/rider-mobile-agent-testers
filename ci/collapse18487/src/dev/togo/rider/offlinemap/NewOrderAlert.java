package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import dev.togo.rider.source18419.*;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class NewOrderAlert {

    public static final long RING_EVERY_MS = 4000L;

    private final Context context;
    private final Handler handler;
    private MediaPlayer player;
    private final Runnable ring;
    private boolean ringing;

    public NewOrderAlert(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.handler = new Handler(Looper.getMainLooper());
        this.ring = new Runnable() {
            @Override public void run() {
                try {
                    run$orig111();
                } catch (Throwable th) {
                    Log.e("RiderOfflineMap", "async-guard111 newOrderRing",
                            th);
                }
            }

            public void run$orig111() {
                if (!ringing) {
                    return;
                }
                play();
                vibrate();
                handler.postDelayed(this, RING_EVERY_MS);
            }
        };
    }

    public static final Handler access$getHandler$p(NewOrderAlert self) {
        return ((NewOrderAlert) self).handler;
    }

    public static final boolean access$getRinging$p(NewOrderAlert self) {
        return ((NewOrderAlert) self).ringing;
    }

    public static final void access$play(NewOrderAlert self) {
        ((NewOrderAlert) self).play();
    }

    public static final void access$vibrate(NewOrderAlert self) {
        ((NewOrderAlert) self).vibrate();
    }

    public final void start(boolean muted) {
        if (this.ringing) {
            return;
        }
        if (muted) {
            Log.i("RiderSound", "new-order skipped reason=muted");
            return;
        }
        this.ringing = true;
        Log.i("RiderSound", "new-order started every=4000ms");
        this.ring.run();
    }

    public final void stop(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.ringing) {
            this.ringing = false;
            this.handler.removeCallbacks(this.ring);
            try {
                MediaPlayer mediaPlayer = this.player;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
                MediaPlayer mediaPlayer2 = this.player;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                }
            } catch (Throwable unused) {
            }
            this.player = null;
            Log.i("RiderSound", "new-order stopped reason=" + reason);
        }
    }

    private final void play() {
        Throwable failure = null;
        try {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            AssetFileDescriptor openFd =
                    this.context.getAssets().openFd("sfx/new-order.mp3");
            Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
            mediaPlayer2.setDataSource(openFd.getFileDescriptor(),
                    openFd.getStartOffset(), openFd.getLength());
            openFd.close();
            mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(4).setContentType(4).build());
            mediaPlayer2.prepare();
            mediaPlayer2.start();
            this.player = mediaPlayer2;
        } catch (Throwable th) {
            failure = th;
        }
        if (failure != null) {
            Log.w("RiderSound",
                    "new-order play-failed " + failure.getMessage());
        }
    }

    private final void vibrate() {
        Vibrator vibrator =
                (Vibrator) this.context.getSystemService(Vibrator.class);
        if (vibrator != null && vibrator.hasVibrator()) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(
                            new long[]{180, 120, 180}, -1));
                } else {
                    vibrator.vibrate(new long[]{180, 120, 180}, -1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.NewOrderAlert بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    private static final dev.togo.rider.offlinemap.NewOrderAlert.Companion Companion = new dev.togo.rider.offlinemap.NewOrderAlert.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
