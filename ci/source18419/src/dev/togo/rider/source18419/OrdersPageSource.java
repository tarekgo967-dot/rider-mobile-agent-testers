package dev.togo.rider.source18419;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.nav.NavStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/**
 * 18444: نقل وحدة OrdersPage كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس الحقول والنصوص والألوان والمقاسات وفروع
 * render/pager/filterRow/weekNav/weekStrip/searchField/caption/card/
 * warehouseCards/adminCards/adjustmentCard وrender$default بماسكه
 * وtxt$default وaccess$goToDay/access$shiftDays بنفس التوقيع.
 * OrdersPage في smali غلاف يرث OrdersPageSource وبيحتفظ بالكونستركتور؛
 * الكلاسات الداخلية Order/Adjustment/AdminAssignment (غلافات سورس من
 * قبل) وFilter (enum) فضلت في smali زي ما هي. اللامبدات الداخلية
 * القديمة اتحذفت لأن مرجعها الوحيد كان الجسم القديم.
 * ملحوظة: weekStrip r4 أعيد بناؤه int=1 من smali بعد فشل استنتاج
 * jadx لنوعه (setClickable(r4 != 0)).
 */
/* loaded from: classes.dex */
public class OrdersPageSource extends FrameLayout {
    private final String[] DAY_NAMES;
    private final String[] MONTH_NAMES;
    private final LinearLayout column;
    private final float density;
    private View headerView;
    private int insetBottom;
    private int insetTop;
    private List<OrdersPage.AdminAssignment> lastAdmin;
    private Map<String, Integer> lastCounts;
    private String lastError;
    private OrdersPage.Filter lastFilter;
    private List<Movements.Entry> lastLog;
    private Map<String, Integer> lastNumbers;
    private List<OrdersPage.Order> lastOrders;
    private int lastPage;
    private String lastQuery;
    private Map<String, Pair> lastTravel;
    private List<OrdersPage.Order> lastWarehouse;
    private Calendar lastWeek;
    private Function0 onBack;
    private Function1 onCallOrder;
    private Function1 onDateChange;
    private Function1 onFilter;
    private Function1 onMapOrder;
    private Function1 onOpenOrder;
    private Function1 onPage;
    private Function0 onRefresh;
    private Function1 onWarehouseReceive;
    private Function1 onWhatsAppOrder;
    private boolean open;
    private String openId;
    private final int pageSize;
    private Calendar selectedDay;

