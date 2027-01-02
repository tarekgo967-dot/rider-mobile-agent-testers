package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.ExpandableSurface;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.Typefaces;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/**
 * 18460: نقل NotificationsPage (عنقود C6 الإشعارات، من الممنوعات
 * شكلًا وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا أي
 * تغيير: نفس الثوابت والمقاسات والألوان والنصوص واللوجات وفتح/
 * إغلاق/تفصيل/تحديد. NotificationsPage في smali غلاف يرث هذا
 * السورس؛ اللامبدات الست ExternalSynthetic وCappedScroll وLog$1
 * اتحذفت وحلّت محلها مجهول/داخلي Java بنفس السلوك (حقل log بدل
 * Log حتى لا يحجب android.util.Log). jadx فكّ الكلاس (791 سطرًا)
 * واتحقق ضد smali tree159؛ أُصلحت عيوبه: منطق حالة الصف في
 * render (all acknowledged ثم any readAt null)، تحويل الأرقام
 * العربية في detailDate، isPageOpen باسمها الأصلي، وثوابت
 * MUT/السهم منقوشة بقيم smali الحرفية.
 */
public class NotificationsPageSource extends FrameLayout {
    private final int BG;
    private final int INK;
    private final int LINE;
    private final Log1 log;
    private final int MUT;
    private final int PRI;
    private Function0 bellCentreX;
    private final LinearLayout card;
    private final float density;
    private String detailId;
    private String error;
    private final LinearLayout header;
    private final TextView headerArrow;
    private int insetTop;
    private List<NotificationCenter.Item> items;
    private long lastLoadAt;
    private final LinearLayout list;
    private boolean loaded;
    private Function0 onBack;
    private Function2 onMark;
    private Function0 onMarkAll;
    private Function0 onRefresh;
    private boolean open;
    private final CappedScroll scroll;
    private final ExpandableSurface surface;

    
    protected NotificationsPageSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.INK = -15656921;
        this.MUT = -10195477;
        this.LINE = -1709585;
        this.BG = -920328;
        this.PRI = -890341;
        LinearLayout linearLayout = new LinearLayout(context);
        this.header = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setPadding(dp(10), dp(4), dp(10), dp(12));
        this.list = linearLayout2;
        ExpandableSurface expandableSurface = new ExpandableSurface(context, ExpandableSurface.Style.PANEL);
        this.surface = expandableSurface;
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.setLayoutDirection(1);
        linearLayout3.setElevation(0.0f);
        this.card = linearLayout3;
        TextView textView = new TextView(context);
        textView.setText("\u25bc");
        textView.setTextSize(18.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(-890341);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-920328);
        textView.setBackground(gradientDrawable);
        this.headerArrow = textView;
        CappedScroll cappedScroll = new CappedScroll(context);
        cappedScroll.setFillViewport(false);
        cappedScroll.addView(linearLayout2);
        this.scroll = cappedScroll;
        this.items = CollectionsKt.emptyList();
        setBackgroundColor(0);
        setLayoutDirection(1);
        setVisibility(8);
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                NotificationsPageSource._init_$lambda$5(NotificationsPageSource.this, view);
            }
        });
        linearLayout3.setClickable(true);
        linearLayout3.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout3.addView(cappedScroll, new LinearLayout.LayoutParams(-1, -2));
        expandableSurface.getContent().addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        layoutParams.setMarginStart(dp(12));
        layoutParams.setMarginEnd(dp(12));
        Unit unit = Unit.INSTANCE;
        addView(expandableSurface, layoutParams);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { 
            @Override
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsets _init_$lambda$7;
                _init_$lambda$7 = NotificationsPageSource._init_$lambda$7(NotificationsPageSource.this, view, windowInsets);
                return _init_$lambda$7;
            }
        });
        this.log = new Log1();
    }

    private final int dp(int v) {
        return (int) (v * this.density);
    }

    public final Function0 getOnBack() {
        return this.onBack;
    }

    public final void setOnBack(Function0 function0) {
        this.onBack = function0;
    }

    public final Function0 getOnRefresh() {
        return this.onRefresh;
    }

    public final void setOnRefresh(Function0 function0) {
        this.onRefresh = function0;
    }

    public final Function0 getOnMarkAll() {
        return this.onMarkAll;
    }

    public final void setOnMarkAll(Function0 function0) {
        this.onMarkAll = function0;
    }

    public final Function2 getOnMark() {
        return this.onMark;
    }

    public final void setOnMark(Function2 function2) {
        this.onMark = function2;
    }

    
    private static final class CappedScroll extends ScrollView {
        private int maxHeight;

        
        public CappedScroll(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public final int getMaxHeight() {
            return this.maxHeight;
        }

        public final void setMaxHeight(int i) {
            this.maxHeight = i;
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int i = this.maxHeight;
            if (i > 0) {
                heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
            }
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    
    public static final void _init_$lambda$5(NotificationsPageSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.log.i("RiderNotifications", "notifications-close tap=backdrop");
        this$0.close();
    }

    
    public static final WindowInsets _init_$lambda$7(NotificationsPageSource this$0, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            this$0.insetTop = insets2.top;
            ViewGroup.LayoutParams layoutParams = this$0.surface.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (this$0.insetTop + this$0.dp(70)) - this$0.dp(7);
            this$0.surface.requestLayout();
            CappedScroll cappedScroll = this$0.scroll;
            Intrinsics.checkNotNull(cappedScroll, "null cannot be cast to non-null type dev.togo.rider.offlinemap.NotificationsPageSource.CappedScroll");
            cappedScroll.setMaxHeight(RangesKt.coerceAtLeast(((this$0.getResources().getDisplayMetrics().heightPixels - this$0.dp(200)) - this$0.insetTop) - insets2.bottom, this$0.dp(200)));
        }
        return insets;
    }

    private final int pointerStart() {
        Function0 function0 = this.bellCentreX;
        Integer invoke = function0 != null ? (Integer) function0.invoke() : null;
        int intValue = invoke != null ? invoke.intValue() : getResources().getDisplayMetrics().widthPixels - dp(120);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return RangesKt.coerceAtLeast(((intValue - iArr[0]) - dp(12)) - dp(7), 0);
    }

    public final Function0 getBellCentreX() {
        return this.bellCentreX;
    }

    public final void setBellCentreX(Function0 function0) {
        this.bellCentreX = function0;
    }

    public final void show(List<NotificationCenter.Item> rows, String failure) {
        this.loaded = rows != null;
        if (rows != null) {
            this.items = rows;
        }
        this.error = failure;
        render();
        setVisibility(0);
    }

    public final List<String> unreadIds() {
        List<NotificationCenter.Item> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((NotificationCenter.Item) obj).getReadAt() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((NotificationCenter.Item) it.next()).getId());
        }
        return arrayList3;
    }

    public final void open() {
        Integer invoke;
        this.open = true;
        this.detailId = null;
        requestApplyInsets();
        setVisibility(0);
        int width = getWidth() > 0 ? getWidth() : getResources().getDisplayMetrics().widthPixels;
        int coerceAtLeast = RangesKt.coerceAtLeast(width - (dp(12) * 2), 1);
        this.header.measure(View.MeasureSpec.makeMeasureSpec(coerceAtLeast, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.list.measure(View.MeasureSpec.makeMeasureSpec(coerceAtLeast - dp(20), View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(0, 0));
        int min = Math.min(this.header.getMeasuredHeight() + this.list.getMeasuredHeight() + dp(16), RangesKt.coerceAtLeast((getResources().getDisplayMetrics().heightPixels - dp(200)) - this.insetTop, dp(200)));
        Function0 function0 = this.bellCentreX;
        int coerceAtLeast2 = RangesKt.coerceAtLeast(((function0 == null || (invoke = (Integer) function0.invoke()) == null) ? width - dp(120) : invoke.intValue()) - dp(12), 0);
        this.surface.setContentRevealAt(0.15f);
        this.surface.open(dp(48), min, coerceAtLeast, coerceAtLeast2);
        this.headerArrow.setRotation(180.0f);
        ExpandableSurface.setNotch$default(this.surface, coerceAtLeast2, dp(14), dp(7), -1, 0, 16, null);
        this.log.i("RiderNotifications", "notifications-open cached=" + this.items.size());
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastLoadAt >= 60000) {
            this.lastLoadAt = currentTimeMillis;
            Function0 function02 = this.onRefresh;
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        render();
    }

    public final void close() {
        this.open = false;
        this.surface.close();
        this.headerArrow.setRotation(0.0f);
        postDelayed(new Runnable() { 
            @Override
            public final void run() {
                NotificationsPageSource.close$lambda$10(NotificationsPageSource.this);
            }
        }, 400L);
        this.log.i("RiderNotifications", "notifications-close");
    }

    
    public static final void close$lambda$10(NotificationsPageSource this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setVisibility(8);
    }

    /* renamed from: isPageOpen, reason: from getter */
    public final boolean isPageOpen() {
        return this.open;
    }

    public final void seekMotionTo(float f) {
        this.surface.seekTo(f);
    }

    public final void openDetail(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Log.i("RiderNotifications", "notification-open id=" + id);
        this.detailId = id;
        render();
    }

    private final void render() {
        renderHeader();
        this.list.removeAllViews();
        NotificationCenter.Item item = null;
        if (this.detailId != null) {
            for (NotificationCenter.Item candidate : this.items) {
                if (Intrinsics.areEqual(candidate.getId(), this.detailId)) {
                    item = candidate;
                    break;
                }
            }
        }
        if (item != null) {
            renderDetail(item);
            return;
        }
        if (!this.loaded && this.error != null) {
            this.list.addView(empty("\u062a\u0639\u0630\u0631 \u062a\u062d\u0645\u064a\u0644 \u0627\u0644\u0625\u0634\u0639\u0627\u0631\u0627\u062a"));
            return;
        }
        if (this.items.isEmpty()) {
            this.list.addView(empty("\u0644\u0627 \u062a\u0648\u062c\u062f \u0625\u0634\u0639\u0627\u0631\u0627\u062a"));
            return;
        }
        LinkedHashMap<String, List<NotificationCenter.Item>> groups =
                new LinkedHashMap<String, List<NotificationCenter.Item>>();
        for (NotificationCenter.Item entry : this.items) {
            String groupKey = NotificationCenter.INSTANCE.groupKey(entry);
            List<NotificationCenter.Item> group = groups.get(groupKey);
            if (group == null) {
                group = new ArrayList<NotificationCenter.Item>();
                groups.put(groupKey, group);
            }
            group.add(entry);
        }
        for (List<NotificationCenter.Item> group : groups.values()) {
            boolean anyUnread = false;
            NotificationCenter.Item firstUnread = null;
            for (NotificationCenter.Item entry : group) {
                if (entry.getUnread()) {
                    anyUnread = true;
                    if (firstUnread == null) firstUnread = entry;
                }
            }
            NotificationCenter.Item shown = firstUnread != null
                    ? firstUnread : (NotificationCenter.Item) CollectionsKt.first(group);
            boolean allAcknowledged = true;
            for (NotificationCenter.Item entry : group) {
                if (entry.getAcknowledgedAt() == null) {
                    allAcknowledged = false;
                    break;
                }
            }
            String stateText;
            if (allAcknowledged) {
                stateText = "\u062a\u0645 \u0627\u0644\u0627\u0633\u062a\u0644\u0627\u0645";
            } else {
                boolean anyUnreadRead = false;
                for (NotificationCenter.Item entry : group) {
                    if (entry.getReadAt() == null) {
                        anyUnreadRead = true;
                        break;
                    }
                }
                stateText = anyUnreadRead ? ""
                        : "\u0645\u0642\u0631\u0648\u0621";
            }
            this.list.addView(rowView(shown, group.size(), anyUnread,
                    stateText));
        }
    }

    private final void renderHeader() {
        this.header.removeAllViews();
        this.header.setOrientation(0);
        this.header.setLayoutDirection(1);
        this.header.setGravity(16);
        this.header.setBackgroundColor(0);
        this.header.setPadding(dp(12), dp(14), dp(12), dp(6));
        LinearLayout linearLayout = this.header;
        TextView textView = new TextView(getContext());
        textView.setText("الإشعارات");
        textView.setTextSize(18.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(this.INK);
        textView.setMaxLines(1);
        textView.setGravity(5);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = this.header;
        TextView textView2 = this.headerArrow;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(32), dp(32));
        layoutParams.setMarginStart(dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(textView2, layoutParams);
        if (NotificationCenter.INSTANCE.unread(this.items) > 0) {
            LinearLayout linearLayout3 = this.header;
            TextView textView3 = new TextView(getContext());
            textView3.setText("تحديد الكل كمقروء");
            textView3.setTextSize(11.0f);
            textView3.setTypeface(Typefaces.INSTANCE.bold());
            textView3.setTextColor(this.PRI);
            textView3.setPadding(0, dp(6), 0, dp(6));
            textView3.setClickable(true);
            textView3.setOnClickListener(new View.OnClickListener() { 
                @Override
                public final void onClick(View view) {
                    NotificationsPageSource.renderHeader$lambda$21$lambda$20(NotificationsPageSource.this, view);
                }
            });
            linearLayout3.addView(textView3);
        }
    }

    
    public static final void renderHeader$lambda$21$lambda$20(NotificationsPageSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.log.i("RiderNotifications", "notifications-mark-all");
        Function0 function0 = this$0.onMarkAll;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View rowView(final NotificationCenter.Item item, int count, boolean unread, String stateText) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(16));
        gradientDrawable.setColor(unread ? -2838 : -1);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(12), dp(12), dp(12), dp(12));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                NotificationsPageSource.rowView$lambda$42$lambda$23(NotificationsPageSource.this, item, view);
            }
        });
        FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(48), dp(48));
        layoutParams.setMarginEnd(dp(12));
        frameLayout.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(-12102295);
        frameLayout.setBackground(gradientDrawable2);
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setImageResource(R.drawable.ic_bell);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dp(26), dp(26));
        layoutParams2.gravity = 17;
        imageView.setLayoutParams(layoutParams2);
        frameLayout.addView(imageView);
        linearLayout.addView(frameLayout);
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout3 = new LinearLayout(linearLayout2.getContext());
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutDirection(1);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(linearLayout3.getContext());
        String title = item.getTitle();
        if (StringsKt.isBlank(title)) {
            title = "إشعار";
        }
        textView.setText(title);
        textView.setTextSize(16.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(this.INK);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout3.addView(textView);
        if (count > 1) {
            TextView textView2 = new TextView(linearLayout3.getContext());
            textView2.setText(" ×" + count);
            textView2.setTextSize(12.0f);
            textView2.setTextColor(this.MUT);
            linearLayout3.addView(textView2);
        }
        if (unread) {
            View view = new View(linearLayout3.getContext());
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(1);
            gradientDrawable3.setColor(-890341);
            view.setBackground(gradientDrawable3);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(8), dp(8));
            layoutParams3.setMarginStart(dp(6));
            view.setLayoutParams(layoutParams3);
            linearLayout3.addView(view);
        }
        linearLayout2.addView(linearLayout3);
        if (!StringsKt.isBlank(item.getBody())) {
            TextView textView3 = new TextView(linearLayout2.getContext());
            textView3.setText(item.getBody());
            textView3.setTextSize(13.5f);
            textView3.setTextColor(this.MUT);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            textView3.setPadding(0, dp(2), 0, 0);
            linearLayout2.addView(textView3);
        }
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout4 = new LinearLayout(linearLayout.getContext());
        linearLayout4.setOrientation(1);
        linearLayout4.setGravity(3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginStart(dp(12));
        linearLayout4.setLayoutParams(layoutParams4);
        TextView textView4 = new TextView(linearLayout4.getContext());
        textView4.setText(whenText(item.getCreatedAt()));
        textView4.setTextSize(12.0f);
        textView4.setTextColor(this.MUT);
        textView4.setGravity(3);
        textView4.setTextDirection(4);
        linearLayout4.addView(textView4);
        TextView textView5 = new TextView(linearLayout4.getContext());
        textView5.setText(stateText);
        textView5.setTextSize(12.0f);
        textView5.setTextColor(this.MUT);
        textView5.setGravity(3);
        textView5.setPadding(0, dp(2), 0, 0);
        linearLayout4.addView(textView5);
        linearLayout.addView(linearLayout4);
        return linearLayout;
    }

    
    public static final void rowView$lambda$42$lambda$23(NotificationsPageSource this$0, NotificationCenter.Item item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        this$0.openDetail(item.getId());
    }

    private final String whenText(String iso) {
        Instant instant;
        try {
            instant = Instant.parse(iso);
        } catch (Throwable th) {
            instant = null;
        }
        if (instant == null) {
            return "";
        }
        ZoneId of = ZoneId.of("Africa/Cairo");
        ZonedDateTime atZone = instant.atZone(of);
        ZonedDateTime now = ZonedDateTime.now(of);
        long minutes = Duration.between(atZone, now).toMinutes();
        if (minutes < 1) {
            return "\u0627\u0644\u0622\u0646";
        }
        if (minutes < 60) {
            return "\u0645\u0646\u0630 " + minutes + " \u062f";
        }
        DateTimeFormatter ofPattern =
                DateTimeFormatter.ofPattern("H:mm", Locale.US);
        LocalDate localDate = atZone.toLocalDate();
        if (Intrinsics.areEqual(localDate, now.toLocalDate())) {
            return "\u0645\u0646\u0630 " + (minutes / 60) + " \u0633";
        }
        if (Intrinsics.areEqual(localDate,
                now.toLocalDate().minusDays(1L))) {
            return "\u0623\u0645\u0633 " + atZone.format(ofPattern);
        }
        String format = atZone.format(DateTimeFormatter.ofPattern(
                "d MMMM", Locale.forLanguageTag("ar-EG")));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String detailDate(String iso) {
        Instant instant;
        try {
            instant = Instant.parse(iso);
        } catch (Throwable th) {
            instant = null;
        }
        if (instant == null) {
            return iso;
        }
        String format = instant.atZone(ZoneId.of("Africa/Cairo")).format(
                DateTimeFormatter.ofPattern(
                        "EEEE d MMMM\u060c h:mm a",
                        Locale.forLanguageTag("ar-EG")));
        StringBuilder sb = new StringBuilder(format.length());
        Intrinsics.checkNotNull(format);
        int length = format.length();
        for (int i = 0; i < length; i++) {
            char c = format.charAt(i);
            if (c >= 0x660 && c < 0x66a) {
                c = (char) (c - 0x630);
            } else if (c >= 0x6f0 && c < 0x6fa) {
                c = (char) (c - 0x6c0);
            }
            sb.append(c);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final void renderDetail(final NotificationCenter.Item item) {
        LinearLayout linearLayout = this.list;
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(16));
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(dp(1), this.LINE);
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setPadding(dp(16), dp(16), dp(16), dp(16));
        TextView textView = new TextView(linearLayout2.getContext());
        String title = item.getTitle();
        if (StringsKt.isBlank(title)) {
            title = "إشعار";
        }
        textView.setText(title);
        textView.setTextSize(17.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(this.INK);
        textView.setGravity(5);
        linearLayout2.addView(textView);
        if (!StringsKt.isBlank(item.getBody())) {
            TextView textView2 = new TextView(linearLayout2.getContext());
            textView2.setText(item.getBody());
            textView2.setTextSize(14.0f);
            textView2.setTextColor(this.MUT);
            textView2.setGravity(5);
            textView2.setPadding(0, dp(8), 0, 0);
            linearLayout2.addView(textView2);
        }
        TextView textView3 = new TextView(linearLayout2.getContext());
        textView3.setText(detailDate(item.getCreatedAt()));
        textView3.setTextSize(12.0f);
        textView3.setTextColor(this.MUT);
        textView3.setGravity(5);
        textView3.setTextDirection(3);
        textView3.setPadding(0, dp(8), 0, 0);
        linearLayout2.addView(textView3);
        TextView textView4 = new TextView(linearLayout2.getContext());
        textView4.setText("تم");
        textView4.setTextSize(15.0f);
        textView4.setTypeface(Typefaces.INSTANCE.medium());
        textView4.setTextColor(-1);
        textView4.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(dp(12));
        gradientDrawable2.setColor(this.PRI);
        textView4.setBackground(gradientDrawable2);
        textView4.setPadding(0, dp(13), 0, dp(13));
        textView4.setClickable(true);
        textView4.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                NotificationsPageSource.renderDetail$lambda$54$lambda$53$lambda$51(NotificationsPageSource.this, item, view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(14);
        textView4.setLayoutParams(layoutParams);
        linearLayout2.addView(textView4);
        linearLayout.addView(linearLayout2);
    }

    
    public static final void renderDetail$lambda$54$lambda$53$lambda$51(NotificationsPageSource this$0, NotificationCenter.Item item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        this$0.log.i("RiderNotifications", "notifications-ack id=" + item.getId());
        Function2 function2 = this$0.onMark;
        if (function2 != null) {
            function2.invoke(item.getId(), "acknowledged");
        }
        this$0.detailId = null;
        Function0 function0 = this$0.onRefresh;
        if (function0 != null) {
            function0.invoke();
        }
        this$0.render();
    }

    private final View empty(String text) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextSize(14.0f);
        textView.setTextColor(this.MUT);
        textView.setGravity(17);
        textView.setPadding(0, dp(40), 0, dp(40));
        return textView;
    }

    /* 18460: كان NotificationsPage$Log$1 (object محلي)؛ الحقل log
     * بدل Log عشان ما يحجبش android.util.Log في Java. */
    private static final class Log1 {
        public final int i(String tag, String line) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(line, "line");
            return Log.i(tag, line);
        }
    }
}
