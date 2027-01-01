package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.UpdateCardContent;
import dev.togo.rider.offlinemap.UpdateCardView;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18443: نقل وحدة UpdateCardView كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: نفس الحقول وترتيب التهيئة ونفس اللمس والصوت والهزاز
 * وrender بنفس النصوص واللوجات. UpdateCardView في smali غلاف يرث
 * UpdateCardViewSource وبيحتفظ بالكونستركتور بنفس التوقيع؛ CanvasView
 * في UpdateCardCanvasSource وغلافها smali يرثها. access$placeButton
 * بنفس التوقيع (الباراميتر UpdateCardView).
 */
public class UpdateCardViewSource extends FrameLayout {
    private final View button;
    private final UpdateCardView.CanvasView canvas;
    private String lastState;
    private Function0 onAction;
    private Function0 onFallback;
    private final SoundPool sound;
    private int soundId;

    public UpdateCardViewSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UpdateCardView.CanvasView canvasView = new UpdateCardView.CanvasView(context);
        this.canvas = canvasView;
        View view = new View(context);
        this.button = view;
        SoundPool build = new SoundPool.Builder().setMaxStreams(1)
            .setAudioAttributes(new AudioAttributes.Builder().setUsage(1)
                .setContentType(4).build()).build();
        this.sound = build;
        this.lastState = "-";
        setId(R.id.rider_update_card);
        addView(canvasView, new FrameLayout.LayoutParams(-1, -1));
        view.setId(R.id.rider_update_button);
        view.setClickable(true);
        view.setVisibility(8);
        addView(view, new FrameLayout.LayoutParams(0, 0));
        this.soundId = build.load(context, R.raw.update_press, 1);
        setClickable(true);
        view.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return UpdateCardViewSource._init_$lambda$0(
                    (UpdateCardView) UpdateCardViewSource.this, view2, motionEvent);
            }
        });
        canvasView.setOnButtonRect(new Function1() {
            public Object invoke(Object rect) {
                Intrinsics.checkNotNullParameter(rect, "rect");
                UpdateCardViewSource.this.placeButton((RectF) rect);
                return Unit.INSTANCE;
            }
        });
        setVisibility(8);
    }

    public final Function0 getOnAction() {
        return this.onAction;
    }

    public final void setOnAction(Function0 function0) {
        this.onAction = function0;
    }

    public final Function0 getOnFallback() {
        return this.onFallback;
    }

    public final void setOnFallback(Function0 function0) {
        this.onFallback = function0;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RectF buttonBounds = this.canvas.buttonBoundsForTest();
        boolean inside = buttonBounds.width() > 0.0f
            && buttonBounds.height() > 0.0f
            && buttonBounds.contains(event.getX(), event.getY());
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            if (!inside) {
                return false;
            }
            this.canvas.press(true);
            playPress();
            playHaptic();
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 3) {
                return inside;
            }
            this.canvas.press(false);
            return true;
        }
        this.canvas.press(false);
        if (!inside) {
            return true;
        }
        Log.i("RiderUpdate", "update-card-onclick state=" + this.lastState
            + " actionSet=" + (this.onAction != null));
        Function0 function0 = this.onAction;
        if (function0 != null || (function0 = this.onFallback) != null) {
            function0.invoke();
        }
        return true;
    }

    public final RectF cardBoundsForTest() {
        return this.canvas.cardBoundsForTest();
    }

    public final RectF buttonBoundsForTest() {
        return this.canvas.buttonBoundsForTest();
    }

    public final String titleTextForTest() {
        return this.canvas.titleTextForTest();
    }

    public final String detailTextForTest() {
        return this.canvas.detailTextForTest();
    }

    public final RectF progressBarForTest() {
        return this.canvas.progressBarForTest();
    }

    public final Typeface digitsFaceForTest() {
        return this.canvas.digitsFaceForTest();
    }

    public final float detailTextSizeForTest() {
        return this.canvas.detailTextSizeForTest();
    }

    public static final boolean _init_$lambda$0(UpdateCardView this$0w,
            View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0w, "this$0");
        UpdateCardViewSource this$0 = this$0w;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this$0.canvas.press(true);
            this$0.playPress();
            this$0.playHaptic();
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 3) {
                return false;
            }
            this$0.canvas.press(false);
            return true;
        }
        this$0.canvas.press(false);
        Function0 function0;
        if (motionEvent.getX() < 0.0f || motionEvent.getY() < 0.0f
                || motionEvent.getX() > this$0.button.getWidth()
                || motionEvent.getY() > this$0.button.getHeight()
                || (function0 = this$0.onAction) == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    public static final void access$placeButton(UpdateCardView self, RectF rect) {
        ((UpdateCardViewSource) self).placeButton(rect);
    }

    private final void placeButton(RectF rect) {
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams,
            "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 =
            (FrameLayout.LayoutParams) layoutParams;
        boolean isEmpty = rect.isEmpty();
        layoutParams2.width = isEmpty ? 0 : (int) rect.width();
        layoutParams2.height = isEmpty ? 0 : (int) rect.height();
        layoutParams2.leftMargin = isEmpty ? 0 : (int) rect.left;
        layoutParams2.topMargin = isEmpty ? 0 : (int) rect.top;
        this.button.setLayoutParams(layoutParams2);
    }

    private final void playPress() {
        Object systemService = getContext().getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager
            ? (AudioManager) systemService : null;
        boolean enabled;
        try {
            enabled = Settings.System.getInt(
                getContext().getContentResolver(), "sound_effects_enabled", 1) != 0;
        } catch (Throwable th) {
            enabled = true;
        }
        if (!enabled) {
            Log.i("RiderUpdate",
                "update-button-sound skip reason=system-touch-sounds-off");
            return;
        }
        if (audioManager == null || audioManager.getStreamVolume(3) == 0) {
            Log.i("RiderUpdate", "update-button-sound skip reason=volume-0");
            return;
        }
        Log.i("RiderUpdate", "update-button-sound play id=" + this.soundId
            + " volume=" + audioManager.getStreamVolume(3));
        int i = this.soundId;
        if (i != 0) {
            this.sound.play(i, 0.9f, 0.9f, 1, 0, 1.0f);
        }
    }

    private final void playHaptic() {
        boolean enabled;
        try {
            enabled = Settings.System.getInt(
                getContext().getContentResolver(), "haptic_feedback_enabled", 1) != 0;
        } catch (Throwable th) {
            enabled = true;
        }
        if (!enabled) {
            Log.i("RiderUpdate",
                "update-button-haptic skip reason=system-haptics-off");
            return;
        }
        if (Build.VERSION.SDK_INT < 29) {
            Log.i("RiderUpdate", "update-button-haptic play api="
                + Build.VERSION.SDK_INT + " method=VIRTUAL_KEY done="
                + performHapticFeedback(1));
            return;
        }
        Vibrator vibrator = (Vibrator) getContext().getSystemService(Vibrator.class);
        if (vibrator == null || !vibrator.hasVibrator()) {
            Log.i("RiderUpdate", "update-button-haptic skip reason=no-vibrator");
        } else {
            vibrator.vibrate(VibrationEffect.createPredefined(0));
            Log.i("RiderUpdate", "update-button-haptic play api="
                + Build.VERSION.SDK_INT + " effect=EFFECT_CLICK");
        }
    }

    public final void render(UpdateCardContent next) {
        this.canvas.render(next);
        String str;
        if (next == null || next.getState() == null
                || (str = next.getState().name()) == null) {
            str = "-";
        }
        this.lastState = str;
        setVisibility(next == null ? 8 : 0);
        setContentDescription(next != null
            ? CollectionsKt.joinToString$default(
                CollectionsKt.listOfNotNull(new String[]{
                    next.getTitle(), next.getDetail(), next.getButton()}),
                "، ", null, null, 0, null, null, 62, null)
            : null);
        this.button.setContentDescription(next != null ? next.getButton() : null);
        this.button.setVisibility(
            (next != null ? next.getButton() : null) != null ? 0 : 8);
        requestLayout();
    }

    public final UpdateCardContent current() {
        return this.canvas.current();
    }
}
