package dev.togo.rider.offlinemap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Capsule498;
import dev.togo.rider.offlinemap.CardLong;
import dev.togo.rider.offlinemap.Dropdown;
import dev.togo.rider.offlinemap.EtaFmt;
import dev.togo.rider.offlinemap.OrderCard;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RowTap;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.UiPatch;
import dev.togo.rider.source18419.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class OrdersPeek extends FrameLayout {

    public static final String ARROW = "▼";
    public static final int ARROW_DP = 32;
    public static final int CALL_BG = -15368131;
    public static final int CALL_DP = 48;
    public static final int CALL_RADIUS_DP = 14;
    public static final int CARD = -15656921;
    public static final int GAP_DP = 12;
    public static final int MUTED = -11840157;
    public static final int NUM_DP = 44;
    public static final int NUM_RADIUS_DP = 14;
    public static final int ORANGE = -4046580;
    public static final int PADDING_DP = 12;
    public static final int PAD_DP = 12;
    public static final int ROW_BG = -789258;
    public static final int ROW_GAP_DP = 8;
    public static final int ROW_RADIUS_DP = 18;
    public static final int TEXT = -15656921;
    private final float density;
    private final Dropdown dropdown;
    private final List<TextView> nameViews;
    private final List<TextView> noteViews;
    private Function1 onCall;
    private Function0 onCardLayout;
    private Function1 onNumberTap;
    private Function1 onRowTap;
    private Function1 onWhatsApp;
    private float pillFraction;
    private int startCentrePx;
    private boolean targetOpen;
    private int topPx;

    public final boolean isOutsideCard(float f, float f2) {
        return !this.dropdown.cardContains(f, f2);
    }

    @Override
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = (int) (Resources.getSystem().getDisplayMetrics().heightPixels * 0.55f);
        if (getMeasuredHeight() > i3) {
            setMeasuredDimension(getMeasuredWidth(), i3);
        }
    }

        public OrdersPeek(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        Dropdown dropdown = new Dropdown(context);
        dropdown.setCardPadding(14);
        dropdown.setRadiusDp(22);
        dropdown.setInsetDp(12);
        dropdown.setPointerKind(Dropdown.Pointer.NONE);
        dropdown.setShowBorder(false);
        dropdown.setScrimOn(false);
        dropdown.setDurationMs(400);
        dropdown.setStartScale(0.9f);
        dropdown.setBottomSafety(false);
        this.dropdown = dropdown;
        this.nameViews = new ArrayList();
        this.noteViews = new ArrayList();
        this.startCentrePx = -1;
        this.pillFraction = 0.35f;
        setVisibility(8);
        dropdown.setOnDismiss(new Function0() { 
            
            
                        public Object invoke() {
                OrdersPeek.this.close();
                            return Unit.INSTANCE;
            }
        });
        addView(dropdown, new FrameLayout.LayoutParams(-1, -1));
        dropdown.getList().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { 
            @Override
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                _init_$lambda$2((OrdersPeek) OrdersPeek.this, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        EtaFmt.selfTest();
        setOnLongClickListener(new CardLong());
    }

    private final int dp(int value) {
        return (int) (value * this.density);
    }

    private final void sizeDp(TextView textView, float f) {
        textView.setTextSize(1, UiPatch.sp(f));
    }

    public final Function1 getOnRowTap() {
        return this.onRowTap;
    }

    public final void setOnRowTap(Function1 function1) {
        this.onRowTap = function1;
    }

    public final Function1 getOnNumberTap() {
        return this.onNumberTap;
    }

    public final void setOnNumberTap(Function1 function1) {
        this.onNumberTap = function1;
    }

    public final Function1 getOnCall() {
        return this.onCall;
    }

    public final void setOnCall(Function1 function1) {
        this.onCall = function1;
    }

    public final Function1 getOnWhatsApp() {
        return this.onWhatsApp;
    }

    public final void setOnWhatsApp(Function1 function1) {
        this.onWhatsApp = function1;
    }

    public final List<TextView> getNameViews$app_release() {
        return this.nameViews;
    }

    public final List<TextView> getNoteViews$app_release() {
        return this.noteViews;
    }

    public final List<View> rowViews$app_release() {
        IntRange until = RangesKt.until(0, this.dropdown.getList().getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
        Iterator<Integer> it = until.iterator();
        while (it.hasNext()) {
            arrayList.add(this.dropdown.getList().getChildAt(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    public final Function0 getOnCardLayout() {
        return this.onCardLayout;
    }

    public final void setOnCardLayout(Function0 function0) {
        this.onCardLayout = function0;
    }

    /* renamed from: isTargetOpen, reason: from getter */
    public final boolean isTargetOpen() {
        return this.targetOpen;
    }

    public final int getStartCentrePx() {
        return this.startCentrePx;
    }

    public final void setStartCentrePx(int i) {
        this.startCentrePx = i;
    }

    public final float getPillFraction() {
        return this.pillFraction;
    }

    public final void setPillFraction(float f) {
        this.pillFraction = f;
    }

        public static final void _init_$lambda$2(OrdersPeek this$0, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0 function0 = ((OrdersPeek) this$0).onCardLayout;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void place(int topInsetDp) {
        this.topPx = dp(topInsetDp + 70);
    }

    public final boolean isOpen() {
        return getVisibility() == 0;
    }

    public final int cardBottomPx() {
        if (isOpen()) {
            return this.topPx + this.dropdown.getCard().getHeight();
        }
        return 0;
    }

    public static /* synthetic */ boolean toggle$default(OrdersPeek ordersPeek, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return ordersPeek.toggle(list, z);
    }

    public final boolean toggle(List<OrdersPeek.Row> rows, boolean pending) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        if (this.targetOpen) {
            close();
            return false;
        }
        show(rows, pending);
        return true;
    }

    public static /* synthetic */ void show$default(OrdersPeek ordersPeek, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        ordersPeek.show(list, z);
    }

    public final void show(List<OrdersPeek.Row> rows, boolean pending) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.targetOpen = true;
        this.dropdown.getHeader().removeAllViews();
        this.dropdown.getList().removeAllViews();
        this.nameViews.clear();
        this.noteViews.clear();
        this.dropdown.getHeader().setPadding(dp(4), dp(4), dp(4), 0);
        LinearLayout header = this.dropdown.getHeader();
        TextView textView = new TextView(getContext());
        textView.setText("الأوردرات");
        sizeDp(textView, 20.0f);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(-15656921);
        textView.setVisibility(8);
        header.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        if (pending && rows.isEmpty()) {
            this.dropdown.getList().addView(empty("جارٍ تحميل الطلبات…"));
        } else if (rows.isEmpty()) {
            this.dropdown.getList().addView(empty("لا توجد طلبات متبقية."));
        } else {
            for (OrdersPeek.Row row : rows) {
                LinearLayout list = this.dropdown.getList();
                RowTap rowTap = new RowTap(row);
                View rowView = rowView(row);
                rowView.setOnClickListener(rowTap);
                list.addView(rowView);
            }
        }
        setVisibility(0);
        int i = this.startCentrePx;
        if (i <= 0) {
            i = getWidth() / 2;
        }
        this.dropdown.setScrimTopPx(dp(58));
        this.dropdown.show(this.topPx, i);
        Log.i("RiderOrdersPeek", "peek-open rows=" + rows.size() + " top=" + this.topPx + " pointer=" + i);
    }

    public final void settleForShots$app_release() {
        this.dropdown.settleForShots$app_release();
    }

    public final void close() {
        this.targetOpen = false;
        this.dropdown.hide();
        setVisibility(8);
        Log.i("RiderOrdersPeek", "peek-close");
    }

    public final void setProgress(int percent) {
        Log.i("RiderOrdersPeek", "peek-progress=" + percent + " drawn=false");
    }

    private final View empty(String text) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        sizeDp(textView, 14.0f);
        textView.setTextColor(dev.togo.rider.offlinemap.ProfilePage.MUTED);
        textView.setGravity(17);
        textView.setPadding(dp(12), dp(20), dp(12), dp(20));
        return textView;
    }

    private final String eta(OrdersPeek.Row row) {
        String time = row.getTime();
        String str = null;
        if (time == null || !(!StringsKt.isBlank(time)) || Intrinsics.areEqual(time, "—")) {
            time = null;
        }
        String distance = row.getDistance();
        if (distance != null && (!StringsKt.isBlank(distance))) {
            str = distance;
        }
        if (time == null || str == null) {
            return time == null ? str == null ? row.getNoLocation() ? "بدون موقع" : "" : str : time;
        }
        return time + " · " + str;
    }

    private final View rowView(final OrdersPeek.Row row) {
        String str;
        int intValue;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1709585);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, 0, dp(1), 0, 0);
        linearLayout.setBackground(layerDrawable);
        if (this.dropdown.getList().getChildCount() == 0) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(-1);
            linearLayout.setBackground(gradientDrawable3);
        }
        linearLayout.setPadding(0, dp(8), 0, dp(8));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setClickable(row.getNumber() != null ? true : true);
        row.getNumber();
        linearLayout.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                rowView$lambda$11$lambda$10(row, (OrdersPeek) OrdersPeek.this, view);
            }
        });
        TextView textView = new TextView(getContext());
        Integer number = row.getNumber();
        String str2 = "";
        if (number == null || (str = number.toString()) == null) {
            str = row.getReturnPoint() ? "⚑" : "";
        }
        textView.setText(str);
        sizeDp(textView, 14.0f);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(-1);
        textView.setGravity(17);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(0);
        gradientDrawable4.setCornerRadius(dp(15));
        if (row.getReturnPoint()) {
            intValue = 0;
        } else if (this.dropdown.getList().getChildCount() == 0) {
            intValue = -890341;
        } else {
            Integer zoneColor = Capsule498.zoneColor(row.getId());
            intValue = zoneColor != null ? zoneColor.intValue() : -15656921;
        }
        gradientDrawable4.setColor(intValue);
        textView.setBackground(gradientDrawable4);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(30), dp(30));
        layoutParams2.setMarginEnd(dp(8));
        textView.setLayoutParams(layoutParams2);
        if (row.getNumber() != null) {
            textView.setOnClickListener(new View.OnClickListener() { 
                @Override
                public final void onClick(View view) {
                    rowView$lambda$15$lambda$14(row, (OrdersPeek) OrdersPeek.this, view);
                }
            });
        }
        linearLayout.addView(textView);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(row.getName());
        sizeDp(textView2, 15.0f);
        textView2.setIncludeFontPadding(false);
        textView2.setTypeface(Typefaces.INSTANCE.semiBold());
        textView2.setTextColor(-15656921);
        textView2.setMaxLines(2);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTextDirection(1);
        textView2.setGravity(5);
        textView2.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                rowView$lambda$11$lambda$10(row, (OrdersPeek) OrdersPeek.this, view);
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener() { 
            @Override
            public final void onClick(View view) {
                rowView$lambda$11$lambda$10(row, (OrdersPeek) OrdersPeek.this, view);
            }
        });
        this.nameViews.add(textView2);
        linearLayout2.addView(textView2);
        if (row.getReturnPoint()) {
            String str3 = (String) CollectionsKt.firstOrNull(row.getNotes());
            if (str3 != null) {
                str2 = str3;
            }
        } else {
            str2 = "";
        }
        Iterator it = row.getNotes().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str4 = (String) it.next();
            if (str4.startsWith("بعد ")) {
                str2 = str4;
                break;
            }
        }
        String str5 = str2;
        if (!StringsKt.isBlank(str5)) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(str5);
            sizeDp(textView3, 12.0f);
            textView3.setIncludeFontPadding(false);
            int i = row.getReturnPoint() ? -15656921 : MUTED;
            textView3.setTypeface(Typefaces.INSTANCE.bold());
            if (row.getReturnPoint()) {
                i = -890341;
            } else {
                Iterator it2 = row.getNotes().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((String) it2.next()).startsWith("بعد ")) {
                        i = -2349530;
                        break;
                    }
                }
            }
            textView3.setTextColor(i);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            textView3.setGravity(5);
            textView3.setPadding(0, 0, 0, 0);
            this.noteViews.add(textView3);
            linearLayout2.addView(textView3);
        }
        linearLayout.addView(linearLayout2);
        UiPatch.addTimeDistance((OrdersPeek) this, linearLayout, row);
        final String phone = row.getPhone();
        if (phone != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            gradientDrawable5.setShape(0);
            gradientDrawable5.setCornerRadius(dp(19));
            gradientDrawable5.setColor(-15368131);
            frameLayout.setBackground(gradientDrawable5);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(38), dp(38));
            layoutParams3.setMarginStart(dp(8));
            frameLayout.setLayoutParams(layoutParams3);
            ImageView imageView = new ImageView(frameLayout.getContext());
            imageView.setImageResource(R.drawable.ic_call);
            imageView.setColorFilter(-1);
            imageView.setPadding(dp(9), dp(9), dp(9), dp(9));
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(dp(38), dp(38)));
            frameLayout.setOnClickListener(new View.OnClickListener() { 
                @Override
                public final void onClick(View view) {
                    rowView$lambda$24$lambda$23$lambda$22(phone, (OrdersPeek) OrdersPeek.this, view);
                }
            });
            linearLayout.addView(frameLayout);
        }
        return linearLayout;
    }

        public static final void rowView$lambda$11$lambda$10(OrdersPeek.Row row, OrdersPeek this$0, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullParameter(row, "$row");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i("RiderOrdersPeek", "peek-row id=" + row.getId());
        String id = row.getId();
        Function1 function1 = ((OrdersPeek) this$0).onRowTap;
        if (function1 != null) {
            function1.invoke(row.getId());
        }
        OrderCard.showById(context, id);
    }

        public static final void rowView$lambda$15$lambda$14(OrdersPeek.Row row, OrdersPeek this$0, View view) {
        Intrinsics.checkNotNullParameter(row, "$row");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i("RiderOrdersPeek", "peek-number value=" + row.getNumber() + " id=" + row.getId());
        Function1 function1 = ((OrdersPeek) this$0).onNumberTap;
        if (function1 != null) {
            function1.invoke(row.getId());
        }
    }

        public static final void rowView$lambda$24$lambda$23$lambda$22(String phone, OrdersPeek this$0, View view) {
        Intrinsics.checkNotNullParameter(phone, "$phone");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i("RiderOrdersPeek", "peek-call phone=" + phone);
        Function1 function1 = ((OrdersPeek) this$0).onCall;
        if (function1 != null) {
            function1.invoke(phone);
        }
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.OrdersPeek بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.OrdersPeek.Companion Companion = new dev.togo.rider.offlinemap.OrdersPeek.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    public static final class Companion {

        private Companion() {
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
    }
    public static final class Row {

        protected final String id;
        protected final Integer number;
        protected final String name;
        protected final String time;
        protected final String distance;
        protected final String phone;
        protected final boolean noLocation;
        protected final List notes;
        protected final boolean returnPoint;

        public Row(String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, List notes, boolean returnPoint) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(notes, "notes");
            this.id = id;
            this.number = number;
            this.name = name;
            this.time = time;
            this.distance = distance;
            this.phone = phone;
            this.noLocation = noLocation;
            this.notes = notes;
            this.returnPoint = returnPoint;
        }

        public final String getId() { return id; }
        public final String component1() { return id; }
        public final Integer getNumber() { return number; }
        public final Integer component2() { return number; }
        public final String getName() { return name; }
        public final String component3() { return name; }
        public final String getTime() { return time; }
        public final String component4() { return time; }
        public final String getDistance() { return distance; }
        public final String component5() { return distance; }
        public final String getPhone() { return phone; }
        public final String component6() { return phone; }
        public final boolean getNoLocation() { return noLocation; }
        public final boolean component7() { return noLocation; }
        public final List getNotes() { return notes; }
        public final List component8() { return notes; }
        public final boolean getReturnPoint() { return returnPoint; }
        public final boolean component9() { return returnPoint; }
        public final OrdersPeek.Row copy(String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, List notes, boolean returnPoint) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(notes, "notes");
            return new OrdersPeek.Row(id, number, name, time, distance, phone, noLocation, notes, returnPoint);
        }

        public static OrdersPeek.Row copy$default(OrdersPeek.Row self, String id, Integer number, String name, String time, String distance, String phone, boolean noLocation, List notes, boolean returnPoint,
                int mask, Object marker) {
            if ((mask & 1) != 0) id = self.id;
            if ((mask & 2) != 0) number = self.number;
            if ((mask & 4) != 0) name = self.name;
            if ((mask & 8) != 0) time = self.time;
            if ((mask & 16) != 0) distance = self.distance;
            if ((mask & 32) != 0) phone = self.phone;
            if ((mask & 64) != 0) noLocation = self.noLocation;
            if ((mask & 128) != 0) notes = self.notes;
            if ((mask & 256) != 0) returnPoint = self.returnPoint;
            return self.copy(id, number, name, time, distance, phone, noLocation, notes, returnPoint);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof OrdersPeek.Row)) return false;
            OrdersPeek.Row o = (OrdersPeek.Row) other;
            if (!Intrinsics.areEqual(id, o.id)) return false;
            if (!Intrinsics.areEqual(number, o.number)) return false;
            if (!Intrinsics.areEqual(name, o.name)) return false;
            if (!Intrinsics.areEqual(time, o.time)) return false;
            if (!Intrinsics.areEqual(distance, o.distance)) return false;
            if (!Intrinsics.areEqual(phone, o.phone)) return false;
            if (noLocation != o.noLocation) return false;
            if (!Intrinsics.areEqual(notes, o.notes)) return false;
            if (returnPoint != o.returnPoint) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = id.hashCode();
            result = result * 31 + (number != null ? number.hashCode() : 0);
            result = result * 31 + name.hashCode();
            result = result * 31 + (time != null ? time.hashCode() : 0);
            result = result * 31 + (distance != null ? distance.hashCode() : 0);
            result = result * 31 + (phone != null ? phone.hashCode() : 0);
            result = result * 31 + Boolean.hashCode(noLocation);
            result = result * 31 + notes.hashCode();
            result = result * 31 + Boolean.hashCode(returnPoint);
            return result;
        }

        @Override public String toString() {
            return "Row(id=" + id
                + ", number=" + number
                + ", name=" + name
                + ", time=" + time
                + ", distance=" + distance
                + ", phone=" + phone
                + ", noLocation=" + noLocation
                + ", notes=" + notes
                + ", returnPoint=" + returnPoint
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.OrdersPeek.Row
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Row(java.lang.String a0, java.lang.Integer a1, java.lang.String a2, java.lang.String a3, java.lang.String a4, java.lang.String a5, boolean a6, java.util.List a7, boolean a8, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, a2, a3, a4, a5, (mask & 64) != 0 ? false : a6, (mask & 128) != 0 ? kotlin.collections.CollectionsKt.emptyList() : a7, (mask & 256) != 0 ? false : a8);
        }
    }
}
