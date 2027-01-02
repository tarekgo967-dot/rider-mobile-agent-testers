package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.io.InputStream;
import kotlin.jvm.functions.Function2;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class LoginPage extends FrameLayout {

    public static final int AUTH_BG = Color.rgb(15, 34, 56);
    public static final int INK = Color.rgb(17, 24, 39);
    public static final int BAD = Color.rgb(220, 38, 38);

    private final float density;
    private ImageView eye;
    private int insetBottom;
    private int insetTop;
    private Function2 onLogin;
    private ScrollView pageScroll;
    private EditText password;
    private EditText phone;
    private boolean revealed;

    public LoginPage(Context context) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        density = getResources().getDisplayMetrics().density;
        setBackgroundColor(AUTH_BG);
        setVisibility(8);
        setLayoutDirection(1);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            public WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                if (Build.VERSION.SDK_INT >= 30) {
                    Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars()
                            | WindowInsets.Type.displayCutout());
                    int imeBottom = insets.getInsets(WindowInsets.Type.ime()).bottom;
                    setInsets(bars.top, Math.max(bars.bottom, imeBottom));
                }
                return insets;
            }
        });
    }

    private int dp(int value) {
        return (int) (value * density);
    }

    private float dpf(float value) {
        return value * density;
    }

    private View field(String hint, boolean secret, boolean bad) {
        FrameLayout frame = new FrameLayout(getContext());
        EditText edit = new EditText(getContext());
        edit.setInputType(secret ? 129 : 3);
        edit.setTypeface(Typefaces.INSTANCE.regular());
        edit.setTextSize(14.0f);
        edit.setTextColor(INK);
        edit.setGravity(21);
        edit.setTextDirection(4);
        edit.setSingleLine(true);
        if (secret) {
            edit.setTransformationMethod(
                PasswordTransformationMethod.getInstance());
        }
        edit.setFilters(new InputFilter[0]);
        edit.setSaveEnabled(false);
        edit.setMinHeight(dp(53));
        edit.setPadding(dp(10), dp(6), secret ? dp(46) : dp(10), dp(6));
        GradientDrawable background = new GradientDrawable();
        background.setShape(0);
        background.setCornerRadius(dpf(8.0f));
        background.setColor(-1);
        background.setStroke(dp(1), bad ? BAD : -0x89898a);
        edit.setBackground(background);
        frame.addView(edit, new FrameLayout.LayoutParams(-1, -2));
        final TextView placeholder = txt(14.0f, -0x8a8a8b, hint, false);
        placeholder.setGravity(21);
        placeholder.setPadding(0, 0, dp(10), 0);
        placeholder.setClickable(false);
        FrameLayout.LayoutParams placeholderParams =
            new FrameLayout.LayoutParams(-1, -1);
        placeholderParams.setMarginEnd(secret ? dp(46) : 0);
        frame.addView(placeholder, placeholderParams);
        placeholder.setVisibility(edit.getText().length() == 0 ? 0 : 8);
        edit.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                placeholder.setVisibility(
                    s == null || s.length() == 0 ? 0 : 8);
            }

            public void beforeTextChanged(CharSequence a, int b, int c, int d) {
            }

            public void onTextChanged(CharSequence a, int b, int c, int d) {
            }
        });
        if (secret) {
            password = edit;
            final ImageView eyeView = new ImageView(getContext());
            eyeView.setImageResource(R.drawable.ic_eye);
            eyeView.setColorFilter(-0x9b8b75);
            eyeView.setPadding(dp(11), dp(11), dp(11), dp(11));
            eyeView.setContentDescription("إظهار كلمة المرور");
            eyeView.setClickable(true);
            eyeView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    revealed = !revealed;
                    int selection = Math.max(0, password.getSelectionStart());
                    password.setTransformationMethod(revealed ? null
                        : PasswordTransformationMethod.getInstance());
                    password.setTypeface(Typefaces.INSTANCE.regular());
                    password.setSelection(
                        Math.min(selection, password.getText().length()));
                    eyeView.setImageResource(
                        revealed ? R.drawable.ic_eye_off : R.drawable.ic_eye);
                    eyeView.setContentDescription(revealed
                        ? "إخفاء كلمة المرور" : "إظهار كلمة المرور");
                }
            });
            eye = eyeView;
            eyeView.setVisibility(8);
            FrameLayout.LayoutParams eyeParams =
                new FrameLayout.LayoutParams(dp(40), dp(40));
            eyeParams.gravity = 19;
            eyeParams.leftMargin = dp(4);
            frame.addView(eyeView, eyeParams);
        } else {
            phone = edit;
        }
        return frame;
    }

    private View logo() {
        ImageView image = new ImageView(getContext());
        Bitmap bitmap = null;
        try {
            InputStream input = image.getContext().getAssets()
                .open("startup-logo.png");
            try {
                bitmap = BitmapFactory.decodeStream(input);
            } finally {
                input.close();
            }
        } catch (Exception e) {
        }
        if (bitmap != null) {
            image.setImageBitmap(bitmap);
        } else {
            image.setBackgroundColor(0);
        }
        image.setAdjustViewBounds(true);
        image.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return image;
    }

    private LinearLayout.LayoutParams matchWrap(int top) {
        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(top);
        return params;
    }

    private void scrollToButton() {
        final ScrollView scroll = pageScroll;
        if (scroll == null) return;
        scroll.post(new Runnable() {
            public void run() {
                int to = Math.max(0,
                    scroll.getChildAt(0).getHeight() - scroll.getHeight());
                scroll.smoothScrollTo(0, to);
                int logged = Math.max(0,
                    scroll.getChildAt(0).getHeight() - scroll.getHeight());
                Log.i("RiderLogin", "login-scroll keyboard=open to=" + logged);
            }
        });
    }

    private TextView signInButton() {
        TextView button = txt(17.0f, -1, "دخول", true);
        button.setGravity(17);
        GradientDrawable background = new GradientDrawable();
        background.setShape(0);
        background.setCornerRadius(dpf(8.0f));
        background.setColor(-0xd95e5);
        button.setBackground(background);
        button.setMinHeight(dp(52));
        button.setClickable(true);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String secret = password.getText().toString();
                if (secret.length() == 0
                        || phone.getText().toString().trim().length() == 0) {
                    render("أدخل رقم الهاتف وكلمة المرور",
                        phone.getText().toString().trim(), "");
                    return;
                }
                if (onLogin != null) {
                    onLogin.invoke(phone.getText().toString().trim(), secret);
                }
            }
        });
        return button;
    }

    private TextView txt(float size, int color, String text, boolean bold) {
        TextView view = new TextView(getContext());
        view.setText(text);
        view.setTextSize(size);
        view.setTypeface(bold ? Typefaces.INSTANCE.bold()
            : Typefaces.INSTANCE.regular());
        view.setTextColor(color);
        view.setGravity(5);
        view.setIncludeFontPadding(false);
        return view;
    }

    public void clearPassword() {
        if (password != null) password.setText("");
    }

    public Function2 getOnLogin() {
        return onLogin;
    }

    public void open() {
        setVisibility(0);
    }

    public void render(String error, String identifier, String passwordSeed) {
        if (identifier == null) throw new NullPointerException("identifier");
        if (passwordSeed == null) {
            throw new NullPointerException("passwordSeed");
        }
        removeAllViews();
        LinearLayout column = new LinearLayout(getContext());
        column.setOrientation(1);
        column.setGravity(1);
        column.setPadding(dp(28), 0, dp(28), 0);
        LinearLayout.LayoutParams logoParams =
            new LinearLayout.LayoutParams(dp(230), dp(92));
        logoParams.bottomMargin = dp(0);
        logoParams.topMargin = dp(134);
        column.addView(logo(), logoParams);
        TextView subtitle = txt(16.0f, -0x554b3d,
            "سجّل دخولك وابدأ عملك.", false);
        subtitle.setGravity(17);
        column.addView(subtitle, matchWrap(0));
        View spacer = new View(getContext());
        column.addView(spacer, new LinearLayout.LayoutParams(1, dp(12)));
        LinearLayout.LayoutParams phoneParams = matchWrap(2);
        phoneParams.bottomMargin = dp(2);
        column.addView(field("رقم الهاتف", false, error != null), phoneParams);
        if (identifier.length() > 0) phone.setText(identifier);
        LinearLayout.LayoutParams passwordParams = matchWrap(2);
        passwordParams.bottomMargin = dp(2);
        column.addView(field("كلمة المرور", true, error != null),
            passwordParams);
        if (passwordSeed.length() > 0) password.setText(passwordSeed);
        column.addView(signInButton(), matchWrap(12));
        TextView errorLine = txt(14.0f, -0x35a5b,
            error == null ? "" : error, false);
        errorLine.setMinHeight(dp(24));
        column.addView(errorLine, matchWrap(8));
        column.addView(txt(14.0f, -0x554b3d,
            "الحساب تنشئه الإدارة. إذا نسيت كلمة المرور، تواصل مع الإدارة لتتحقق من هويتك وتستعيد حسابك. لا يوجد استرداد تلقائي من هنا.",
            false), matchWrap(10));
        ScrollView scroll = new ScrollView(getContext());
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setOverScrollMode(2);
        FrameLayout.LayoutParams columnParams =
            new FrameLayout.LayoutParams(-1, -2);
        columnParams.gravity = 16;
        scroll.addView(column, columnParams);
        pageScroll = scroll;
        addView(scroll, new FrameLayout.LayoutParams(-1, -1));
        phone.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            public void onFocusChange(View view, boolean hasFocus) {
                if (hasFocus) scrollToButton();
            }
        });
        password.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            public void onFocusChange(View view, boolean hasFocus) {
                if (hasFocus) scrollToButton();
            }
        });
    }

    public void setInsets(int topPx, int bottomPx) {
        if (topPx == insetTop && bottomPx == insetBottom) return;
        insetTop = topPx;
        insetBottom = bottomPx;
        setPadding(0, topPx, 0, bottomPx);
    }

    public void setOnLogin(Function2 onLogin) {
        this.onLogin = onLogin;
    }

    public void setRevealed(boolean revealed) {
        if (password == null) return;
        this.revealed = revealed;
        password.setTransformationMethod(revealed ? null
            : PasswordTransformationMethod.getInstance());
        password.setTypeface(Typefaces.INSTANCE.regular());
        if (eye != null) {
            eye.setImageResource(
                revealed ? R.drawable.ic_eye_off : R.drawable.ic_eye);
        }
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.LoginPage بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.LoginPage.Companion Companion = new dev.togo.rider.offlinemap.LoginPage.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static final int access$getAUTH_BG$cp() {
        int v0 = AUTH_BG;
        return v0;
    }
    public static final int access$getBAD$cp() {
        int v0 = BAD;
        return v0;
    }
    public static final int access$getINK$cp() {
        int v0 = INK;
        return v0;
    }
    public static void render$default(dev.togo.rider.offlinemap.LoginPage a0, java.lang.String a1, java.lang.String a2, java.lang.String a3, int a4, java.lang.Object a5) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.LoginPageDefault.render$default(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static final class Companion {

        private Companion() {
        }

        public final int getAUTH_BG() {
            return LoginPage.access$getAUTH_BG$cp();
        }

        public final int getBAD() {
            return LoginPage.access$getBAD$cp();
        }

        public final int getINK() {
            return LoginPage.access$getINK$cp();
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
