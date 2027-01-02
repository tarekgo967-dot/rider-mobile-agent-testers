package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.SupportSheet$Confirm118Action;
import dev.togo.rider.offlinemap.SupportSheet$showReason$send$1;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Dropdown;
import dev.togo.rider.offlinemap.Home103;
import dev.togo.rider.offlinemap.Safe114;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.SupportSheet$Confirm118Action;
import dev.togo.rider.offlinemap.SupportSheet$showReason$send$1;
import dev.togo.rider.offlinemap.Typefaces;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18458: نقل SupportSheet (عنقود C4، بطاقة/شيت الدعم) من smali
 * إلى سورس Java مترجم، نقل حرفي بلا أي تغيير شكل أو أداء أو
 * نص: نفس الثوابت والمقاسات والألوان والنصوص واللوجات وفروع
 * الاختيارات/إنستاباي/السبب/التأكيد/الرجوع. SupportSheet في
 * smali غلاف يرث هذا السورس ويحتفظ بـCompanion وclinit
 * والكونستركتور؛ لامبدات showChoices/showInstapay/showReason$2
 * والمراقب showReason$1 وExternalSyntheticLambda0 اتحذفت وحلّت
 * محلها لامبدا/مجهول Java بنفس السلوك، وConfirm118Action
 * وshowReason$send$1 غلافا smali يرثان سورسهما (invoke()V في
 * الغلاف يفوّض لجسم invoke()Object في السورس). filled في زر
 * إرسال السبب true دائمًا كما في smali (v2=1 من فرع العهدة
 * ومن سجلّ الستروك في فرع other). jadx فكّ الكلاس بنجاح
 * واتحقق ضد smali tree157 سطرًا بسطر.
 */
public class SupportSheetSource extends FrameLayout {
    private static final String TAG = "RiderSupport";
    private final int INK;
    private final int LINE;
    private final int MUT;
    private final int OK;
    private final int PRI;
    private final LinearLayout body;
    private final float density;
    private Function3 onClaim;
    private Function0 onClose;
    private Function1 onInstapayChannel;
    private String orderId;
    public CheckBox decideCustody115;
    public EditText decideDate115;
    public String orderDetails118;
    public LinearLayout confirmView118;
    public String confirmTitle118;
    private final LinearLayout panel;
    private final TextView title;

