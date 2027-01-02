package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.CompletedGlyph;
import dev.togo.rider.offlinemap.Dropdown;
import dev.togo.rider.offlinemap.MenuHeader;
import dev.togo.rider.offlinemap.MenuPage;
import dev.togo.rider.offlinemap.MenuStats;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RatingTint;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.SeparatorStyle;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MenuDrawer extends FrameLayout {

    public static final int AVATAR = 46;
    public static final int CARD_H = 40;
    public static final int PAD_BOTTOM = 20;
    public static final int PAD_H = 16;
    public static final int PAD_TOP = 24;
    public static final int PANEL_MAX = 320;
    public static final float PANEL_VW = 0.8f;
    public static final int ROW_H = 46;
    public static final int ROW_ICON = 38;
    private final LinearLayout content;
    private MenuPage current;
    private final float density;
    private MenuHeader header;
    private boolean isOpen;
    private Function0 onBadgeClick;
    private Function0 onHeaderClick;
    private Function0 onLogout;
    private Function1 onPage;
    private final LinearLayout panel;
    private final HashMap<MenuPage, View> rows;
    private final View scrim;
    private final ScrollView scroller;
    private SeparatorStyle separator;
    private MenuStats stats;

    private static final int SCRIM = -1442115040;
    private static final int AVATAR_BG = Color.rgb(255, 107, 18);
    private static final int NAME_INK = Color.rgb(17, 24, 39);
    private static final int MUTED = Color.rgb(100, 116, 139);
    private static final int SECTION = Color.rgb(123, 135, 150);
    private static final int CARD_BG = Color.rgb(255, 245, 235);
    private static final int CARD_INK = Color.rgb(18, 38, 60);
    private static final int CARD_TEXT = Color.rgb(92, 68, 0);
    private static final int CARD_ICON = Color.rgb(238, 120, 23);
    private static final int CARD_MUTED = Color.rgb(104, 117, 135);
    private static final int ROW_INK = Color.rgb(17, 24, 39);
    private static final int IC_BG = Color.rgb(242, 245, 248);
    private static final int IC_INK = Color.rgb(53, 64, 82);
    private static final int ON_BG = Color.rgb(255, 240, 229);
    private static final int ON_INK = Color.rgb(185, 83, 18);
    private static final int ON_IC_BG = Color.rgb(255, 224, 199);
    private static final int ON_IC_INK = Color.rgb(192, 91, 23);
    private static final int OUT_INK = Color.rgb(220, 38, 38);
    private static final int RATIO_BG = Color.rgb(236, 243, 253);
    private static final int SOON = Color.rgb(176, 184, 197);
    private static final int ORANGE = Color.rgb(242, 106, 27);
    private static final int BADGE = Color.rgb(220, 38, 38);

    public final void badgeClick() {
        Function0 function0 = this.onBadgeClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean panelContains(float f, float f2) {
        return Dropdown.viewContains(this.panel, f, f2);
    }

    public final void setOnBadgeClick(Function0 function0) {
        this.onBadgeClick = function0;
    }

    
    public MenuDrawer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rows = new HashMap<>();
        this.density = getResources().getDisplayMetrics().density;
        View view = new View(context);
        view.setBackgroundColor(SCRIM);
        this.scrim = view;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.panel = linearLayout;
        ScrollView scrollView = new ScrollView(context);
        this.scroller = scrollView;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        this.content = linearLayout2;
        this.stats = new MenuStats(null, null, null, 7, null);
        this.separator = SeparatorStyle.SOLID;
        setVisibility(8);
        setWillNotDraw(false);
        setLayoutDirection(1);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        view.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view2) {
                MenuDrawer._init_$lambda$3(MenuDrawer.this, view2);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 5;
        Unit unit = Unit.INSTANCE;
        addView(linearLayout, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadii(new float[]{dpf(25.0f), dpf(25.0f), 0.0f, 0.0f, 0.0f, 0.0f, dpf(25.0f), dpf(25.0f)});
        linearLayout.setBackground(gradientDrawable);
        scrollView.setFillViewport(true);
        scrollView.setClipToPadding(false);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, -1));
        scrollView.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { 
            @Override
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                WindowInsets _init_$lambda$6;
                _init_$lambda$6 = MenuDrawer._init_$lambda$6(MenuDrawer.this, view2, windowInsets);
                return _init_$lambda$6;
            }
        });
        build();
    }

    private final int dp(int value) {
        return (int) (value * this.density);
    }

    private final float dpf(float value) {
        return value * this.density;
    }

    public final Function1 getOnPage() {
        return this.onPage;
    }

    public final void setOnPage(Function1 function1) {
        this.onPage = function1;
    }

    public final Function0 getOnHeaderClick() {
        return this.onHeaderClick;
    }

    public final void setOnHeaderClick(Function0 function0) {
        this.onHeaderClick = function0;
    }

    public final Function0 getOnLogout() {
        return this.onLogout;
    }

    public final void setOnLogout(Function0 function0) {
        this.onLogout = function0;
    }

    
    public static final void _init_$lambda$3(MenuDrawer this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.close();
    }

    
    public static final WindowInsets _init_$lambda$6(MenuDrawer this$0, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            this$0.content.setPadding(this$0.dp(16), this$0.dp(24) + insets2.top, this$0.dp(16), this$0.dp(20) + insets2.bottom);
        }
        return insets;
    }

    public static /* synthetic */ void render$default(MenuDrawer menuDrawer, MenuHeader menuHeader, MenuStats menuStats, MenuPage menuPage, int i, Object obj) {
        if ((i & 4) != 0) {
            menuPage = null;
        }
        menuDrawer.render(menuHeader, menuStats, menuPage);
    }

    public final void render(MenuHeader header, MenuStats stats, MenuPage current) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.header = header;
        this.stats = stats;
        this.current = current;
        build();
    }

    public final void setSeparator(SeparatorStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.separator = style;
        build();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int min = Math.min((int) (View.MeasureSpec.getSize(widthMeasureSpec) * 0.8f), dp(320));
        ViewGroup.LayoutParams layoutParams = this.panel.getLayoutParams();
        if (layoutParams != null && layoutParams.width != min) {
            layoutParams.width = min;
            this.panel.setLayoutParams(layoutParams);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final Rect rowBounds(MenuPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        View view = this.rows.get(page);
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
    }

    
    private final void build() {
        this.content.removeAllViews();
        LinearLayout linearLayout = this.content;
        int dp = dp(16);
        int dp2 = dp(24);
        int dp3 = dp(16);
        int dp4 = dp(20);
        int paddingTop = linearLayout.getPaddingTop();
        if (paddingTop > dp2) {
            dp2 = paddingTop;
        }
        int paddingBottom = linearLayout.getPaddingBottom();
        if (paddingBottom > dp4) {
            dp4 = paddingBottom;
        }
        linearLayout.setPadding(dp, dp2, dp3, dp4);
        this.content.addView(header(), new LinearLayout.LayoutParams(-1, -2));
        /* 18461 حرفي من smali المرقّع: goto بعد header يتخطى بطاقتي
         * العداد (successTotal/successMonth وremainingOrders عبر
         * counterCard بنصوصها «طلب ناجح/طلب ناجح/هذا الشهر» و«طلب متبقٍ/
         * طلبات متبقية») فلا تظهران؛ counterCard باقية كما هي بلا
         * مستدعٍ حي. عيب أصلي/مرقّع محفوظ وقراره لطارق. */
        this.content.addView(divider());
        this.content.addView(section("\u0627\u0644\u062a\u0646\u0642\u0644"));
        for (final MenuPage menuPage : (java.util.List<MenuPage>) (java.util.List) CollectionsKt.listOf((Object[]) new MenuPage[]{MenuPage.ORDERS, MenuPage.WALLET, MenuPage.ACCOUNT, MenuPage.PROFILE, MenuPage.SUPPORT, MenuPage.SETTINGS})) {
            View row$default = row$default(this, menuPage.getLabel(), menuPage.getIcon(), menuPage == this.current, false, new Function0() {
                @Override
                public Object invoke() {
                    Function1 onPage = MenuDrawer.this.getOnPage();
                    if (onPage != null) {
                        onPage.invoke(menuPage);
                    }
                    MenuDrawer.this.close();
                    return Unit.INSTANCE;
                }
            }, 8, null);
            this.rows.put(menuPage, row$default);
            this.content.addView(row$default);
        }
        LinearLayout linearLayout2 = this.content;
        View section = section("\u0627\u0644\u0645\u0632\u064a\u062f");
        ((LinearLayout.LayoutParams) section.getLayoutParams()).topMargin = dp(8);
        linearLayout2.addView(section);
        /* حرفي: صف SETTINGS هنا يُبنى ويُرمى بلا addView وبلا rows
         * (الإعدادات ظاهرة أصلًا في قائمة التنقل أعلاه). */
        row$default(this, MenuPage.SETTINGS.getLabel(), MenuPage.SETTINGS.getIcon(), this.current == MenuPage.SETTINGS, false, new Function0() {
            @Override
            public Object invoke() {
                Function1 onPage = MenuDrawer.this.getOnPage();
                if (onPage != null) {
                    onPage.invoke(MenuPage.SETTINGS);
                }
                MenuDrawer.this.close();
                return Unit.INSTANCE;
            }
        }, 8, null);
        for (final MenuPage menuPage2 : (java.util.List<MenuPage>) (java.util.List) CollectionsKt.listOf((Object[]) new MenuPage[]{MenuPage.DESTINATION, MenuPage.ABOUT})) {
            View row$default2 = row$default(this, menuPage2.getLabel(), menuPage2.getIcon(), menuPage2 == this.current, false, new Function0() {
                @Override
                public Object invoke() {
                    Function1 onPage = MenuDrawer.this.getOnPage();
                    if (onPage != null) {
                        onPage.invoke(menuPage2);
                    }
                    MenuDrawer.this.close();
                    return Unit.INSTANCE;
                }
            }, 8, null);
            this.rows.put(menuPage2, row$default2);
            this.content.addView(row$default2);
        }
        LinearLayout linearLayout4 = this.content;
        View row = row("\u062a\u0633\u062c\u064a\u0644 \u0627\u0644\u062e\u0631\u0648\u062c", R.drawable.ic_mi_logout, false, true, new Function0() {
            @Override
            public Object invoke() {
                MenuDrawer.this.close();
                Function0 onLogout = MenuDrawer.this.getOnLogout();
                if (onLogout != null) {
                    onLogout.invoke();
                }
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(46));
        layoutParams.topMargin = dp(10);
        linearLayout4.addView(row, layoutParams);
    }

    
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final View header() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setPadding(0, dp(6), 0, 0);
        frameLayout.setClickable(true);
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                header$lambda$12(MenuDrawer.this, view);
            }
        });
        String name = this.header != null ? this.header.getName() : null;
        if (name == null) {
            name = "";
        }
        String initial = RiderName.INSTANCE.initial(name);
        View avatar;
        if (initial.length() == 0) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.ic_person);
            imageView.setColorFilter(-1);
            imageView.setPadding(dp(13), dp(13), dp(13), dp(13));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(AVATAR_BG);
            imageView.setBackground(gradientDrawable);
            avatar = imageView;
        } else {
            TextView textView = new TextView(getContext());
            textView.setText(initial);
            textView.setTextSize(20.0f);
            textView.setTypeface(Typefaces.INSTANCE.bold());
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(AVATAR_BG);
            textView.setBackground(gradientDrawable2);
            avatar = textView;
        }
        FrameLayout.LayoutParams avatarParams =
                new FrameLayout.LayoutParams(dp(46), dp(46));
        avatarParams.gravity = 53;
        frameLayout.addView(avatar, avatarParams);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(5);
        TextView nameView = new TextView(getContext());
        nameView.setText(name);
        nameView.setTextSize(16.0f);
        nameView.setTypeface(Typefaces.INSTANCE.bold());
        nameView.setTextColor(NAME_INK);
        nameView.setGravity(5);
        nameView.setMaxLines(2);
        nameView.setIncludeFontPadding(false);
        linearLayout.addView(nameView,
                new LinearLayout.LayoutParams(-1, -2));
        Integer ratio = this.header != null ? this.header.getRatio() : null;
        Integer completed = this.header != null
                ? this.header.getCompletedOrders() : null;
        /* حرفي من smali: صف الشارة/التقييم يُبنى كاملًا (completedChip
         * ونص النسبة أو «التقييم غير متاح» ولون RatingTint ومستمع
         * badgeClick) لكنه لا يُضاف إلى linearLayout أبدًا، فلا يظهر
         * التقييم ولا الشارة في الهيدر. عيب أصلي/مرقّع محفوظ حرفيًا
         * وقراره لطارق؛ لا إصلاح في نقل سورس. */
        LinearLayout badgeRow = new LinearLayout(getContext());
        badgeRow.setOrientation(0);
        badgeRow.setLayoutDirection(0);
        badgeRow.setGravity(5);
        if (completed != null) {
            CompletedGlyph glyph = this.header != null
                    ? this.header.getCompletedGlyph() : null;
            if (glyph == null) {
                glyph = CompletedGlyph.CUP;
            }
            badgeRow.addView(completedChip(completed.intValue(), glyph));
        }
        TextView ratingView = new TextView(getContext());
        ratingView.setText(ratio != null ? ratio.intValue() + "%"
                : "\u0627\u0644\u062a\u0642\u064a\u064a\u0645 \u063a\u064a\u0631 \u0645\u062a\u0627\u062d");
        ratingView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MenuDrawer.this.badgeClick();
            }
        });
        ratingView.setTextSize(15.0f);
        ratingView.setTypeface(Typefaces.INSTANCE.bold());
        ratingView.setTextColor(RatingTint.INSTANCE.of(ratio));
        ratingView.setGravity(17);
        ratingView.setIncludeFontPadding(false);
        ratingView.setPadding(0, dp(2), 0, dp(2));
        LinearLayout.LayoutParams ratingParams =
                new LinearLayout.LayoutParams(-2, -2);
        if (completed != null) {
            ratingParams.setMarginStart(dp(6));
        }
        badgeRow.addView(ratingView, ratingParams);
        LinearLayout.LayoutParams badgeParams =
                new LinearLayout.LayoutParams(-2, -2);
        badgeParams.gravity = 5;
        badgeParams.topMargin = dp(6);
        /* badgeParams بلا استعمال كما في smali (الصف غير مضاف). */
        String phone = this.header != null ? this.header.getPhone() : null;
        if (phone != null && phone.length() > 0) {
            TextView phoneView = new TextView(getContext());
            phoneView.setText(phone);
            phoneView.setTextSize(13.0f);
            phoneView.setTypeface(Typefaces.INSTANCE.regular());
            phoneView.setTextColor(MUTED);
            phoneView.setGravity(5);
            phoneView.setTextDirection(3);
            phoneView.setIncludeFontPadding(false);
            LinearLayout.LayoutParams phoneParams =
                    new LinearLayout.LayoutParams(-1, -2);
            phoneParams.topMargin = dp(4);
            linearLayout.addView(phoneView, phoneParams);
        }
        FrameLayout.LayoutParams layoutParams =
                new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 53;
        layoutParams.rightMargin = dp(58);
        frameLayout.addView(linearLayout, layoutParams);
        return frameLayout;
    }

    
    public static final void header$lambda$12(MenuDrawer this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = this$0.onHeaderClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View completedChip(int value, CompletedGlyph glyph) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dp(2), dp(1), dp(2), dp(1));
        TextView textView = new TextView(getContext());
        textView.setText(String.valueOf(value));
        textView.setTextSize(15.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ON_INK);
        textView.setIncludeFontPadding(false);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (glyph == CompletedGlyph.CUP) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.ic_trophy);
            imageView.setColorFilter(ORANGE);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(18), dp(18));
            layoutParams.gravity = 83;
            layoutParams.leftMargin = dp(1);
            Unit unit = Unit.INSTANCE;
            frameLayout.addView(imageView, layoutParams);
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageResource(R.drawable.ic_check);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dp(9), dp(9));
            layoutParams2.gravity = 53;
            Unit unit2 = Unit.INSTANCE;
            frameLayout.addView(imageView2, layoutParams2);
        } else {
            ImageView imageView3 = new ImageView(getContext());
            imageView3.setImageResource(R.drawable.ic_medal);
            imageView3.setColorFilter(ORANGE);
            frameLayout.addView(imageView3, new FrameLayout.LayoutParams(dp(18), dp(18)));
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(18), dp(18));
        layoutParams3.setMarginStart(dp(5));
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(frameLayout, layoutParams3);
        return linearLayout;
    }

    private final View counterCard(int icon, String singular, String plural, int value, String trailingLabel, Integer trailingValue) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        linearLayout.setPadding(dp(12), dp(8), dp(12), dp(8));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-2080, -4680});
        gradientDrawable.setCornerRadius(dpf(12.0f));
        gradientDrawable.setStroke(dp(1), -1521334);
        linearLayout.setBackground(gradientDrawable);
        if (trailingLabel != null && trailingValue != null) {
            TextView textView = new TextView(getContext());
            textView.setText(trailingLabel);
            textView.setTextSize(10.0f);
            textView.setTypeface(Typefaces.INSTANCE.regular());
            textView.setTextColor(CARD_MUTED);
            textView.setIncludeFontPadding(false);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            TextView textView2 = new TextView(getContext());
            textView2.setText(" " + trailingValue);
            textView2.setTextSize(13.0f);
            textView2.setTypeface(Typefaces.INSTANCE.bold());
            textView2.setTextColor(CARD_INK);
            textView2.setIncludeFontPadding(false);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(dp(4));
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(textView2, layoutParams);
            linearLayout.addView(new View(getContext()), new LinearLayout.LayoutParams(0, 1, 1.0f));
        } else {
            linearLayout.addView(new View(getContext()), new LinearLayout.LayoutParams(0, 1, 1.0f));
        }
        TextView textView3 = new TextView(getContext());
        textView3.setText(value == 1 ? singular : plural);
        textView3.setTextSize(14.0f);
        textView3.setTypeface(Typefaces.INSTANCE.bold());
        int i = CARD_TEXT;
        textView3.setTextColor(i);
        textView3.setIncludeFontPadding(false);
        linearLayout.addView(textView3, new LinearLayout.LayoutParams(-2, -2));
        TextView textView4 = new TextView(getContext());
        textView4.setText(String.valueOf(value));
        textView4.setTextSize(16.0f);
        textView4.setTypeface(Typefaces.INSTANCE.bold());
        textView4.setTextColor(i);
        textView4.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(dp(5));
        Unit unit2 = Unit.INSTANCE;
        linearLayout.addView(textView4, layoutParams2);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(icon);
        imageView.setColorFilter(CARD_ICON);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(25), dp(25));
        layoutParams3.setMarginStart(dp(8));
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(imageView, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, dp(40));
        layoutParams4.bottomMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams4);
        return linearLayout;
    }

    private final View divider() {
        SeparatorStyle separatorStyle = this.separator;
        View view = new View(getContext());
        view.setBackgroundColor(separatorStyle.getColor());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.height = Math.max(1, (int) (separatorStyle.getThicknessDp() * this.density));
        layoutParams.topMargin = dp(10);
        layoutParams.bottomMargin = dp(10);
        view.setLayoutParams(layoutParams);
        return view;
    }

    private final View section(String title) {
        TextView textView = new TextView(getContext());
        textView.setText(title);
        textView.setTextSize(13.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(SECTION);
        textView.setIncludeFontPadding(false);
        textView.setGravity(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = dp(3);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    static /* synthetic */ View row$default(MenuDrawer menuDrawer, String str, int i, boolean z, boolean z2, Function0 function0, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return menuDrawer.row(str, i, z, z2, function0);
    }

    private final View row(String label, int icon, boolean active, boolean red, final Function0 onClick) {
        int i;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setClickable(true);
        frameLayout.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                MenuDrawer.row$lambda$55(onClick, view);
            }
        });
        if (active) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(dpf(12.0f));
            gradientDrawable.setColor(ON_BG);
            frameLayout.setBackground(gradientDrawable);
        }
        if (red) {
            i = OUT_INK;
        } else if (active) {
            i = ON_INK;
        } else {
            i = ROW_INK;
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(icon);
        imageView.setColorFilter(active ? ON_IC_INK : IC_INK);
        imageView.setPadding(dp(7), dp(7), dp(7), dp(7));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dpf(12.0f));
        gradientDrawable2.setColor(active ? ON_IC_BG : IC_BG);
        imageView.setBackground(gradientDrawable2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(38), dp(38));
        layoutParams.gravity = 21;
        layoutParams.rightMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(imageView, layoutParams);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(0);
        linearLayout.setGravity(21);
        TextView textView = new TextView(getContext());
        textView.setText(label);
        textView.setTextSize(16.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(i);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 21;
        layoutParams2.rightMargin = dp(60);
        layoutParams2.leftMargin = dp(8);
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(linearLayout, layoutParams2);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(46)));
        return frameLayout;
    }

    
    public static final void row$lambda$55(Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public final void open() {
        Log.i("RiderMenu", "drawer-open");
        if (this.isOpen) {
            return;
        }
        this.isOpen = true;
        setVisibility(0);
        requestApplyInsets();
        this.scrim.setAlpha(0.0f);
        this.scrim.animate().alpha(1.0f).setDuration(180L).start();
        this.panel.setTranslationX(dp(320));
        this.panel.animate().translationX(0.0f).setDuration(200L).start();
    }

    public final void close() {
        if (this.isOpen) {
            this.isOpen = false;
            Log.i("RiderMenu", "drawer-close");
            this.scrim.animate().alpha(0.0f).setDuration(160L).start();
            this.panel.animate().translationX(dp(320)).setDuration(180L).withEndAction(new Runnable() { 
                @Override
                public final void run() {
                    MenuDrawer.close$lambda$63(MenuDrawer.this);
                }
            }).start();
        }
    }

    
    public static final void close$lambda$63(MenuDrawer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isOpen) {
            return;
        }
        this$0.setVisibility(8);
    }

    public final boolean isDrawerOpen() {
        return this.isOpen;
    }

    /* 18461: 22 مرجع access$ أصلية من Companion بنفس
     * الأسماء والتوقيعات؛ الثوابت نفسها في هذا السورس. */
    public static final int access$getSCRIM$cp() { return SCRIM; }
    public static final int access$getAVATAR_BG$cp() { return AVATAR_BG; }
    public static final int access$getNAME_INK$cp() { return NAME_INK; }
    public static final int access$getMUTED$cp() { return MUTED; }
    public static final int access$getSECTION$cp() { return SECTION; }
    public static final int access$getCARD_BG$cp() { return CARD_BG; }
    public static final int access$getCARD_INK$cp() { return CARD_INK; }
    public static final int access$getCARD_TEXT$cp() { return CARD_TEXT; }
    public static final int access$getCARD_ICON$cp() { return CARD_ICON; }
    public static final int access$getCARD_MUTED$cp() { return CARD_MUTED; }
    public static final int access$getROW_INK$cp() { return ROW_INK; }
    public static final int access$getIC_BG$cp() { return IC_BG; }
    public static final int access$getIC_INK$cp() { return IC_INK; }
    public static final int access$getON_BG$cp() { return ON_BG; }
    public static final int access$getON_INK$cp() { return ON_INK; }
    public static final int access$getON_IC_BG$cp() { return ON_IC_BG; }
    public static final int access$getON_IC_INK$cp() { return ON_IC_INK; }
    public static final int access$getOUT_INK$cp() { return OUT_INK; }
    public static final int access$getRATIO_BG$cp() { return RATIO_BG; }
    public static final int access$getSOON$cp() { return SOON; }
    public static final int access$getORANGE$cp() { return ORANGE; }
    public static final int access$getBADGE$cp() { return BADGE; }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.MenuDrawer بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MenuDrawer.Companion Companion = new dev.togo.rider.offlinemap.MenuDrawer.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }

        public final int getSCRIM() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getSCRIM$cp();
        }
        public final int getAVATAR_BG() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getAVATAR_BG$cp();
        }
        public final int getNAME_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getNAME_INK$cp();
        }
        public final int getMUTED() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getMUTED$cp();
        }
        public final int getSECTION() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getSECTION$cp();
        }
        public final int getCARD_BG() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getCARD_BG$cp();
        }
        public final int getCARD_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getCARD_INK$cp();
        }
        public final int getCARD_TEXT() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getCARD_TEXT$cp();
        }
        public final int getCARD_ICON() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getCARD_ICON$cp();
        }
        public final int getCARD_MUTED() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getCARD_MUTED$cp();
        }
        public final int getROW_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getROW_INK$cp();
        }
        public final int getIC_BG() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getIC_BG$cp();
        }
        public final int getIC_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getIC_INK$cp();
        }
        public final int getON_BG() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getON_BG$cp();
        }
        public final int getON_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getON_INK$cp();
        }
        public final int getON_IC_BG() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getON_IC_BG$cp();
        }
        public final int getON_IC_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getON_IC_INK$cp();
        }
        public final int getOUT_INK() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getOUT_INK$cp();
        }
        public final int getRATIO_BG() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getRATIO_BG$cp();
        }
        public final int getSOON() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getSOON$cp();
        }
        public final int getORANGE() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getORANGE$cp();
        }
        public final int getBADGE() {
            return dev.togo.rider.offlinemap.MenuDrawer.access$getBADGE$cp();
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
}
