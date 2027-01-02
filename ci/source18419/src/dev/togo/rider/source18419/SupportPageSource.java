package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Home103;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Partial102;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.Support102;
import dev.togo.rider.offlinemap.Typefaces;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18459: نقل SupportPage وحده (عنقود C5، صفحة الدعم) من smali
 * إلى سورس Java مترجم، نقل حرفي بلا أي تغيير شكل أو أداء أو
 * نص: نفس الثوابت والمقاسات والألوان والنصوص واللوجات وفروع
 * الاختيار/الإجراءات/النموذج/التأكيد. SupportPage في smali
 * غلاف يرث هذا السورس ويحتفظ بالكونستركتور؛ اللامبدات السبع
 * ExternalSynthetic وchooser$1$3$1 اتحذفت وحلّت محلها
 * لامبدا/مجهول Java بنفس السلوك. jadx فكّ الكلاس بنجاح
 * (846 سطرًا) واتحقق ضد smali tree158؛ أُصلحت عيوب jadx:
 * عنوان النموذج (when على kind، الافتراضي إلغاء)، dp(int)
 * يفوّض لـdp(float)، isPageOpen باسمها الأصلي، وparse في
 * cairoShort يبدأ null. سلوكات أصلية محفوظة: list يُضاف في
 * كل render ولا يُملأ أبدًا، وbottomMargin في openOrdersRow
 * على layoutParams غير موجود فلا أثر له، وterms يُحسب
 * ويُسجّل فقط.
 */
public class SupportPageSource extends FrameLayout {
    private final LinearLayout column;
    private String decision;
    private Map<String, String> decisions;
    private final LinearLayout list;
    private final String logTag;
    private Function1 onAskAdjust;
    private Function0 onBack;
    private Function4 onDecide;
    private Function0 onOpenOrders;
    private Function1 onPick;
    private boolean open;
    private List<OrdersPage.Order> orders;
    private String pickedId;
    private boolean stateError;
    private int terms;