    public SupportSheetSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.INK = -15656921;
        this.MUT = -10193781;
        this.PRI = -890341;
        this.OK = -15368131;
        this.LINE = -1709585;
        LinearLayout panelLayout = new LinearLayout(context);
        panelLayout.setOrientation(1);
        panelLayout.setLayoutDirection(1);
        panelLayout.setPadding(dp(18), dp(16), dp(18), dp(16));
        GradientDrawable panelBg = new GradientDrawable();
        panelBg.setCornerRadius(dp(16));
        panelBg.setColor(-1);
        panelLayout.setBackground(panelBg);
        panelLayout.setElevation(dp(24));
        this.panel = panelLayout;
        TextView titleView = new TextView(context);
        titleView.setText("الدعم");
        titleView.setTextSize(20.0f);
        titleView.setTypeface(Typefaces.INSTANCE.bold());
        titleView.setTextColor(this.INK);
        this.title = titleView;
        LinearLayout bodyLayout = new LinearLayout(context);
        bodyLayout.setOrientation(1);
        bodyLayout.setLayoutDirection(1);
        this.body = bodyLayout;
        setVisibility(8);
        setBackgroundColor(1711276032);
        FrameLayout.LayoutParams params =
                new FrameLayout.LayoutParams(-1, -2);
        params.gravity = 17;
        params.setMarginStart(dp(20));
        params.setMarginEnd(dp(20));
        Unit unit = Unit.INSTANCE;
        addView(panelLayout, params);
        panelLayout.addView(titleView);
        panelLayout.addView(bodyLayout);
        Safe114.attach(this);
    }

    private final int dp(int v) {
        return (int) (v * this.density);
    }

    public final Function3 getOnClaim() {
        return this.onClaim;
    }

    public final void setOnClaim(Function3 function3) {
        this.onClaim = function3;
    }

    public final Function0 getOnClose() {
        return this.onClose;
    }

    public final void setOnClose(Function0 function0) {
        this.onClose = function0;
    }

    public final Function1 getOnInstapayChannel() {
        return this.onInstapayChannel;
    }

    public final void setOnInstapayChannel(Function1 function1) {
        this.onInstapayChannel = function1;
    }

    public final void open(String orderId) {
        if (orderId == null || StringsKt.isBlank(orderId)) {
            Log.i(TAG, "support-sheet refused reason=no-next-order");
            return;
        }
        this.orderId = orderId;
        showChoices();
        setVisibility(0);
        Log.i(TAG, "support-sheet open order=" + orderId);
    }

    public final boolean isOpen() {
        return getVisibility() == 0;
    }

    public final void close() {
        setVisibility(8);
        Function0 function0 = this.onClose;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setOrderDetails118(String str) {
        this.orderDetails118 = str;
    }

    public final void hideDecideConfirm118() {
        LinearLayout linearLayout = this.confirmView118;
        if (linearLayout != null) {
            this.panel.removeView(linearLayout);
            this.confirmView118 = null;
            this.body.setVisibility(0);
            String str = this.confirmTitle118;
            if (str != null) {
                this.title.setText(str);
            }
        }
    }

    public final void showDecideConfirm118(
            SupportSheet$showReason$send$1 send, String kind,
            String reason, String date) {
        hideDecideConfirm118();
        CharSequence text = this.title.getText();
        if (text != null) {
            this.confirmTitle118 = text.toString();
        }
        this.title.setText("تأكيد قرارك");
        this.body.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        this.confirmView118 = linearLayout;
        StringBuilder append = new StringBuilder()
                .append(kind.equals("postpone")
                        ? "القرار: تأجيل الطلب" : "القرار: إلغاء الطلب")
                .append("\n");
        String clean = FoldedCardRules.clean(this.orderDetails118);
        StringBuilder append2 = (clean.length() != 0
                ? append.append(clean)
                : append.append("رقم الأوردر: ").append(this.orderId))
                .append("\nالسبب: ").append(reason);
        if (date != null && date.length() != 0) {
            append2 = append2.append("\nتاريخ التأجيل: ").append(date);
        }
        linearLayout.addView(line(append2.append("\n")
                .append(DecideRules.CONFIRM_FOOTER).toString(),
                15.0f, this.INK));
        linearLayout.addView(button("تأكيد القرار", this.OK, true,
                new SupportSheet$Confirm118Action(
                        (SupportSheet) this, send, 1)));
        linearLayout.addView(button("رجوع", this.PRI, false,
                new SupportSheet$Confirm118Action(
                        (SupportSheet) this, send, 0)));
        this.panel.addView(linearLayout);
        Log.i(TAG, "decide-confirm118 custom-card shown");
    }

    public final boolean handleBack103() {
        if (!isOpen()) {
            return false;
        }
        if (this.confirmView118 != null) {
            hideDecideConfirm118();
            return true;
        }
        CharSequence text = this.title.getText();
        if (text == null || "الدعم".equals(text.toString())) {
            close();
            Log.i(TAG, "support-close source=android-back");
            return true;
        }
        showChoices();
        Log.i(TAG, "support-back source=android-back to=choices");
        return true;
    }

    public final boolean panelContains(float f, float f2) {
        return Dropdown.viewContains(this.panel, f, f2);
    }

    public final void showHandle(String handle) {
        if (getVisibility() != 0) {
            return;
        }
        Home103.show((SupportSheet) this, this.body, handle);
    }

    private final void clearBody() {
        hideDecideConfirm118();
        if (this.panel.getChildAt(0) instanceof ImageView) {
            this.panel.removeView(this.panel.getChildAt(0));
        }
        this.body.removeAllViews();
        this.title.setText("الدعم");
        this.title.setGravity(8388611);
        this.title.setVisibility(0);
    }

    private final TextView line(String text, float size, int colour) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextSize(size);
        textView.setTextColor(colour);
        textView.setPadding(0, dp(6), 0, 0);
        return textView;
    }

    static TextView line$default(SupportSheet sheet, String text,
            float size, int colour, int mask, Object marker) {
        if ((mask & 2) != 0) {
            size = 13.0f;
        }
        if ((mask & 4) != 0) {
            colour = ((SupportSheetSource) sheet).MUT;
        }
        return ((SupportSheetSource) sheet).line(text, size, colour);
    }

    private final TextView button(String label, int colour,
            boolean filled, final Function0 onClick) {
        TextView textView = new TextView(getContext());
        textView.setText(label);
        textView.setTextSize(16.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setGravity(17);
        textView.setTextColor(filled ? -1 : this.INK);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(12));
        int lineColour = this.LINE;
        if (!filled) {
            colour = -1;
        }
        bg.setColor(colour);
        if (!filled) {
            bg.setStroke(dp(1), lineColour);
        }
        textView.setBackground(bg);
        textView.setMinHeight(dp(50));
        textView.setGravity(17);
        textView.setClickable(true);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                button$lambda$9$lambda$7(onClick, view);
            }
        });
        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(8);
        textView.setLayoutParams(params);
        return textView;
    }

    private static final void button$lambda$9$lambda$7(
            Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public static final void $r8$lambda$Pkrjt6QwEci9RcWuscg7qWaCltA(
            Function0 onClick, View view) {
        button$lambda$9$lambda$7(onClick, view);
    }

    public static final String access$getOrderId$p(SupportSheet sheet) {
        return ((SupportSheetSource) sheet).orderId;
    }

    public static final void access$showChoices(SupportSheet sheet) {
        ((SupportSheetSource) sheet).showChoices();
    }

    public static final void access$showInstapay(SupportSheet sheet) {
        ((SupportSheetSource) sheet).showInstapay();
    }

    public static final void access$showReason(SupportSheet sheet,
            String kind, String label) {
        ((SupportSheetSource) sheet).showReason(kind, label);
    }

    private final void showChoices() {
        clearBody();
        this.body.addView(line$default((SupportSheet) this,
                "اختر نوع الطلب. الإدارة تراجع كل طلب.",
                13.0f, 0, 4, null));
        this.body.addView(button("دفع بتحويل إنستاباي", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        showInstapay();
                        return Unit.INSTANCE;
                    }
                }));
        this.body.addView(button("تأجيل الطلب", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        showReason("postpone", "تأجيل الطلب");
                        return Unit.INSTANCE;
                    }
                }));
        this.body.addView(button("إلغاء الطلب", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        showReason("cancel", "إلغاء الطلب");
                        return Unit.INSTANCE;
                    }
                }));
        this.body.addView(button("مشكلة أخرى", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        showReason("other", "مشكلة أخرى");
                        return Unit.INSTANCE;
                    }
                }));
        this.body.addView(button("رجوع", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        close();
                        return Unit.INSTANCE;
                    }
                }));
    }

    private final void showInstapay() {
        clearBody();
        this.title.setText("دفع بتحويل إنستاباي");
        this.title.setGravity(17);
        ImageView imageView = new ImageView(getContext());
        imageView.setContentDescription("instapay");
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        try {
            InputStream open =
                    getContext().getAssets().open("instapay-logo.png");
            imageView.setImageBitmap(BitmapFactory.decodeStream(open));
            open.close();
        } catch (Throwable unused) {
        }
        this.panel.addView(imageView, 0,
                new LinearLayout.LayoutParams(-1, dp(96)));
        String str = this.orderId;
        if (str == null) {
            return;
        }
        this.body.addView(line$default((SupportSheet) this,
                "جارٍ تحميل حساب إنستاباي…", 13.0f, 0, 4, null));
        Function1 function1 = this.onInstapayChannel;
        if (function1 != null) {
            function1.invoke(str);
        }
        TextView back = button("رجوع", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        showChoices();
                        return Unit.INSTANCE;
                    }
                });
        back.setBackgroundColor(0);
        back.setTextColor(this.MUT);
        back.setMinHeight(dp(40));
        this.body.addView(back);
    }

    private final void showReason(String kind, String label) {
        clearBody();
        this.title.setText(label);
        this.body.addView(line$default((SupportSheet) this,
                kind.equals("other")
                        ? "اكتب سبب الطلب. لا يقل عن خمسة أحرف."
                        : "اكتب سبب القرار. لا يقل عن خمسة أحرف.",
                13.0f, 0, 4, null));
        EditText editText = new EditText(getContext());
        editText.setHint("السبب");
        editText.setTextSize(15.0f);
        editText.setMinLines(3);
        editText.setTextColor(this.INK);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(12));
        bg.setColor(-526086);
        bg.setStroke(dp(1), this.LINE);
        editText.setBackground(bg);
        editText.setPadding(dp(12), dp(10), dp(12), dp(10));
        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(10);
        editText.setLayoutParams(params);
        this.body.addView(editText);
        this.decideCustody115 = null;
        this.decideDate115 = null;
        if (!kind.equals("other")) {
            CheckBox checkBox = new CheckBox(getContext());
            checkBox.setText(DecideRules.CUSTODY_TEXT);
            checkBox.setTextSize(14.0f);
            checkBox.setTextColor(this.INK);
            LinearLayout.LayoutParams custodyParams =
                    new LinearLayout.LayoutParams(-1, -2);
            custodyParams.topMargin = dp(10);
            checkBox.setLayoutParams(custodyParams);
            this.decideCustody115 = checkBox;
            this.body.addView(checkBox);
            if (kind.equals("postpone")) {
                EditText dateText = new EditText(getContext());
                dateText.setHint("اليوم إن كان محددًا (سنة-شهر-يوم)");
                dateText.setSingleLine(true);
                dateText.setTextSize(15.0f);
                dateText.setTextColor(this.INK);
                LinearLayout.LayoutParams dateParams =
                        new LinearLayout.LayoutParams(-1, -2);
                dateParams.topMargin = dp(10);
                dateText.setLayoutParams(dateParams);
                this.decideDate115 = dateText;
                this.body.addView(dateText);
            }
            this.body.addView(line$default((SupportSheet) this,
                    "لا يصرف هذا الإجراء أجرًا ولا يسجل استلام مخزن. "
                            + "النقدية والأجر المعترف بهما يظهران من السجل.",
                    13.0f, 0, 4, null));
        }
        final TextView sendButton = button(
                kind.equals("other")
                        ? "إرسال إلى الدعم" : "مراجعة وتأكيد القرار",
                this.OK, true,
                new SupportSheet$showReason$send$1(
                        editText, (SupportSheet) this, kind));
        sendButton.setEnabled(false);
        sendButton.setAlpha(0.45f);
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int a,
                    int b, int c) {
            }

            @Override
            public void onTextChanged(CharSequence s, int a,
                    int b, int c) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                boolean reasonValid = s != null
                        && SupportInstapayRules.reasonValid(s.toString());
                sendButton.setEnabled(reasonValid);
                sendButton.setAlpha(reasonValid ? 1.0f : 0.45f);
            }
        });
        this.body.addView(sendButton);
        this.body.addView(button("رجوع", this.PRI, false,
                new Function0() {
                    @Override
                    public Object invoke() {
                        showChoices();
                        return Unit.INSTANCE;
                    }
                }));
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.SupportSheet بنفس الترتيب
    public static dev.togo.rider.offlinemap.SupportSheet.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.SupportSheet.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