            public OrdersPageSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(context);
        this.column = linearLayout;
        this.DAY_NAMES = new String[]{"الأحد", "الاثنين", "الثلاثاء", "الأربعاء", "الخميس", "الجمعة", "السبت"};
        this.MONTH_NAMES = new String[]{"يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو", "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"};
        setBackgroundColor(ProfilePage.Companion.getBG());
        setVisibility(8);
        setLayoutDirection(1);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { 
            @Override
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsets _init_$lambda$1;
                _init_$lambda$1 = _init_$lambda$1((OrdersPage) OrdersPageSource.this, view, windowInsets);
                return _init_$lambda$1;
            }
        });
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(16), 0, dp(16), dp(24));
        View header = header();
        this.headerView = header;
        linearLayout.addView(header);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.addView(linearLayout, -1, -2);
        addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        this.lastOrders = CollectionsKt.emptyList();
        this.lastFilter = OrdersPage.Filter.ACTIVE;
        this.lastQuery = "";
        this.lastCounts = MapsKt.emptyMap();
        this.lastLog = CollectionsKt.emptyList();
        this.lastAdmin = CollectionsKt.emptyList();
        this.lastWarehouse = CollectionsKt.emptyList();
        this.pageSize = 50;
        this.lastNumbers = MapsKt.emptyMap();
        this.lastTravel = MapsKt.emptyMap();
    }

    private final int dp(int value) {
        return (int) (value * this.density);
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

    public final Function1 getOnFilter() {
        return this.onFilter;
    }

    public final void setOnFilter(Function1 function1) {
        this.onFilter = function1;
    }

    public final Function1 getOnOpenOrder() {
        return this.onOpenOrder;
    }

    public final void setOnOpenOrder(Function1 function1) {
        this.onOpenOrder = function1;
    }

    public final Function1 getOnMapOrder() {
        return this.onMapOrder;
    }

    public final void setOnMapOrder(Function1 function1) {
        this.onMapOrder = function1;
    }

    public final Function1 getOnCallOrder() {
        return this.onCallOrder;
    }

    public final void setOnCallOrder(Function1 function1) {
        this.onCallOrder = function1;
    }

    public final Function1 getOnWhatsAppOrder() {
        return this.onWhatsAppOrder;
    }

    public final void setOnWhatsAppOrder(Function1 function1) {
        this.onWhatsAppOrder = function1;
    }

    public final Function1 getOnPage() {
        return this.onPage;
    }

    public final void setOnPage(Function1 function1) {
        this.onPage = function1;
    }

    public final Function1 getOnDateChange() {
        return this.onDateChange;
    }

    public final void setOnDateChange(Function1 function1) {
        this.onDateChange = function1;
    }

        public final void goToDay(Calendar target) {
        Object clone = target.clone();
        Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) clone;
        calendar.set(11, 12);
        this.selectedDay = calendar;
        String dayKey = dayKey(calendar);
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        Log.i("RiderOrders", "orders-day=" + dayKey + " today=" + dayKey(calendar2) + " tz=" + TimeZone.getDefault().getID() + " now=" + System.currentTimeMillis());
        Function1 function1 = this.onDateChange;
        if (function1 != null) {
            function1.invoke(calendar);
        }
        redraw();
    }

    public final Function1 getOnWarehouseReceive() {
        return this.onWarehouseReceive;
    }

    public final void setOnWarehouseReceive(Function1 function1) {
        this.onWarehouseReceive = function1;
    }

            /* compiled from: OrdersPage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Ldev/togo/rider/offlinemap/OrdersPage$Filter;", "", "label", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "ACTIVE", "DONE", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final WindowInsets _init_$lambda$1(OrdersPage this$0, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets2 = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            ((OrdersPageSource) this$0).setInsets(insets2.top, insets2.bottom);
        }
        return insets;
    }

    private final void setInsets(int top, int bottom) {
        this.insetTop = top;
        this.insetBottom = bottom;
        View view = this.headerView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.height = dp(64) + top;
            view.setLayoutParams(layoutParams2);
            view.setPadding(0, top, 0, 0);
        }
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.View");
        childAt.setPadding(0, 0, 0, bottom);
    }

    private final void applyInsetsNow() {
        WindowInsets rootWindowInsets;
        Insets insets;
        if (Build.VERSION.SDK_INT < 30 || (rootWindowInsets = getRootWindowInsets()) == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout())) == null) {
            return;
        }
        setInsets(insets.top, insets.bottom);
    }

    public final void open() {
        this.open = true;
        setVisibility(0);
        requestApplyInsets();
        applyInsetsNow();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(140L).start();
    }

    public final void close() {
        this.open = false;
        animate().alpha(0.0f).setDuration(120L).withEndAction(new Runnable() { 
            @Override
            public final void run() {
                close$lambda$5((OrdersPage) OrdersPageSource.this);
            }
        }).start();
    }

        public static final void close$lambda$5(OrdersPage this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (((OrdersPageSource) this$0).open) {
            return;
        }
        ((OrdersPageSource) this$0).setVisibility(8);
    }

    /* renamed from: isPageOpen, reason: from getter */
    public final boolean isPageOpen() {
        return this.open;
    }

    private final void redraw() {
        render$default((OrdersPage) this, this.lastOrders, this.lastFilter, this.lastQuery, this.selectedDay, this.lastCounts, this.lastError, this.lastAdmin, this.lastPage, null, null, null, null, 3840, null);
    }

    public static /* synthetic */ void render$default(OrdersPage ordersPage, List list, OrdersPage.Filter filter, String str, Calendar calendar, Map map, String str2, List list2, int i, List list3, Map map2, Map map3, List list4, int i2, Object obj) {
        ordersPage.render(list, (i2 & 2) != 0 ? OrdersPage.Filter.ACTIVE : filter, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : calendar, (i2 & 16) != 0 ? MapsKt.emptyMap() : map, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? null : list3, (i2 & 512) != 0 ? MapsKt.emptyMap() : map2, (i2 & 1024) != 0 ? MapsKt.emptyMap() : map3, (i2 & 2048) == 0 ? list4 : null);
    }

    public final void render(List<OrdersPage.Order> orders, OrdersPage.Filter filter, String query, Calendar weekStart, Map<String, Integer> counts, String error, List<OrdersPage.AdminAssignment> admin, int page, List<OrdersPage.Order> warehouse, Map<String, Integer> numbers, Map<String, Pair> travel, List<Movements.Entry> log) {
        List<OrdersPage.Order> arrayList;
        Intrinsics.checkNotNullParameter(orders, "orders");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(counts, "counts");
        Intrinsics.checkNotNullParameter(admin, "admin");
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        Intrinsics.checkNotNullParameter(travel, "travel");
        if (log != null) {
            this.lastLog = log;
        }
        if (weekStart != null) {
            Object clone = weekStart.clone();
            Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type java.util.Calendar");
            this.selectedDay = (Calendar) clone;
        }
        Calendar calendar = this.selectedDay;
        if (calendar == null) {
            calendar = Calendar.getInstance();
            calendar.set(11, 12);
        }
        Intrinsics.checkNotNull(calendar);
        String dayKey = dayKey(calendar);
        if (filter == OrdersPage.Filter.DONE) {
            List<Movements.Entry> list = this.lastLog;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Iterator it2 = it;
                if (Intrinsics.areEqual(((Movements.Entry) next).getDateKey(), dayKey)) {
                    arrayList2.add(next);
                }
                it = it2;
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((Movements.Entry) it3.next()).getOrder());
            }
            arrayList = arrayList4;
        } else {
            arrayList = orders;
        }
        Map counts2 = this.lastLog.isEmpty() ^ true ? Movements.INSTANCE.counts(this.lastLog) : counts;
        this.lastOrders = orders;
        this.lastFilter = filter;
        this.lastQuery = query;
        this.lastWeek = weekStart;
        this.lastCounts = counts2;
        this.lastError = error;
        this.lastAdmin = admin;
        this.lastPage = page;
        this.lastNumbers = numbers;
        this.lastTravel = travel;
        if (warehouse != null) {
            this.lastWarehouse = warehouse;
        }
        while (this.column.getChildCount() > 1) {
            this.column.removeViewAt(1);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : admin) {
            OrdersPage.Filter filter2 = OrdersPage.Filter.ACTIVE;
            boolean current = ((OrdersPage.AdminAssignment) obj).getCurrent();
            if (filter != filter2) {
                current = !current;
            }
            if (current) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = arrayList5;
        if (!arrayList6.isEmpty()) {
            this.column.addView(adminCards(arrayList6));
        }
        this.column.addView(filterRow(filter));
        if (filter == OrdersPage.Filter.DONE) {
            this.column.addView(weekNav(calendar));
            this.column.addView(dateRow(calendar));
            this.column.addView(weekStrip(calendar, counts2));
        }
        this.column.addView(searchField(query));
        this.column.addView(caption(filter, arrayList, calendar));
        if (filter == OrdersPage.Filter.ACTIVE) {
            Iterator it4 = warehouseCards(this.lastWarehouse).iterator();
            while (it4.hasNext()) {
                this.column.addView((View) it4.next());
            }
        }
        if (arrayList.isEmpty() && error != null) {
            this.column.addView(errorCard(error));
            return;
        }
        if (arrayList.isEmpty()) {
            this.column.addView(emptyCard(filter));
            return;
        }
        for (OrdersPage.Order order : (List<OrdersPage.Order>) (filter == OrdersPage.Filter.DONE ? CollectionsKt.take(CollectionsKt.drop(arrayList, this.pageSize * page), this.pageSize) : arrayList)) {
            OrdersPage.Adjustment adjustment = order.getAdjustment();
            this.column.addView(adjustment != null ? adjustmentCard(adjustment) : card(order));
        }
        if (filter != OrdersPage.Filter.DONE || arrayList.size() <= this.pageSize) {
            return;
        }
        this.column.addView(pager(arrayList.size(), page));
    }

    private final View pager(int total, final int current) {
        int i = this.pageSize;
        int max = Math.max(1, ((total + i) - 1) / i);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, dp(12), 0, dp(12));
        int muted = ProfilePage.Companion.getMUTED();
        int i2 = current + 1;
        int i3 = this.pageSize;
        TextView txt$default = txt$default((OrdersPage) this, 12.0f, muted, "صفحة " + i2 + " من " + max + " · " + ((current * i3) + 1) + "–" + Math.min(total, i3 * i2) + " من " + total, false, 8, null);
        txt$default.setGravity(17);
        linearLayout.addView(txt$default);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setPadding(0, dp(8), 0, 0);
        linearLayout2.addView(pagerButton("السابق", current > 0, new Function0() { 
                        
            
                        public Object invoke() {
                Function1 onPage = OrdersPageSource.this.getOnPage();
                if (onPage != null) {
                    onPage.invoke(Integer.valueOf(current - 1));
                }
                            return Unit.INSTANCE;
            }
        }), new LinearLayout.LayoutParams(0, dp(40), 1.0f));
        View pagerButton = pagerButton("التالي", i2 < max, new Function0() { 
                        
            
                        public Object invoke() {
                Function1 onPage = OrdersPageSource.this.getOnPage();
                if (onPage != null) {
                    onPage.invoke(Integer.valueOf(current + 1));
                }
                            return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, dp(40), 1.0f);
        layoutParams.setMarginStart(dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(pagerButton, layoutParams);
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    private final View pagerButton(String label, final boolean enabled, final Function0 tap) {
        TextView textView = new TextView(getContext());
        textView.setText(label);
        textView.setTextSize(13.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setGravity(17);
        ProfilePage.Companion companion = ProfilePage.Companion;
        textView.setTextColor(enabled ? companion.getINK() : companion.getMUTED());
        textView.setBackground(block(enabled ? -1 : -920071, 12.0f));
        textView.setEnabled(enabled);
        textView.setAlpha(enabled ? 1.0f : 0.6f);
        textView.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                OrdersPage.pagerButton$lambda$17$lambda$16(enabled, tap, view);
            }
        });
        return textView;
    }

        public static final void pagerButton$lambda$17$lambda$16(boolean z, Function0 tap, View view) {
        Intrinsics.checkNotNullParameter(tap, "$tap");
        if (z) {
            tap.invoke();
        }
    }

    private final View adminCards(List<OrdersPage.AdminAssignment> rows) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        for (OrdersPage.AdminAssignment adminAssignment : rows) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(1);
            linearLayout2.setBackground(block(-1, 16.0f));
            linearLayout2.setPadding(dp(16), dp(16), dp(16), dp(16));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(12);
            linearLayout2.setLayoutParams(layoutParams);
            int ink = ProfilePage.Companion.getINK();
            String clean = RiderName.INSTANCE.clean(adminAssignment.getCustomerName());
            if (clean == null) {
                clean = "عميل";
            }
            String clean2 = RiderName.INSTANCE.clean(adminAssignment.getReference());
            if (clean2 == null) {
                clean2 = "بدون مرجع";
            }
            linearLayout2.addView(txt(17.0f, ink, clean + " · " + clean2, true));
            String notice = adminAssignment.getNotice();
            if (notice != null) {
                TextView txt$default = txt$default((OrdersPage) this, 13.0f, -6668022, notice, false, 8, null);
                txt$default.setPadding(dp(12), dp(10), dp(12), dp(10));
                txt$default.setBackground(block(-3096, 10.0f));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = dp(6);
                txt$default.setLayoutParams(layoutParams2);
                linearLayout2.addView(txt$default);
            }
            TextView txt$default2 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getMUTED(), "قرار إداري فقط. لا يثبت استلام بضاعة أو تحصيلًا أو أجرًا.", false, 8, null);
            txt$default2.setPadding(0, dp(6), 0, 0);
            linearLayout2.addView(txt$default2);
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private final List<View> warehouseCards(List<OrdersPage.Order> rows) {
        List<OrdersPage.Order> list = rows;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (final OrdersPage.Order order : list) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            linearLayout.setBackground(block(-1, 16.0f));
            linearLayout.setPadding(dp(14), dp(14), dp(14), dp(14));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(12);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setClickable(true);
            linearLayout.setOnClickListener(new View.OnClickListener() { 
                @Override
                public final void onClick(View view) {
                    warehouseCards$lambda$31$lambda$28$lambda$27(order, (OrdersPage) OrdersPageSource.this, view);
                }
            });
            int ink = ProfilePage.Companion.getINK();
            String clean = RiderName.INSTANCE.clean(order.getCustomerName());
            if (clean == null) {
                clean = "عميل";
            }
            String clean2 = RiderName.INSTANCE.clean(order.getReference());
            if (clean2 == null) {
                clean2 = "بدون مرجع";
            }
            linearLayout.addView(txt(16.0f, ink, clean + " · " + clean2, true));
            TextView txt$default = txt$default((OrdersPage) this, 13.0f, ProfilePage.Companion.getINK(), "مكلف لك اليوم. بانتظار تأكيد الإدارة للاستلام الفعلي من المخزن.", false, 8, null);
            txt$default.setPadding(0, dp(6), 0, 0);
            linearLayout.addView(txt$default);
            TextView txt$default2 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getMUTED(), "الموقع والعنوان متاحان على الخريطة، لكن لا تسجل تسليمًا أو تحصيلًا قبل تأكيد الإدارة. لا يحتاج الأمر أي إجراء منك.", false, 8, null);
            txt$default2.setPadding(0, dp(6), 0, 0);
            linearLayout.addView(txt$default2);
            arrayList.add(linearLayout);
        }
        return arrayList;
    }

        public static final void warehouseCards$lambda$31$lambda$28$lambda$27(OrdersPage.Order o, OrdersPage this$0, View view) {
        String str;
        Intrinsics.checkNotNullParameter(o, "$o");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String id = o.getId();
        Long version = o.getVersion();
        if (version == null || (str = version.toString()) == null) {
            str = "-";
        }
        Log.i("RiderOrders", "warehouse-card tap id=" + id + " version=" + str);
        Function1 function1 = ((OrdersPageSource) this$0).onWarehouseReceive;
        if (function1 != null) {
            function1.invoke(o);
        }
    }

    static /* synthetic */ TextView txt$default(OrdersPage ordersPage, float f, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = "";
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return ((OrdersPageSource) ordersPage).txt(f, i, str, z);
    }

    private final TextView txt(float size, int color, String text, boolean bold) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextSize(size);
        Typefaces typefaces = Typefaces.INSTANCE;
        textView.setTypeface(bold ? typefaces.bold() : typefaces.regular());
        textView.setTextColor(color);
        textView.setGravity(5);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    private final GradientDrawable block(int color, float radius) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp((int) radius));
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    private final View header() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(48)));
        frameLayout.setBackgroundColor(-35818);
        TextView txt = txt(19.0f, -1, "الطلبات", true);
        txt.setGravity(17);
        frameLayout.addView(txt, new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(frameLayout.getContext());
        textView.setText("→");
        textView.setTextSize(22.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackground(null);
        textView.setClickable(true);
        textView.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                header$lambda$38$lambda$36$lambda$35((OrdersPage) OrdersPageSource.this, view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(44), dp(44));
        layoutParams.gravity = 21;
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(textView, layoutParams);
        return frameLayout;
    }

        public static final void header$lambda$38$lambda$36$lambda$35(OrdersPage this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = ((OrdersPageSource) this$0).onBack;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View filterRow(OrdersPage.Filter current) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        int i = -1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(8);
        linearLayout.setLayoutParams(layoutParams);
        OrdersPage.Filter[] values = OrdersPage.Filter.values();
        int length = values.length;
        int i2 = 0;
        while (i2 < length) {
            final OrdersPage.Filter filter = values[i2];
            boolean z = filter == current;
            if (!z) {
                i = ProfilePage.Companion.getINK();
            }
            TextView txt = txt(13.0f, i, filter.getLabel(), true);
            txt.setGravity(17);
            ProfilePage.Companion companion = ProfilePage.Companion;
            txt.setBackground(block(z ? companion.getORANGE() : companion.getFIELD_BG(), 12.0f));
            txt.setPadding(dp(12), dp(10), dp(12), dp(10));
            txt.setClickable(true);
            txt.setOnClickListener(new View.OnClickListener() { 
                @Override
                public final void onClick(View view) {
                    filterRow$lambda$44$lambda$42$lambda$41((OrdersPage) OrdersPageSource.this, filter, view);
                }
            });
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginEnd(dp(6));
            setMinimumHeight(dp(44));
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(txt, layoutParams2);
            i2++;
            i = -1;
        }
        TextView txt2 = txt(13.0f, ProfilePage.Companion.getINK(), "تحديث", true);
        txt2.setGravity(17);
        txt2.setBackground(block(ProfilePage.Companion.getFIELD_BG(), 12.0f));
        txt2.setPadding(dp(12), dp(10), dp(12), dp(10));
        txt2.setClickable(true);
        txt2.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                filterRow$lambda$46$lambda$45((OrdersPage) OrdersPageSource.this, view);
            }
        });
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        setMinimumHeight(dp(44));
        Unit unit2 = Unit.INSTANCE;
        linearLayout.addView(txt2, layoutParams3);
        return linearLayout;
    }

        public static final void filterRow$lambda$44$lambda$42$lambda$41(OrdersPage this$0, OrdersPage.Filter filter, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(filter, "$filter");
        Function1 function1 = ((OrdersPageSource) this$0).onFilter;
        if (function1 != null) {
            function1.invoke(filter);
        }
    }

        public static final void filterRow$lambda$46$lambda$45(OrdersPage this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view != null) {
            view.setRotation(0);
            view.animate().rotation(360.0f).setDuration(800L).start();
        }
        Function0 function0 = ((OrdersPageSource) this$0).onRefresh;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View weekNav(final Calendar view) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(44));
        layoutParams.topMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(weekNav$arrow((OrdersPage) this, R.drawable.ic_chevron_right, "الأسبوع السابق", new Function0() { 
                        
            
                        public Object invoke() {
                Calendar shiftDays;
                OrdersPageSource ordersPage = OrdersPageSource.this;
                shiftDays = ordersPage.shiftDays(view, -7);
                ordersPage.goToDay(shiftDays);
                            return Unit.INSTANCE;
            }
        }), new LinearLayout.LayoutParams(dp(64), -1));
        TextView txt = txt(13.0f, ProfilePage.Companion.getINK(), "اليوم", true);
        txt.setGravity(17);
        txt.setBackground(block(-1, 12.0f));
        txt.setPadding(dp(12), 0, dp(12), 0);
        txt.setClickable(true);
        txt.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view2) {
                weekNav$lambda$53$lambda$52((OrdersPage) OrdersPageSource.this, view2);
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams2.setMarginStart(dp(10));
        layoutParams2.setMarginEnd(dp(10));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(txt, layoutParams2);
        linearLayout.addView(weekNav$arrow((OrdersPage) this, R.drawable.ic_chevron_left, "الأسبوع التالي", new Function0() { 
                        
            
                        public Object invoke() {
                Calendar shiftDays;
                OrdersPageSource ordersPage = OrdersPageSource.this;
                shiftDays = ordersPage.shiftDays(view, 7);
                ordersPage.goToDay(shiftDays);
                            return Unit.INSTANCE;
            }
        }), new LinearLayout.LayoutParams(dp(64), -1));
        return linearLayout;
    }

    private static final View weekNav$arrow(OrdersPage ordersPage, int i, String str, final Function0 function0) {
        ImageView imageView = new ImageView(ordersPage.getContext());
        imageView.setImageResource(i);
        imageView.setColorFilter(ProfilePage.Companion.getINK());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setBackground(((OrdersPageSource) ordersPage).block(-1, 12.0f));
        imageView.setContentDescription(str);
        imageView.setClickable(true);
        imageView.setFocusable(true);
        imageView.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                weekNav$arrow$lambda$51$lambda$50(function0, view);
            }
        });
        return imageView;
    }

        public static final void weekNav$arrow$lambda$51$lambda$50(Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

        public static final void weekNav$lambda$53$lambda$52(OrdersPage this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        ((OrdersPageSource) this$0).goToDay(calendar);
    }

    private final View dateRow(Calendar view) {
        final Calendar calendar = view == null ? Calendar.getInstance() : view;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        TextView txt$default = txt$default((OrdersPage) this, 14.0f, ProfilePage.Companion.getMUTED(), this.MONTH_NAMES[RangesKt.coerceIn(calendar.get(2), 0, 11)] + " " + calendar.get(1), false, 8, null);
        txt$default.setGravity(16);
        linearLayout.addView(txt$default, new LinearLayout.LayoutParams(0, dp(44), 1.0f));
        TextView txt = txt(14.0f, ProfilePage.Companion.getINK(), calendar.get(5) + " " + this.MONTH_NAMES[RangesKt.coerceIn(calendar.get(2), 0, 11)] + " " + calendar.get(1), true);
        txt.setGravity(17);
        txt.setBackground(block(-1, 12.0f));
        txt.setPadding(dp(10), 0, dp(10), 0);
        txt.setClickable(true);
        txt.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view2) {
                dateRow$lambda$59$lambda$58((OrdersPage) OrdersPageSource.this, calendar, view2);
            }
        });
        linearLayout.addView(txt, new LinearLayout.LayoutParams(dp(160), dp(44)));
        return linearLayout;
    }

        public static final void dateRow$lambda$59$lambda$58(OrdersPage this$0, Calendar calendar, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(calendar);
        ((OrdersPageSource) this$0).openDatePicker(calendar);
    }

    private final void openDatePicker(Calendar current) {
        if (getContext() instanceof Activity) {
            new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() { 
                @Override
                public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                    openDatePicker$lambda$61((OrdersPage) OrdersPageSource.this, datePicker, i, i2, i3);
                }
            }, current.get(1), current.get(2), current.get(5)).show();
        }
    }

        public static final void openDatePicker$lambda$61(OrdersPage this$0, DatePicker datePicker, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3, 12, 0, 0);
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        ((OrdersPageSource) this$0).goToDay(calendar);
    }

        public final Calendar shiftDays(Calendar from, int days) {
        Object clone = from != null ? from.clone() : null;
        Calendar calendar = clone instanceof Calendar ? (Calendar) clone : null;
        if (calendar == null) {
            calendar = Calendar.getInstance();
        }
        calendar.set(11, 12);
        calendar.add(5, days);
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        return calendar;
    }

                    private final View weekStrip(Calendar weekStart, Map<String, Integer> counts) {
        Calendar calendar;
        int ink;
        int i;
        GradientDrawable gradientDrawable;
        int i2 = 12;
        int i3 = 0;
        if (weekStart == null) {
            calendar = Calendar.getInstance();
            calendar.set(11, 12);
            calendar.set(12, 0);
        } else {
            calendar = weekStart;
        }
        Object clone = calendar.clone();
        Intrinsics.checkNotNull(clone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) clone;
        int i4 = 7;
        int i5 = 5;
        calendar2.add(5, (-calendar2.get(7)) % 7);
        String[] strArr = this.DAY_NAMES;
        Calendar calendar3 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)");
        String dayKey = dayKey(calendar3);
        int dp = dp(72);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int r4 = 1;
        linearLayout.setLayoutDirection(1);
        int i6 = 4;
        linearLayout.setTextDirection(4);
        linearLayout.setWeightSum(7.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp);
        layoutParams.topMargin = dp(10);
        linearLayout.setLayoutParams(layoutParams);
        int i7 = 0;
        while (i7 < i4) {
            Object clone2 = calendar2.clone();
            Intrinsics.checkNotNull(clone2, "null cannot be cast to non-null type java.util.Calendar");
            final Calendar calendar4 = (Calendar) clone2;
            calendar4.add(i5, i7);
            String dayKey2 = dayKey(calendar4);
            boolean areEqual = Intrinsics.areEqual(dayKey2, dayKey);
            int i8 = (weekStart == null || !Intrinsics.areEqual(dayKey2, dayKey(weekStart))) ? i3 : r4;
            if (i8 != 0) {
                i = dp;
                ink = -1;
            } else {
                ink = ProfilePage.Companion.getINK();
                i = dp;
            }
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(r4);
            linearLayout2.setLayoutDirection(r4);
            linearLayout2.setGravity(17);
            if (i8 != 0) {
                gradientDrawable = block(ProfilePage.Companion.getORANGE(), 12.0f);
            } else {
                gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(i3);
                gradientDrawable.setCornerRadius(dp(i2));
                gradientDrawable.setColor(ProfilePage.Companion.getFIELD_BG());
                if (areEqual) {
                    gradientDrawable.setStroke(dp(r4), ProfilePage.Companion.getORANGE());
                }
            }
            linearLayout2.setBackground(gradientDrawable);
            linearLayout2.setPadding(dp(2), dp(i6), dp(2), dp(i6));
            linearLayout2.setClickable(r4 != 0);
            linearLayout2.setContentDescription(strArr[RangesKt.coerceIn(calendar4.get(7) - r4, 0, 6)] + " " + dayKey2);
            linearLayout2.setOnClickListener(new View.OnClickListener() { 
                @Override
                public final void onClick(View view) {
                    weekStrip$lambda$70$lambda$69((OrdersPage) OrdersPageSource.this, calendar4, view);
                }
            });
            int i9 = i7;
            int i10 = i6;
            LinearLayout linearLayout3 = linearLayout;
            int i11 = i;
            TextView txt$default = txt$default((OrdersPage) this, 9.5f, ink, strArr[RangesKt.coerceIn(calendar4.get(7) - r4, 0, 6)], false, 8, null);
            txt$default.setGravity(17);
            linearLayout2.addView(txt$default);
            int i12 = ink;
            TextView txt = txt(14.0f, i12, String.valueOf(calendar4.get(5)), true);
            txt.setGravity(17);
            linearLayout2.addView(txt);
            Integer num = counts.get(dayKey2);
            i5 = 5;
            TextView txt$default2 = txt$default((OrdersPage) this, 10.5f, i12, String.valueOf(num != null ? num.intValue() : 0), false, 8, null);
            txt$default2.setGravity(17);
            linearLayout2.addView(txt$default2);
            linearLayout3.addView(linearLayout2, new LinearLayout.LayoutParams(0, i11, 1.0f));
            linearLayout = linearLayout3;
            i3 = 0;
            r4 = 1;
            dp = i11;
            i6 = i10;
            i2 = 12;
            i4 = 7;
            i7 = i9 + 1;
        }
        return linearLayout;
    }

        public static final void weekStrip$lambda$70$lambda$69(OrdersPage this$0, Calendar day, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(day, "$day");
        ((OrdersPageSource) this$0).goToDay(day);
    }

    private final String dayKey(Calendar day) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(day.get(1)), Integer.valueOf(day.get(2) + 1), Integer.valueOf(day.get(5))}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final View searchField(String query) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(block(ProfilePage.Companion.getFIELD_BG(), 12.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(48));
        layoutParams.topMargin = dp(10);
        frameLayout.setLayoutParams(layoutParams);
        final TextView txt$default = txt$default((OrdersPage) this, 13.5f, ProfilePage.Companion.getSECTION(), "ابحث بالاسم أو المرجع أو العنوان", false, 8, null);
        txt$default.setGravity(21);
        txt$default.setPadding(dp(12), 0, dp(12), 0);
        String str = query;
        txt$default.setVisibility(str.length() == 0 ? 0 : 8);
        EditText editText = new EditText(getContext());
        editText.setBackgroundColor(0);
        editText.setTextColor(ProfilePage.Companion.getINK());
        editText.setText(str);
        editText.setTextSize(13.5f);
        editText.setTypeface(Typefaces.INSTANCE.regular());
        editText.setGravity(21);
        editText.setTextDirection(4);
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        editText.setPadding(dp(12), 0, dp(12), 0);
        editText.addTextChangedListener(new TextWatcher() { 
            @Override
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override
            public void onTextChanged(CharSequence s, int a, int b, int c) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                Editable editable = s;
                txt$default.setVisibility((editable == null || editable.length() == 0) ? 0 : 8);
            }
        });
        frameLayout.addView(txt$default, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    private final View caption(OrdersPage.Filter filter, List<OrdersPage.Order> orders, Calendar base) {
        String str;
        int i;
        int i2;
        Calendar calendar = base == null ? Calendar.getInstance() : base;
        if (filter == OrdersPage.Filter.ACTIVE) {
            str = "الأوردرات النشطة";
        } else {
            str = this.DAY_NAMES[RangesKt.coerceIn(calendar.get(7) - 1, 0, 6)] + " " + calendar.get(5) + " " + this.MONTH_NAMES[RangesKt.coerceIn(calendar.get(2), 0, 11)];
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(28));
        layoutParams.topMargin = dp(12);
        layoutParams.bottomMargin = dp(8);
        frameLayout.setLayoutParams(layoutParams);
        TextView txt = txt(13.0f, ProfilePage.Companion.getINK(), str, true);
        txt.setGravity(5);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 5;
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(txt, layoutParams2);
        List<OrdersPage.Order> list = orders;
        boolean z = list instanceof Collection;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((OrdersPage.Order) it.next()).getAdjustment() == null && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z && list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = list.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((OrdersPage.Order) it2.next()).getAdjustment() != null && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String[] strArr = new String[2];
        strArr[0] = (i > 0 || i2 == 0) ? i + " أوردر" : null;
        strArr[1] = i2 > 0 ? i2 + " قيود تسوية" : null;
        String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
        if (!orders.isEmpty()) {
            TextView txt$default = txt$default((OrdersPage) this, 12.0f, ProfilePage.Companion.getMUTED(), joinToString$default, false, 8, null);
            txt$default.setGravity(3);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
            layoutParams3.gravity = 3;
            Unit unit2 = Unit.INSTANCE;
            frameLayout.addView(txt$default, layoutParams3);
        }
        return frameLayout;
    }

    private final View card(final OrdersPage.Order order) {
        String str;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(-1, 16.0f));
        linearLayout.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(12);
        linearLayout.setLayoutParams(layoutParams);
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            if (order.getDone()) {
                String clean2 = RiderName.INSTANCE.clean(order.getReference());
                if (clean2 == null) {
                    clean2 = "بدون مرجع";
                }
                clean = "طلب " + clean2;
            } else {
                clean = "عميل";
            }
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setClickable(true);
        linearLayout2.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                card$lambda$89$lambda$88((OrdersPage) OrdersPageSource.this, order, view);
            }
        });
        Integer num = this.lastNumbers.get(order.getId());
        if (num != null) {
            int intValue = num.intValue();
            TextView textView = new TextView(getContext());
            textView.setText(String.valueOf(intValue));
            textView.setTextSize(14.0f);
            textView.setTypeface(Typefaces.INSTANCE.bold());
            textView.setTextColor(-1);
            textView.setGravity(17);
            textView.setBackground(block(-890341, 999.0f));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(26), dp(26));
            layoutParams2.setMarginEnd(dp(8));
            textView.setLayoutParams(layoutParams2);
            linearLayout2.addView(textView);
        }
        linearLayout2.addView(txt(17.0f, ProfilePage.Companion.getINK(), clean, true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        Pair pair = this.lastTravel.get(order.getId());
        if (pair != null && (!StringsKt.isBlank((String) pair.getFirst())) && !Intrinsics.areEqual(pair.getFirst(), "—")) {
            linearLayout2.addView(txt(13.0f, ProfilePage.Companion.getMUTED(), (String) pair.getFirst(), true));
            TextView txt$default = txt$default((OrdersPage) this, 13.0f, ProfilePage.Companion.getMUTED(), (String) pair.getSecond(), false, 8, null);
            txt$default.setPadding(dp(8), 0, dp(8), 0);
            linearLayout2.addView(txt$default);
        }
        linearLayout.addView(linearLayout2);
        if (order.getDone()) {
            str = "تم التسليم";
        } else if (Intrinsics.areEqual(order.getJobKind(), "return_pickup")) {
            str = "بانتظار الاستلام من العميل";
        } else {
            str = Intrinsics.areEqual(order.getJobKind(), "exchange") ? "تبديل: تسليم البديل واستلام المرتجع" : "بانتظار التسليم";
        }
        TextView txt$default2 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getMUTED(), str, false, 8, null);
        txt$default2.setPadding(0, dp(6), 0, 0);
        linearLayout.addView(txt$default2);
        String shortRef = Assignments.shortRef(RiderName.INSTANCE.clean(order.getReference()), order.getInvoiceNo());
        if (shortRef == null) {
            shortRef = "بدون مرجع";
        }
        TextView txt$default3 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getMUTED(), "مرجع الأوردر: " + shortRef, false, 8, null);
        txt$default3.setPadding(0, dp(6), 0, 0);
        linearLayout.addView(txt$default3);
        int muted = ProfilePage.Companion.getMUTED();
        String clean3 = RiderName.INSTANCE.clean(order.getZoneName());
        if (clean3 == null) {
            clean3 = "بدون زون";
        }
        TextView txt$default4 = txt$default((OrdersPage) this, 12.5f, muted, "الزون: " + clean3, false, 8, null);
        txt$default4.setPadding(0, dp(4), 0, 0);
        linearLayout.addView(txt$default4);
        String clean4 = RiderName.INSTANCE.clean(order.getDoneAtText());
        if (clean4 != null) {
            TextView txt$default5 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getMUTED(), clean4, false, 8, null);
            txt$default5.setPadding(0, dp(4), 0, 0);
            linearLayout.addView(txt$default5);
            String clean5 = RiderName.INSTANCE.clean(order.getPhone());
            if (clean5 != null) {
                TextView txt$default6 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getINK(), clean5, false, 8, null);
                txt$default6.setPadding(0, dp(8), 0, 0);
                linearLayout.addView(txt$default6);
            }
        }
        if (!order.getDone()) {
            String[] strArr = new String[3];
            strArr[0] = RiderName.INSTANCE.clean(order.getAddress());
            String clean6 = RiderName.INSTANCE.clean(order.getBuilding());
            strArr[1] = clean6 != null ? "عمارة " + clean6 : null;
            String clean7 = RiderName.INSTANCE.clean(order.getApartment());
            strArr[2] = clean7 != null ? "شقة " + clean7 : null;
            String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "، ", null, null, 0, null, null, 62, null);
            if (StringsKt.isBlank(joinToString$default)) {
                joinToString$default = "العنوان غير متاح";
            }
            TextView txt$default7 = txt$default((OrdersPage) this, 13.0f, ProfilePage.Companion.getINK(), joinToString$default, false, 8, null);
            txt$default7.setPadding(0, dp(6), 0, 0);
            linearLayout.addView(txt$default7);
            String clean8 = RiderName.INSTANCE.clean(order.getOrderDetails());
            if (clean8 != null) {
                TextView txt$default8 = txt$default((OrdersPage) this, 13.0f, ProfilePage.Companion.getINK(), clean8, false, 8, null);
                txt$default8.setPadding(0, dp(6), 0, 0);
                linearLayout.addView(txt$default8);
            }
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutDirection(1);
        linearLayout3.setPadding(0, dp(10), 0, 0);
        String str2 = order.getDone() ? "تم تحصيله" : "المطلوب من العميل";
        String customerDue = order.getCustomerDue();
        if (customerDue == null) {
            customerDue = "غير متحقق";
        }
        linearLayout3.addView(fact(str2, customerDue), new LinearLayout.LayoutParams(0, -2, 1.5f));
        String courierFee = order.getCourierFee();
        View fact = fact("أجرة مشوارك", courierFee != null ? courierFee : "غير متحقق");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.setMarginStart(dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout3.addView(fact, layoutParams3);
        linearLayout.addView(linearLayout3);
        if (!order.getDone()) {
            String note = note(order);
            if (note != null) {
                TextView txt = txt(12.5f, ProfilePage.Companion.getINK(), note, true);
                txt.setPadding(0, dp(8), 0, 0);
                linearLayout.addView(txt);
            }
            if (order.getLat() == null || order.getLng() == null) {
                TextView txt$default9 = txt$default((OrdersPage) this, 12.5f, NavStyle.STATUS_AMBER, "الموقع غير محدد. تواصل مع الإدارة قبل التوجّه.", false, 8, null);
                txt$default9.setPadding(0, dp(8), 0, 0);
                linearLayout.addView(txt$default9);
            }
            LinearLayout linearLayout4 = new LinearLayout(getContext());
            linearLayout4.setOrientation(0);
            linearLayout4.setLayoutDirection(1);
            linearLayout4.setPadding(0, dp(10), 0, 0);
            if (order.getLat() != null && order.getLng() != null) {
                linearLayout4.addView(primary("على الخريطة", new Function0() { 
                                        
                    
                                        public Object invoke() {
                        Function1 onMapOrder = OrdersPageSource.this.getOnMapOrder();
                        if (onMapOrder != null) {
                            onMapOrder.invoke(order.getId());
                        }
                                            return Unit.INSTANCE;
                    }
                }), new LinearLayout.LayoutParams(0, dp(42), 1.0f));
            }
            final String clean9 = RiderName.INSTANCE.clean(order.getPhone());
            if (clean9 != null) {
                View primary = primary("اتصال", new Function0() { 
                                        
                    
                                        public Object invoke() {
                        Function1 onCallOrder = OrdersPageSource.this.getOnCallOrder();
                        if (onCallOrder != null) {
                            onCallOrder.invoke(clean9);
                        }
                                            return Unit.INSTANCE;
                    }
                });
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, dp(42), 1.0f);
                layoutParams4.setMarginStart(dp(8));
                Unit unit2 = Unit.INSTANCE;
                linearLayout4.addView(primary, layoutParams4);
                View primary2 = primary("واتساب", new Function0() { 
                                        
                    
                                        public Object invoke() {
                        Function1 onWhatsAppOrder = OrdersPageSource.this.getOnWhatsAppOrder();
                        if (onWhatsAppOrder != null) {
                            onWhatsAppOrder.invoke(clean9);
                        }
                                            return Unit.INSTANCE;
                    }
                });
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, dp(42), 1.0f);
                layoutParams5.setMarginStart(dp(8));
                Unit unit3 = Unit.INSTANCE;
                linearLayout4.addView(primary2, layoutParams5);
            }
            if (linearLayout4.getChildCount() > 0) {
                linearLayout.addView(linearLayout4);
            }
        }
        return linearLayout;
    }

        public static final void card$lambda$89$lambda$88(OrdersPage this$0, OrdersPage.Order order, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(order, "$order");
        boolean z = !Intrinsics.areEqual(((OrdersPageSource) this$0).openId, order.getId());
        ((OrdersPageSource) this$0).openId = z ? order.getId() : null;
        Log.i("RiderOrders", "order-open id=" + order.getId() + " expanded=" + z);
        Function1 function1 = ((OrdersPageSource) this$0).onOpenOrder;
        if (function1 != null) {
            function1.invoke(order.getId());
        }
        ((OrdersPageSource) this$0).redraw();
    }

    private final String note(OrdersPage.Order order) {
        String str;
        String str2 = Intrinsics.areEqual(order.getJobKind(), "return_pickup") ? "تستلم الأوردر من العميل (استلام مرتجع). " : "";
        Long dueMinor = order.getDueMinor();
        if (dueMinor == null) {
            return str2.concat("المبلغ المطلوب غير متحقق. حدّث الطلب قبل التسليم.");
        }
        if (dueMinor.longValue() == 0) {
            if (Intrinsics.areEqual(order.getPaymentMode(), "prepaid_company") && Intrinsics.areEqual(order.getJobKind(), "return_pickup")) {
                return str2.concat("لا تحصّل شيئًا من العميل — الشحن على الشركة.");
            }
            if (Intrinsics.areEqual(order.getPaymentMode(), "prepaid_company")) {
                return str2.concat("لا تحصّل شيئًا من العميل — مدفوع مسبقًا للشركة.");
            }
            return str2.concat("لا تحصّل شيئًا من العميل.");
        }
        String customerDue = order.getCustomerDue();
        if (customerDue == null) {
            customerDue = "غير متحقق";
        }
        if (Intrinsics.areEqual(order.getJobKind(), "return_pickup")) {
            str = " (شحن الرحلة).";
        } else if (Intrinsics.areEqual(order.getPaymentMode(), "mixed_company")) {
            str = " (الباقي بعد دفع جزء مسبقًا للشركة).";
        } else {
            str = Intrinsics.areEqual(order.getJobKind(), "exchange") ? " (مع تسليم البديل واستلام القطعة القديمة من العميلة)." : " (البضاعة + الشحن).";
        }
        return str2 + "تحصّل من العميل: " + customerDue + str;
    }

    private final View primary(String label, final Function0 tap) {
        TextView textView = new TextView(getContext());
        textView.setText(label);
        textView.setTextSize(14.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setBackground(block(-890341, 12.0f));
        textView.setClickable(true);
        textView.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                primary$lambda$115$lambda$114(tap, view);
            }
        });
        return textView;
    }

        public static final void primary$lambda$115$lambda$114(Function0 tap, View view) {
        Intrinsics.checkNotNullParameter(tap, "$tap");
        tap.invoke();
    }

    private final View adjustmentCard(OrdersPage.Adjustment adjustment) {
        String str;
        String str2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(-1, 16.0f));
        linearLayout.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(12);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(txt(15.5f, ProfilePage.Companion.getINK(), adjustment.getSettlement() ? "تسوية رصيد سابق" : "قيد تسوية أجر", true));
        String clean = RiderName.INSTANCE.clean(adjustment.getOriginalReference());
        if (clean != null) {
            String clean2 = RiderName.INSTANCE.clean(adjustment.getOriginalCustomer());
            int muted = ProfilePage.Companion.getMUTED();
            if (clean2 == null || (str2 = " · " + clean2) == null) {
                str2 = "";
            }
            TextView txt$default = txt$default((OrdersPage) this, 12.5f, muted, "الطلب الأصلي: " + clean + str2, false, 8, null);
            txt$default.setPadding(0, dp(6), 0, 0);
            linearLayout.addView(txt$default);
        }
        TextView txt$default2 = txt$default((OrdersPage) this, 12.5f, ProfilePage.Companion.getMUTED(), adjustment.getDateText(), false, 8, null);
        txt$default2.setPadding(0, dp(4), 0, 0);
        linearLayout.addView(txt$default2);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setPadding(0, dp(10), 0, 0);
        if (adjustment.getSettlement()) {
            str = "مبلغ التسوية";
        } else {
            str = StringsKt.contains$default((CharSequence) adjustment.getAmountText(), '-', false, 2, (Object) null) ? "تصحيح بالخصم" : "زيادة";
        }
        linearLayout2.addView(fact(str, adjustment.getAmountText()), new LinearLayout.LayoutParams(0, -2, 1.0f));
        String cashDeltaText = adjustment.getCashDeltaText();
        if (cashDeltaText != null) {
            View fact = fact("تعديل العهدة", cashDeltaText);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams2.setMarginStart(dp(8));
            Unit unit = Unit.INSTANCE;
            linearLayout2.addView(fact, layoutParams2);
        }
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    private final View fact(String label, String value) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(ProfilePage.Companion.getSHIFT_BG(), 12.0f));
        linearLayout.setPadding(dp(10), dp(10), dp(10), dp(10));
        linearLayout.addView(txt$default((OrdersPage) this, 11.5f, ProfilePage.Companion.getSECTION(), label, false, 8, null));
        TextView txt = txt(15.5f, ProfilePage.Companion.getINK(), value, true);
        txt.setPadding(0, dp(4), 0, 0);
        linearLayout.addView(txt);
        return linearLayout;
    }

    private final View errorCard(String reason) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(-1, 16.0f));
        linearLayout.setPadding(dp(14), dp(14), dp(14), dp(14));
        linearLayout.addView(txt(16.0f, ProfilePage.Companion.getINK(), "تعذّر تحميل الطلبات", true));
        TextView txt$default = txt$default((OrdersPage) this, 13.0f, ProfilePage.Companion.getMUTED(), reason, false, 8, null);
        txt$default.setPadding(0, dp(8), 0, 0);
        linearLayout.addView(txt$default);
        return linearLayout;
    }

    private final View emptyCard(OrdersPage.Filter filter) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(-1, 16.0f));
        linearLayout.setPadding(dp(14), dp(14), dp(14), dp(14));
        linearLayout.addView(txt(16.0f, ProfilePage.Companion.getINK(), "لا توجد أوردرات مطابقة", true));
        TextView txt$default = txt$default((OrdersPage) this, 13.0f, ProfilePage.Companion.getMUTED(), filter == OrdersPage.Filter.ACTIVE ? "لا توجد أوردرات نشطة مطابقة للبحث." : "جرّب يومًا آخر أو غيّر البحث.", false, 8, null);
        txt$default.setPadding(0, dp(8), 0, 0);
        linearLayout.addView(txt$default);
        return linearLayout;
    }

    public static final void access$goToDay(OrdersPage self, Calendar day) {
        ((OrdersPageSource) self).goToDay(day);
    }

    public static final Calendar access$shiftDays(OrdersPage self, Calendar from, int days) {
        return ((OrdersPageSource) self).shiftDays(from, days);
    }
}