    public SupportPageSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.logTag = "RiderSupport";
        this.orders = CollectionsKt.emptyList();
        this.decisions = MapsKt.emptyMap();
        LinearLayout linearLayout = new LinearLayout(context);
        this.column = linearLayout;
        this.list = new LinearLayout(context);
        setVisibility(8);
        setBackgroundColor(ProfilePage.Companion.getBG());
        setLayoutDirection(1);
        linearLayout.setOrientation(1);
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setFillViewport(true);
        scrollView.addView(this.column, new FrameLayout.LayoutParams(-1, -1));
        addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
    }

    public final Function0 getOnBack() {
        return this.onBack;
    }

    public final void setOnBack(Function0 function0) {
        this.onBack = function0;
    }

    public final List<OrdersPage.Order> getOrders() {
        return this.orders;
    }

    public final void setOrders(List<OrdersPage.Order> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.orders = value;
        if (this.open) {
            render();
        }
    }

    public final Function1 getOnPick() {
        return this.onPick;
    }

    public final void setOnPick(Function1 function1) {
        this.onPick = function1;
    }

    public final Function0 getOnOpenOrders() {
        return this.onOpenOrders;
    }

    public final void setOnOpenOrders(Function0 function0) {
        this.onOpenOrders = function0;
    }

    public final Function4 getOnDecide() {
        return this.onDecide;
    }

    public final void setOnDecide(Function4 function4) {
        this.onDecide = function4;
    }

    public final Function1 getOnAskAdjust() {
        return this.onAskAdjust;
    }

    public final void setOnAskAdjust(Function1 function1) {
        this.onAskAdjust = function1;
    }

    public final void open() {
        this.open = true;
        setVisibility(0);
        render();
        Log.i(this.logTag, "support-open orders=" + this.orders.size());
    }

    public final void close() {
        this.open = false;
        setVisibility(8);
    }

    public final boolean isPageOpen() {
        return this.open;
    }

    public final void setState(JSONObject state) {
        JSONArray optJSONArray;
        Partial102.setTerms(state);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray optJSONArray2 = state != null ? state.optJSONArray("decisions") : null;
        int i = 0;
        if (optJSONArray2 != null) {
            int length = optJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = optJSONArray2.optJSONObject(i2);
                if (optJSONObject != null && optJSONObject.isNull("reversed_at")) {
                    String optString = optJSONObject.optString("order_id");
                    Intrinsics.checkNotNull(optString);
                    if (!StringsKt.isBlank(optString)) {
                        linkedHashMap.put(optString, optJSONObject.optString("kind") + " · " + cairoShort(optJSONObject.optString("recorded_at")));
                    }
                }
            }
        }
        this.decisions = linkedHashMap;
        if (state != null && (optJSONArray = state.optJSONArray("order_terms")) != null) {
            i = optJSONArray.length();
        }
        this.terms = i;
        Log.i(this.logTag, "support-state decisions=" + linkedHashMap.size() + " terms=" + this.terms);
        if (this.open) {
            render();
        }
    }

    public final void setStateFailed() {
        this.stateError = true;
        if (this.open) {
            render();
        }
    }

    public final void setPicked(String orderId) {
        this.pickedId = orderId;
        if (this.open) {
            render();
        }
    }

    private final String cairoShort(String raw) {
        Date parse = null;
        String str = raw;
        if (str == null || StringsKt.isBlank(str)) {
            return "غير معروف";
        }
        TimeZone timeZone = TimeZone.getTimeZone("Africa/Cairo");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy, HH:mm", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSXXX", "yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm"}).iterator();
        while (it.hasNext()) {
            try {
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat((String) it.next(), Locale.US);
                simpleDateFormat2.setTimeZone(timeZone);
                simpleDateFormat2.setLenient(false);
                parse = simpleDateFormat2.parse(raw);
            } catch (Exception unused) {
            }
            if (parse != null) {
                String format = simpleDateFormat.format(parse);
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            }
        }
        return raw;
    }

    public final void render() {
        Object obj;
        this.column.removeAllViews();
        this.column.addView(header());
        this.column.addView(hero());
        Support102.entry(getContext(), this.column);
        Iterator it = this.orders.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((OrdersPage.Order) obj).getId(), this.pickedId)) {
                    break;
                }
            }
        }
        OrdersPage.Order order = (OrdersPage.Order) obj;
        if (order == null) {
            this.column.addView(hint("لإجراء خاص بأوردر، افتح الدعم من الأوردر نفسه."));
            this.column.addView(openOrdersRow());
            this.column.addView(chooser());
        } else {
            this.column.addView(context(order));
            this.column.addView(actions(order));
        }
        this.column.addView(this.list);
        if (order == null || this.decisions.get(order.getId()) == null) {
            return;
        }
        this.column.addView(hint("تعديل القرار المسجل من الإدارة"));
    }

    private final View header() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setBackgroundColor(ProfileView.AVATAR_BG);
        linearLayout.setMinimumHeight(dp(62));
        linearLayout.setPadding(dp(16), dp(10), dp(16), dp(10));
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("الدعم في رحلتي");
        textView.setTextSize(19.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(-1);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView imageView = new ImageView(linearLayout.getContext());
        imageView.setImageResource(R.drawable.ic_chevron_right);
        imageView.setColorFilter(-1);
        imageView.setPadding(dp(12), dp(12), dp(12), dp(12));
        imageView.setMinimumWidth(dp(48));
        imageView.setMinimumHeight(dp(48));
        imageView.setClickable(true);
        imageView.setContentDescription("رجوع");
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SupportPageSource.header$lambda$6$lambda$5$lambda$4(SupportPageSource.this, view);
            }
        });
        linearLayout.addView(imageView);
        return linearLayout;
    }

    public static final void header$lambda$6$lambda$5$lambda$4(SupportPageSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(this$0.logTag, "support-back");
        this$0.close();
        Function0 function0 = this$0.onBack;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View hero() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(-1, 18.0f));
        linearLayout.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(14), dp(6), dp(14), dp(12));
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("معك في كل خطوة");
        textView.setTextSize(20.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ProfilePage.Companion.getINK());
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText("اختر المساعدة التي تحتاجها");
        textView2.setTextSize(13.0f);
        textView2.setTextColor(ProfilePage.Companion.getMUTED());
        textView2.setPadding(0, dp(4), 0, 0);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    private final View hint(String text) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setTextSize(12.5f);
        textView.setTextColor(ProfilePage.Companion.getMUTED());
        textView.setPadding(dp(18), dp(4), dp(18), dp(10));
        return textView;
    }

    private final View context(OrdersPage.Order order) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setBackground(block(-1, 10.0f));
        linearLayout.setPadding(dp(16), dp(12), dp(16), dp(12));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(14), 0, dp(14), dp(18));
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(linearLayout2.getContext());
        textView.setText("الأوردر الحالي");
        textView.setTextSize(12.0f);
        textView.setTextColor(ProfilePage.Companion.getMUTED());
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(linearLayout2.getContext());
        String clean = RiderName.INSTANCE.clean(order.getCustomerName());
        if (clean == null) {
            clean = "عميل";
        }
        textView2.setText(clean);
        textView2.setTextSize(16.0f);
        textView2.setTypeface(Typefaces.INSTANCE.bold());
        textView2.setTextColor(ProfilePage.Companion.getINK());
        textView2.setPadding(0, dp(2), 0, 0);
        linearLayout2.addView(textView2);
        TextView textView3 = new TextView(linearLayout2.getContext());
        String clean2 = RiderName.INSTANCE.clean(order.getReference());
        if (clean2 == null) {
            clean2 = order.getId();
        }
        textView3.setText("فاتورة " + clean2);
        textView3.setTextSize(12.0f);
        textView3.setTextColor(ProfilePage.Companion.getMUTED());
        linearLayout2.addView(textView3);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View view = new View(linearLayout.getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-2301464);
        gradientDrawable.setSize(dp(1), 0);
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(1), -1);
        layoutParams2.topMargin = dp(4);
        layoutParams2.bottomMargin = dp(4);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams2);
        TextView textView4 = new TextView(linearLayout.getContext());
        textView4.setText("ToGo");
        textView4.setTextSize(16.8f);
        textView4.setTypeface(Typefaces.INSTANCE.bold());
        textView4.setTextColor(ProfileView.AVATAR_BG);
        textView4.setTextDirection(3);
        textView4.setGravity(16);
        textView4.setPadding(dp(14), 0, 0, 0);
        linearLayout.addView(textView4);
        return linearLayout;
    }

    private final View openOrdersRow() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(12));
        gradientDrawable.setColor(-1);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(14), dp(12), dp(14), dp(12));
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = dp(8);
        }
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("افتح الأوردر المطلوب");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ProfilePage.Companion.getINK());
        linearLayout.addView(textView);
        TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText("ثم اختر الدعم من داخل الأوردر");
        textView2.setTextSize(11.5f);
        textView2.setTextColor(ProfilePage.Companion.getMUTED());
        textView2.setPadding(0, dp(3), 0, 0);
        linearLayout.addView(textView2);
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SupportPageSource.openOrdersRow$lambda$26$lambda$25(SupportPageSource.this, view);
            }
        });
        return linearLayout;
    }

    public static final void openOrdersRow$lambda$26$lambda$25(SupportPageSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(this$0.logTag, "support-open-orders");
        Function0 function0 = this$0.onOpenOrders;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final View chooser() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(14), 0, dp(14), dp(10));
        linearLayout.addView(hint("اختر الأوردر مرة واحدة، وسيرتبط الدعم به تلقائيًا."));
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("اختر الأوردر الذي تحتاج مساعدة فيه");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ProfilePage.Companion.getMUTED());
        textView.setPadding(0, 0, 0, dp(10));
        linearLayout.addView(textView);
        List<OrdersPage.Order> list = this.orders;
        ArrayList<OrdersPage.Order> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((OrdersPage.Order) obj).getDone()) {
                arrayList.add((OrdersPage.Order) obj);
            }
        }
        for (final OrdersPage.Order order : arrayList) {
            String clean = RiderName.INSTANCE.clean(order.getCustomerName());
            if (clean == null) {
                clean = "عميل";
            }
            String clean2 = RiderName.INSTANCE.clean(order.getReference());
            if (clean2 == null) {
                clean2 = order.getId();
            }
            final OrdersPage.Order picked = order;
            linearLayout.addView(rowButton(clean, "فاتورة " + clean2,
                    new Function0() {
                        @Override
                        public Object invoke() {
                            Log.i(SupportPageSource.this.logTag,
                                    "support-pick id=" + picked.getId());
                            SupportPageSource.this.pickedId = picked.getId();
                            SupportPageSource.this.render();
                            Function1 onPick =
                                    SupportPageSource.this.getOnPick();
                            if (onPick != null) {
                                onPick.invoke(picked.getId());
                            }
                            return Unit.INSTANCE;
                        }
                    }));
        }
        return linearLayout;
    }

    private final View actions(final OrdersPage.Order order) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(14), 0, dp(14), dp(10));
        if (this.decision != null) {
            linearLayout.addView(form(order));
        } else if (this.stateError) {
            TextView textView = new TextView(linearLayout.getContext());
            textView.setText("تعذر التحقق من القرارات. لا تسجل قرارًا جديدًا قبل التحقق.");
            textView.setTextSize(13.0f);
            textView.setTextColor(ProfilePage.Companion.getINK());
            textView.setPadding(0, 0, 0, dp(10));
            linearLayout.addView(textView);
        } else {
            String str = this.decisions.get(order.getId());
            if (str != null) {
                TextView textView2 = new TextView(linearLayout.getContext());
                textView2.setText("قرار مسجل: " + str + ". التعديل من الإدارة فقط.");
                textView2.setTextSize(13.0f);
                textView2.setTextColor(ProfilePage.Companion.getINK());
                textView2.setPadding(0, 0, 0, dp(10));
                linearLayout.addView(textView2);
                TextView textView3 = new TextView(linearLayout.getContext());
                textView3.setText("طلب تعديل من الإدارة");
                textView3.setTextSize(13.9f);
                textView3.setTypeface(Typefaces.INSTANCE.semiBold());
                textView3.setTextColor(ProfilePage.Companion.getINK());
                textView3.setGravity(17);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(dp(13.0f));
                gradientDrawable.setColor(-1);
                gradientDrawable.setStroke(dp(1), -2301464);
                textView3.setBackground(gradientDrawable);
                textView3.setPadding(0, dp(14), 0, dp(14));
                textView3.setClickable(true);
                textView3.setContentDescription("طلب تعديل من الإدارة");
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SupportPageSource.actions$lambda$37$lambda$35$lambda$34(SupportPageSource.this, order, view);
                    }
                });
                linearLayout.addView(textView3, new LinearLayout.LayoutParams(-1, -2));
            } else {
                TextView textView4 = new TextView(linearLayout.getContext());
                textView4.setText("إجراءات الأوردر");
                textView4.setTextSize(14.0f);
                textView4.setTypeface(Typefaces.INSTANCE.bold());
                textView4.setTextColor(ProfilePage.Companion.getMUTED());
                textView4.setPadding(0, 0, 0, dp(10));
                linearLayout.addView(textView4);
                linearLayout.addView(choiceGrid());
            }
        }
        return linearLayout;
    }

    public static final void actions$lambda$37$lambda$35$lambda$34(SupportPageSource this$0, OrdersPage.Order order, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(order, "$order");
        Log.i(this$0.logTag, "support-ask-adjust order=" + order.getId());
        Function1 function1 = this$0.onAskAdjust;
        if (function1 != null) {
            function1.invoke(order.getId());
        }
    }

    private final View form(final OrdersPage.Order order) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setBackground(block(-1, 14.0f));
        linearLayout.setPadding(dp(15), dp(15), dp(15), dp(15));
        String str2 = this.decision;
        if (str2 == null) {
            str2 = "cancel";
        }
        final String str3 = str2;
        TextView textView = new TextView(linearLayout.getContext());
        String title;
        if (str3.equals("postpone")) {
            title = "تأجيل الأوردر";
        } else if (str3.equals("full_return")) {
            title = "مرتجع كامل";
        } else if (str3.equals("partial_return")) {
            title = "مرتجع جزئي";
        } else {
            title = "إلغاء الأوردر";
        }
        textView.setText(title);
        textView.setTextSize(15.0f);
        textView.setTypeface(Typefaces.INSTANCE.bold());
        textView.setTextColor(ProfilePage.Companion.getINK());
        linearLayout.addView(textView);
        final EditText editText = new EditText(linearLayout.getContext());
        editText.setHint("السبب");
        editText.setTextSize(14.0f);
        editText.setMinimumHeight(dp(44));
        editText.setMinLines(3);
        editText.setTextColor(ProfilePage.Companion.getINK());
        editText.setPadding(0, dp(8), 0, dp(8));
        linearLayout.addView(editText);
        final EditText editText2 = new EditText(linearLayout.getContext());
        editText2.setHint("اليوم إن كان محددًا (سنة-شهر-يوم)");
        editText2.setTextSize(14.0f);
        editText2.setMinimumHeight(dp(44));
        editText2.setTextColor(ProfilePage.Companion.getINK());
        editText2.setTextDirection(3);
        editText2.setVisibility(Intrinsics.areEqual(str3, "postpone") ? 0 : 8);
        editText2.setPadding(0, dp(8), 0, dp(8));
        linearLayout.addView(editText2);
        final CheckBox checkBox = new CheckBox(linearLayout.getContext());
        checkBox.setText(DecideRules.CUSTODY_TEXT);
        checkBox.setTextSize(13.0f);
        checkBox.setMinimumHeight(dp(44));
        checkBox.setTextColor(ProfilePage.Companion.getINK());
        linearLayout.addView(checkBox);
        final TextView textView2 = new TextView(linearLayout.getContext());
        textView2.setText("لا يصرف هذا الإجراء أجرًا ولا يسجل استلام مخزن. النقدية والأجر المعترف بهما يظهران من السجل. المدفوع مسبقًا يحتاج توفيق الإدارة دون افتراض رد مبلغ.");
        textView2.setTextSize(12.0f);
        textView2.setTextColor(ProfilePage.Companion.getMUTED());
        linearLayout.addView(textView2);
        Partial102.fields(linearLayout.getContext(), linearLayout, this.decision, order);
        TextView textView3 = new TextView(linearLayout.getContext());
        textView3.setText("مراجعة وتأكيد القرار");
        textView3.setTextSize(15.0f);
        textView3.setTypeface(Typefaces.INSTANCE.bold());
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        textView3.setBackground(block(ProfilePage.Companion.getORANGE(), 10.0f));
        textView3.setPadding(0, dp(14), 0, dp(14));
        textView3.setClickable(true);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SupportPageSource.form$lambda$49$lambda$45$lambda$44(editText, checkBox, SupportPageSource.this, textView2, editText2, order, str3, view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(12);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView3, layoutParams);
        TextView textView4 = new TextView(linearLayout.getContext());
        textView4.setText("رجوع للمسارات");
        textView4.setTextSize(14.0f);
        textView4.setTextColor(ProfilePage.Companion.getMUTED());
        textView4.setGravity(17);
        textView4.setMinHeight(dp(44));
        textView4.setPadding(0, dp(12), 0, 0);
        textView4.setClickable(true);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SupportPageSource.form$lambda$49$lambda$48$lambda$47(SupportPageSource.this, view);
            }
        });
        linearLayout.addView(textView4);
        return linearLayout;
    }

    public static final void form$lambda$49$lambda$45$lambda$44(EditText reason, CheckBox custody, SupportPageSource this$0, TextView note, EditText date, OrdersPage.Order order, String kind, View view) {
        String obj;
        String obj2;
        Intrinsics.checkNotNullParameter(reason, "$reason");
        Intrinsics.checkNotNullParameter(custody, "$custody");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(note, "$note");
        Intrinsics.checkNotNullParameter(date, "$date");
        Intrinsics.checkNotNullParameter(order, "$order");
        Intrinsics.checkNotNullParameter(kind, "$kind");
        Editable text = reason.getText();
        String obj3 = (text == null || (obj2 = text.toString()) == null) ? null : StringsKt.trim((CharSequence) obj2).toString();
        if (obj3 == null) {
            obj3 = "";
        }
        if (obj3.length() < 3 || !custody.isChecked()) {
            Log.i(this$0.logTag, "support-confirm refused reason_len=" + obj3.length() + " custody=" + custody.isChecked());
            note.setText("أكمل السبب وتأكيد العهدة");
            return;
        }
        Editable text2 = date.getText();
        String obj4 = (text2 == null || (obj = text2.toString()) == null) ? null : StringsKt.trim((CharSequence) obj).toString();
        String str = obj4 != null ? obj4 : "";
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        String str2 = str;
        Log.i(this$0.logTag, "support-confirm order=" + order.getId() + " kind=" + kind + " postpone_on=" + (str2 == null ? "-" : str2) + " reason_len=" + obj3.length());
        if (Partial102.validate(this$0.getContext(), kind)) {
            Function4 function4 = this$0.onDecide;
            if (function4 != null) {
                Home103.confirm(this$0.getContext(), function4, order.getId(), kind, obj3, str2);
            }
            this$0.decision = null;
        }
    }

    public static final void form$lambda$49$lambda$48$lambda$47(SupportPageSource this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.decision = null;
        this$0.render();
    }

    private final View choiceGrid() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        int i = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new Triple[]{new Triple("cancel", "إلغاء الأوردر", Integer.valueOf(R.drawable.ic_trip_cancel)), new Triple("postpone", "تأجيل الأوردر", Integer.valueOf(R.drawable.ic_trip_postpone))}), CollectionsKt.listOf((Object[]) new Triple[]{new Triple("partial_return", "مرتجع جزئي", Integer.valueOf(R.drawable.ic_trip_partial_return)), new Triple("full_return", "مرتجع كامل", Integer.valueOf(R.drawable.ic_trip_full_return))})})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setLayoutDirection(1);
            int i3 = 0;
            for (Object obj2 : (List) obj) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Triple triple = (Triple) obj2;
                View choiceSquare = choiceSquare((String) triple.getFirst(), (String) triple.getSecond(), ((Number) triple.getThird()).intValue());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, dp(106), 1.0f);
                layoutParams.setMarginStart(i3 == 0 ? 0 : dp(12));
                Unit unit = Unit.INSTANCE;
                linearLayout2.addView(choiceSquare, layoutParams);
                i3 = i4;
            }
            LinearLayout linearLayout3 = linearLayout2;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = i == 0 ? 0 : dp(12);
            Unit unit2 = Unit.INSTANCE;
            linearLayout.addView(linearLayout3, layoutParams2);
            i = i2;
        }
        return linearLayout;
    }

    private final View choiceSquare(final String kind, String label, int icon) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(13.0f));
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(dp(1), -2301464);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(8), dp(12), dp(8), dp(13));
        linearLayout.setClickable(true);
        String str = label;
        linearLayout.setContentDescription(str);
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SupportPageSource.choiceSquare$lambda$61$lambda$57(SupportPageSource.this, kind, view);
            }
        });
        ImageView imageView = new ImageView(linearLayout.getContext());
        imageView.setImageResource(icon);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(dp(42), dp(42)));
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
        textView.setTextSize(14.4f);
        textView.setTypeface(Typefaces.INSTANCE.semiBold());
        textView.setTextColor(ProfilePage.Companion.getINK());
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }

    public static final void choiceSquare$lambda$61$lambda$57(SupportPageSource this$0, String kind, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(kind, "$kind");
        Log.i(this$0.logTag, "support-choice kind=" + kind);
        this$0.decision = kind;
        this$0.render();
    }

    private final View rowButton(String title, String subtitle, final Function0 onClick) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(12.0f));
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(dp(1), -2301464);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(dp(12), dp(12), dp(12), dp(12));
        linearLayout.setClickable(true);
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SupportPageSource.rowButton$lambda$70$lambda$63(onClick, view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(9);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(linearLayout2.getContext());
        textView.setText(title);
        textView.setTextSize(14.5f);
        textView.setTextColor(ProfilePage.Companion.getINK());
        linearLayout2.addView(textView);
        if (subtitle != null) {
            TextView textView2 = new TextView(linearLayout2.getContext());
            textView2.setText(subtitle);
            textView2.setTextSize(12.0f);
            textView2.setTextColor(ProfilePage.Companion.getMUTED());
            textView2.setPadding(0, dp(3), 0, 0);
            linearLayout2.addView(textView2);
        }
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(linearLayout.getContext());
        textView3.setText("‹");
        textView3.setTextSize(22.0f);
        textView3.setTextColor(ProfilePage.Companion.getMUTED());
        linearLayout.addView(textView3);
        return linearLayout;
    }

    public static final void rowButton$lambda$70$lambda$63(Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    private final GradientDrawable block(int color, float radius) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(radius));
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    private final int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private final int dp(int value) {
        return dp((float) value);
    }
}
