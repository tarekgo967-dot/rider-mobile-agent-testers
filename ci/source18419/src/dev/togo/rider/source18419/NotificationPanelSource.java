package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Dropdown;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.Nt498;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.Typefaces;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18460: نقل NotificationPanel (عنقود C6 الإشعارات، من الممنوعات
 * شكلًا وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا أي
 * تغيير. show/close/isPanelOpen/isOutsideCard تفويض حرفي لـNt498
 * (لا يُلمس) بنفس التوقيعات؛ header/row/empty/colour/glyph/
 * kindIcon/whenText كما هي رغم أن Nt498 يبني اللوحة بنفسه.
 * NotificationPanel في smali غلاف يرث هذا السورس؛ اللامبدتان
 * ExternalSynthetic و$1 اتحذفت وحلّت محلها مجهول Java.
 * jadx فكّ الكلاس (792 سطرًا) واتحقق ضد smali tree159؛ أُصلحت
 * عيوبه: switchات colour/glyph/kindIcon أُعيد بناؤها من dump
 * وsmali، وreadAllForShots$app_release باسمها الأصلي. سلوكات
 * أصلية/مرقّعة محفوظة حرفيًا: colour(kind) تُستدعى وتُرمى
 * نتيجتها واللون ثابت -7363656، ونقطة أخيرة isUnread تُستدعى
 * وتُرمى وvisibility دائمًا 4 وحجمها dp(0)، وglyph بلا مستدعٍ.
 */
public class NotificationPanelSource extends FrameLayout {
    private Function0 bellCentreX;
    private View caretView;
    private final float density;
    private final Dropdown dropdown;
    private final String logTag;
    private Function1 onAck;
    private Function1 onBellActive;
    private Function0 onClose;
    private Function1 onOpen;
    private Function0 onReadAll;
    private final TextView readAll;
    private TextView title;
    private int topInsetPx;

    public final void close() {
        Nt498.closePanel();
    }

    public final boolean isOutsideCard(float f, float f2) {
        return Nt498.outsideCard(f, f2);
    }

    public final boolean isPanelOpen() {
        return Nt498.isOpen();
    }

    public final void show(List items) {
        Nt498.showPanel((dev.togo.rider.offlinemap.NotificationPanel) this, items);
    }

    
    protected NotificationPanelSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.logTag = "RiderNotifyPanel";
        this.density = getResources().getDisplayMetrics().density;
        Dropdown dropdown = new Dropdown(context);
        dropdown.setCardPadding(8);
        dropdown.setRadiusDp(16);
        dropdown.setInsetDp(12);
        dropdown.setPointerKind(Dropdown.Pointer.DIAMOND);
        dropdown.setPointerColor(-1);
        dropdown.setStartScale(1.0f);
        dropdown.setDurationMs(180);
        dropdown.setCurve(new float[]{0.4f, 0.0f, 0.2f, 1.0f});
        dropdown.setTopGapDp(58);
        dropdown.setShowBorder(false);
        this.dropdown = dropdown;
        this.readAll = new TextView(context);
        setVisibility(8);
        dropdown.setOnDismiss(new Function0() {
            @Override
            public Object invoke() {
                Log.i(NotificationPanelSource.this.logTag,
                        "panel-close source=outside");
                NotificationPanelSource.this.close();
                return Unit.INSTANCE;
            }
        });
        addView(dropdown, new FrameLayout.LayoutParams(-1, -1));
        View view = new View(getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dp(3));
        view.setBackground(gradientDrawable);
        view.setRotation(45.0f);
        view.setVisibility(4);
        this.caretView = view;
        addView(view);
    }

    public final Function0 getOnClose() {
        return this.onClose;
    }

    public final void setOnClose(Function0 function0) {
        this.onClose = function0;
    }

    public final Function0 getOnReadAll() {
        return this.onReadAll;
    }

    public final void setOnReadAll(Function0 function0) {
        this.onReadAll = function0;
    }

    public final Function1 getOnOpen() {
        return this.onOpen;
    }

    public final void setOnOpen(Function1 function1) {
        this.onOpen = function1;
    }

    public final Function1 getOnAck() {
        return this.onAck;
    }

    public final void setOnAck(Function1 function1) {
        this.onAck = function1;
    }

    public final Function0 getBellCentreX() {
        return this.bellCentreX;
    }

    public final void setBellCentreX(Function0 function0) {
        this.bellCentreX = function0;
    }

    public final int getTopInsetPx() {
        return this.topInsetPx;
    }

    public final void setTopInsetPx(int i) {
        this.topInsetPx = i;
    }

    public final Function1 getOnBellActive() {
        return this.onBellActive;
    }

    public final void setOnBellActive(Function1 function1) {
        this.onBellActive = function1;
    }

    public static final String access$getLogTag$p(
            NotificationPanelSource self) {
        return self.logTag;
    }

    private final int dp(int value) {
        return (int) (value * this.density);
    }

    private final void sizeDp(TextView textView, float f) {
        textView.setTextSize(1, f);
    }

    public final int notchCentreForTest$app_release() {
        return this.dropdown.pointerCentreForTest$app_release();
    }

    public final String pointerDebugForShots$app_release() {
        return this.dropdown.pointerDebug$app_release();
    }

    public final TextView titleForShots$app_release() {
        TextView textView = this.title;
        Intrinsics.checkNotNull(textView);
        return textView;
    }

    /* renamed from: readAllForShots$app_release, reason: from getter */
    public final TextView readAllForShots$app_release() {
        return this.readAll;
    }

    public final View firstRowForShots$app_release() {
        View childAt = this.dropdown.getList().getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        return childAt;
    }

    private final void tightLines(TextView tv, float sizeDp) {
        Paint.FontMetrics fontMetrics = tv.getPaint().getFontMetrics();
        tv.setLineSpacing((tv.getPaint().getTextSize() * 1.15f) - ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading), 1.0f);
    }

    private final View header() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dp(16), dp(14), dp(16), dp(8));
        TextView textView = new TextView(getContext());
        textView.setText("الإشعارات");
        sizeDp(textView, 22.0f);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ProfilePage$Companion.getINK());
        tightLines(textView, 22.0f);
        this.title = textView;
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = this.readAll;
        textView2.setText("تحديد الكل كمقروء");
        sizeDp(textView2, 13.0f);
        textView2.setIncludeFontPadding(false);
        textView2.setTypeface(Typefaces.INSTANCE.bold());
        textView2.setTextColor(-15309516);
        textView2.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(-2294553);
        textView2.setBackground(gradientDrawable);
        textView2.setPadding(dp(12), 0, dp(12), 0);
        textView2.setMinHeight(dp(44));
        textView2.setMinimumHeight(0);
        tightLines(textView2, 13.0f);
        textView2.setClickable(true);
        textView2.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                NotificationPanelSource.header$lambda$5$lambda$4(NotificationPanelSource.this, view);
            }
        });
        TextView textView3 = this.readAll;
        ViewParent parent = textView3.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(textView3);
        }
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    
    public static final void header$lambda$5$lambda$4(NotificationPanelSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(this$0.logTag, "panel-read-all");
        Function0 function0 = this$0.onReadAll;
        if (function0 != null) {
            function0.invoke();
        }
    }

    
    
    
    
    
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int colour(String kind) {
        if ("postponed".equals(kind)) return -15829872;
        if ("admin_message".equals(kind)) return -12102295;
        if ("deduction".equals(kind)) return -1096636;
        if ("order_removed".equals(kind)) return -4046580;
        if ("cancelled".equals(kind)) return -4645860;
        if ("bonus".equals(kind)) return -890341;
        if ("late".equals(kind)) return -2525434;
        if ("reversal".equals(kind)) return -15293622;
        if ("complaint".equals(kind)) return -4645860;
        if ("order_assigned".equals(kind)) return -12102295;
        return -10193781;
    }

    
    
    
    
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final String glyph(String kind) {
        if ("postponed".equals(kind)) return "\u23f0";
        if ("admin_message".equals(kind)) return "\u2709";
        if ("deduction".equals(kind)) return "\u2212";
        if ("bonus".equals(kind)) return "\u2605";
        if ("late".equals(kind)) return "\u23f1";
        if ("reversal".equals(kind)) return "\u21ba";
        if ("complaint".equals(kind)) return "!";
        if ("order_assigned".equals(kind)) return "\u2709";
        return "\u2022";
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int kindIcon(String kind) {
        if ("postponed".equals(kind)) return R.drawable.ic_notif_clock;
        if ("admin_message".equals(kind)) return R.drawable.ic_nav_speaker;
        if ("deduction".equals(kind)) return R.drawable.ic_notif_minus;
        if ("order_removed".equals(kind)) return R.drawable.ic_notif_minus;
        if ("cancelled".equals(kind)) return R.drawable.ic_notif_minus;
        if ("bonus".equals(kind)) return R.drawable.ic_notif_plus;
        if ("late".equals(kind)) return R.drawable.ic_notif_clock;
        if ("reversal".equals(kind)) return R.drawable.ic_notif_plus;
        if ("order_updated".equals(kind)) return R.drawable.ic_notif_edit;
        if ("modified".equals(kind)) return R.drawable.ic_notif_edit;
        if ("complaint".equals(kind)) return R.drawable.ic_notif_minus;
        if ("order_assigned".equals(kind)) return R.drawable.ic_orders;
        return R.drawable.ic_bell;
    }

    public final void settleForShots$app_release() {
        this.dropdown.settleForShots$app_release();
    }

    private final View empty(String text) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        sizeDp(textView, 14.0f);
        textView.setTextColor(ProfilePage$Companion.getMUTED());
        textView.setGravity(17);
        textView.setPadding(dp(12), dp(24), dp(12), dp(24));
        return textView;
    }

    private final String whenText(String iso) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date parse = simpleDateFormat.parse(StringsKt.take(iso, 19));
            if (parse == null) {
                return "";
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("h:mm a", Locale.US);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
            String format = simpleDateFormat2.format(parse);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return StringsKt.replace$default(StringsKt.replace$default(format, "AM", "ص", false, 4, (Object) null), "PM", "م", false, 4, (Object) null);
        } catch (Exception unused) {
            return "";
        }
    }

    private final boolean isUnread(NotificationCenter.Item item) {
        return item.getReadAt() == null;
    }

    private final View row(final NotificationCenter.Item item) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(18));
        gradientDrawable.setColor(!isUnread(item) ? -1 : -2067);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(12), dp(12), dp(12), dp(12));
        linearLayout.setAlpha(!isUnread(item) ? 0.6f : 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(8);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                NotificationPanelSource.row$lambda$25$lambda$12(NotificationPanelSource.this, item, view);
            }
        });
        FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        colour(item.getKind());
        gradientDrawable2.setColor(-7363656);
        frameLayout.setBackground(gradientDrawable2);
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setImageResource(kindIcon(item.getKind()));
        imageView.setColorFilter(-1);
        imageView.setPadding(dp(10), dp(10), dp(10), dp(10));
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(dp(38), dp(38)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(38), dp(38));
        layoutParams2.setMarginEnd(dp(12));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(frameLayout, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setOrientation(1);
        LinearLayout linearLayout3 = new LinearLayout(linearLayout2.getContext());
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutDirection(1);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(linearLayout3.getContext());
        textView.setText(item.getTitle());
        sizeDp(textView, 14.0f);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        tightLines(textView, 14.0f);
        Log.i("RiderNotifyRow", "title lineH=" + textView.getLineHeight() + " minH=" + textView.getMinHeight() + " padT=" + textView.getPaddingTop() + " padB=" + textView.getPaddingBottom() + " sz=" + textView.getTextSize());
        textView.setTextColor(ProfilePage$Companion.getINK());
        textView.setMaxLines(2);
        textView.setEllipsize(null);
        linearLayout3.addView(textView, new LinearLayout.LayoutParams(-2, -2, 0.0f));
        if (isUnread(item)) {
            View view = new View(linearLayout3.getContext());
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(1);
            gradientDrawable3.setColor(-429290);
            view.setBackground(gradientDrawable3);
            int dp = dp(8);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp, dp);
            layoutParams3.setMarginStart(dp(6));
            linearLayout3.addView(view, layoutParams3);
        }
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        if (!StringsKt.isBlank(item.getBody())) {
            TextView textView2 = new TextView(linearLayout2.getContext());
            textView2.setText(item.getBody());
            sizeDp(textView2, 12.0f);
            textView2.setIncludeFontPadding(false);
            textView2.setTextColor(-11840157);
            textView2.setMaxLines(2);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setTextDirection(1);
            textView2.setPadding(0, dp(2), 0, 0);
            linearLayout2.addView(textView2);
        }
        String whenText = whenText(item.getCreatedAt());
        if (!StringsKt.isBlank(whenText)) {
            TextView textView3 = new TextView(linearLayout2.getContext());
            textView3.setText(whenText);
            sizeDp(textView3, 11.0f);
            textView3.setIncludeFontPadding(false);
            textView3.setTextColor(-11840157);
            textView3.setPadding(0, dp(2), 0, 0);
            linearLayout2.addView(textView3);
        }
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams4.setMarginEnd(dp(12));
        Unit unit2 = Unit.INSTANCE;
        linearLayout.addView(linearLayout2, layoutParams4);
        View view2 = new View(linearLayout.getContext());
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(-429290);
        view2.setBackground(gradientDrawable4);
        isUnread(item);
        view2.setVisibility(4);
        linearLayout.addView(view2, new LinearLayout.LayoutParams(dp(0), dp(0)));
        return linearLayout;
    }

    
    public static final void row$lambda$25$lambda$12(NotificationPanelSource this$0, NotificationCenter.Item item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        Log.i(this$0.logTag, "panel-row id=" + item.getId() + " kind=" + item.getKind());
        Function1 function1 = this$0.onOpen;
        if (function1 != null) {
            function1.invoke(item.getId());
        }
    }
}
