package dev.togo.rider.source18419;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.DestinationSheet;
import dev.togo.rider.offlinemap.Dropdown;
import dev.togo.rider.offlinemap.PlaceStore;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.Safe114;
import dev.togo.rider.offlinemap.Typefaces;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18450: نقل DestinationSheet (FrameLayout) كاملة من smali
 * (jadx exit 0 متقاطعًا مع smali). Dropdown لم يُنقل في هذا
 * البناء (مكوّن مشترك يمس ممنوعات بصريًا)؛ sheetContains
 * يستدعي Dropdown.viewContains بتوقيعه الحرفي كما في الأصل.
 * dp(int) يحوّل float كما في smali (jadx أظهره تكرارًا ذاتيًا).
 */
public class DestinationSheetSource extends FrameLayout {
    private final EditText link;
    private Function0 onCancel;
    private Function4 onGo;
    private final TextView status;
    private final String tag;

    public DestinationSheetSource(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        tag = "RiderDest";
        TextView statusView = new TextView(context);
        statusView.setTextSize(12.0f);
        statusView.setTextColor(-10851459);
        statusView.setGravity(17);
        statusView.setPadding(0, dp(8.0f), 0, 0);
        status = statusView;
        EditText linkField = new EditText(context);
        linkField.setHint("أو الصق رابط خرائط جوجل لأي مكان");
        linkField.setTextSize(15.0f);
        linkField.setInputType(16);
        linkField.setTextDirection(3);
        linkField.setBackground(null);
        linkField.setPadding(0, 0, 0, 0);
        linkField.setTextColor(ProfilePage.Companion.getINK());
        link = linkField;
        setVisibility(8);
        setBackgroundColor(-300800452);
        setClickable(true);
        setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                _init_$lambda$2(
                    (DestinationSheet) DestinationSheetSource.this, view);
            }
        });
        LinearLayout card = new LinearLayout(context);
        card.setOrientation(1);
        card.setLayoutDirection(1);
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setCornerRadii(new float[] {dp(16), dp(16), dp(16), dp(16),
                                           0.0f, 0.0f, 0.0f, 0.0f});
        cardBg.setColor(-723208);
        card.setBackground(cardBg);
        card.setPadding(dp(18.0f), dp(20.0f), dp(18.0f), dp(26.0f));
        card.setClickable(true);
        FrameLayout.LayoutParams cardParams =
            new FrameLayout.LayoutParams(-1, -2);
        cardParams.gravity = 80;
        addView(card, cardParams);
        TextView title = new TextView(context);
        title.setText("التوجه إلى وجهة");
        title.setTextSize(17.0f);
        title.setTypeface(Typefaces.INSTANCE.bold());
        title.setTextColor(ProfilePage.Companion.getINK());
        title.setGravity(17);
        title.setPadding(0, 0, 0, dp(12.0f));
        card.addView(title);
        card.addView(placeButton("المنزل",
            PlaceStore.INSTANCE.load(context, "home"), new Function1() {
                @Override public Object invoke(Object place) {
                    Intrinsics.checkNotNullParameter(place, "place");
                    start((PlaceStore.Place) place, "المنزل", "dest-home");
                    return Unit.INSTANCE;
                }
            }));
        card.addView(placeButton("العمل",
            PlaceStore.INSTANCE.load(context, "work"), new Function1() {
                @Override public Object invoke(Object place) {
                    Intrinsics.checkNotNullParameter(place, "place");
                    start((PlaceStore.Place) place, "العمل", "dest-work");
                    return Unit.INSTANCE;
                }
            }));
        LinearLayout linkRow = new LinearLayout(context);
        linkRow.setOrientation(0);
        GradientDrawable linkBg = new GradientDrawable();
        linkBg.setCornerRadius(dp(12));
        linkBg.setColor(-1);
        linkBg.setStroke(dp(1), -1840914);
        linkRow.setBackground(linkBg);
        linkRow.setPadding(dp(14.0f), dp(12.0f), dp(14.0f), dp(12.0f));
        LinearLayout.LayoutParams linkParams =
            new LinearLayout.LayoutParams(-1, -2);
        linkParams.bottomMargin = dp(10);
        linkRow.setLayoutParams(linkParams);
        linkRow.addView(linkField, new LinearLayout.LayoutParams(0, -2, 1.0f));
        card.addView(linkRow);
        card.addView(primary("توجيه إلى الرابط", new Function0() {
            @Override public Object invoke() {
                goToLink();
                return Unit.INSTANCE;
            }
        }));
        card.addView(secondary("إلغاء", new Function0() {
            @Override public Object invoke() {
                dismiss();
                return Unit.INSTANCE;
            }
        }));
        card.addView(statusView);
        Safe114.attach(this);
    }

    public final Function4 getOnGo() { return onGo; }
    public final void setOnGo(Function4 value) { onGo = value; }
    public final Function0 getOnCancel() { return onCancel; }
    public final void setOnCancel(Function0 value) { onCancel = value; }

    public final boolean sheetContains(float x, float y) {
        if (getChildCount() > 0) {
            return Dropdown.viewContains(getChildAt(0), x, y);
        }
        return false;
    }

    private static final void _init_$lambda$2(
            DestinationSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    public static void $r8$lambda$ZMQWErExQZZ__OqrJndrVlJYmcw(
            DestinationSheet self, View view) {
        _init_$lambda$2(self, view);
    }

    private final View placeButton(final String label,
            final PlaceStore.Place place, final Function1 onPick) {
        String detail;
        if (place == null) {
            detail = "غير محفوظ — اضبطه من الإعدادات";
        } else {
            String latText = String.format(Locale.US, "%.4f",
                                           Double.valueOf(place.getLat()));
            Intrinsics.checkNotNullExpressionValue(latText, "format(...)");
            String lngText = String.format(Locale.US, "%.4f",
                                           Double.valueOf(place.getLng()));
            Intrinsics.checkNotNullExpressionValue(lngText, "format(...)");
            detail = "الموقع المحفوظ: " + latText + ", " + lngText;
        }
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(1);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(12));
        bg.setColor(-1);
        bg.setStroke(dp(1), -1840914);
        row.setBackground(bg);
        row.setPadding(dp(16.0f), dp(14.0f), dp(16.0f), dp(14.0f));
        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(10);
        row.setLayoutParams(params);
        row.setClickable(place != null);
        row.setAlpha(place == null ? 0.5f : 1.0f);
        if (place != null) {
            row.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View view) {
                    placeButton$lambda$12(
                        (DestinationSheet) DestinationSheetSource.this,
                        label, onPick, place, view);
                }
            });
        }
        TextView labelView = new TextView(getContext());
        labelView.setText(label);
        labelView.setTextSize(16.0f);
        labelView.setTypeface(Typefaces.INSTANCE.bold());
        labelView.setTextColor(ProfilePage.Companion.getINK());
        row.addView(labelView);
        TextView detailView = new TextView(getContext());
        detailView.setText(detail);
        detailView.setTextSize(13.0f);
        detailView.setTextColor(-10851459);
        detailView.setPadding(0, dp(2.0f), 0, 0);
        row.addView(detailView);
        return row;
    }

    private static final void placeButton$lambda$12(DestinationSheet this$0,
            String label, Function1 onPick, PlaceStore.Place place,
            View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(label, "$label");
        Intrinsics.checkNotNullParameter(onPick, "$onPick");
        Log.i(((DestinationSheetSource) this$0).tag,
              "dest-pick place=" + label);
        onPick.invoke(place);
    }

    public static void $r8$lambda$RLVFDDcmnO_SSRS3peAzMMZuKRQ(
            DestinationSheet self, String label, Function1 onPick,
            PlaceStore.Place place, View view) {
        placeButton$lambda$12(self, label, onPick, place, view);
    }

    private final void goToLink() {
        Editable text = link.getText();
        String raw = text != null && text.toString() != null
            ? StringsKt.trim(text.toString()).toString() : null;
        if (raw == null) raw = "";
        status.setText("جارٍ قراءة الرابط…");
        PlaceStore.Place place = PlaceStore.INSTANCE.parseLink(raw);
        if (place == null) {
            Log.i(tag, "dest-link unreadable len=" + raw.length());
            status.setText("تعذر قراءة موقع من الرابط. افتح المكان في خرائط جوجل وانسخ الرابط.");
        } else {
            Log.i(tag, "dest-link ok lat=" + place.getLat()
                + " lng=" + place.getLng());
            start(place, "الوجهة", "dest-link");
        }
    }

    public static final void access$goToLink(DestinationSheet self) {
        ((DestinationSheetSource) self).goToLink();
    }

    private final void start(PlaceStore.Place place, String label,
                             String source) {
        dismiss();
        Function4 callback = onGo;
        if (callback != null) {
            callback.invoke(Double.valueOf(place.getLat()),
                            Double.valueOf(place.getLng()), label, source);
        }
    }

    public static final void access$start(DestinationSheet self,
            PlaceStore.Place place, String label, String source) {
        ((DestinationSheetSource) self).start(place, label, source);
    }

    public final void show() {
        status.setText("");
        link.setText("");
        setVisibility(0);
        Log.i(tag, "dest-sheet open");
    }

    public final boolean isSheetOpen() { return getVisibility() == 0; }

    public final void dismiss() {
        setVisibility(8);
        Function0 callback = onCancel;
        if (callback != null) callback.invoke();
    }

    private final View primary(String label, final Function0 onClick) {
        TextView button = new TextView(getContext());
        button.setText(label);
        button.setTextSize(15.0f);
        button.setTypeface(Typefaces.INSTANCE.bold());
        button.setTextColor(-1);
        button.setGravity(17);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(12));
        bg.setColor(ProfilePage.Companion.getORANGE());
        button.setBackground(bg);
        button.setPadding(0, dp(14.0f), 0, dp(14.0f));
        button.setClickable(true);
        button.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                primary$lambda$16$lambda$14(onClick, view);
            }
        });
        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(10);
        button.setLayoutParams(params);
        return button;
    }

    private static final void primary$lambda$16$lambda$14(
            Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public static void $r8$lambda$DWkw3phvlwgwbHC32R2GDaJ363A(
            Function0 onClick, View view) {
        primary$lambda$16$lambda$14(onClick, view);
    }

    private final View secondary(String label, final Function0 onClick) {
        TextView button = new TextView(getContext());
        button.setText(label);
        button.setTextSize(15.0f);
        button.setTextColor(ProfilePage.Companion.getINK());
        button.setGravity(17);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(12));
        bg.setColor(-1);
        bg.setStroke(dp(1), -1840914);
        button.setBackground(bg);
        button.setPadding(0, dp(14.0f), 0, dp(14.0f));
        button.setClickable(true);
        button.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                secondary$lambda$19$lambda$18(onClick, view);
            }
        });
        button.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return button;
    }

    private static final void secondary$lambda$19$lambda$18(
            Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public static void $r8$lambda$cVdkx3H1h7Tti5rJJgQ1ngW1R4M(
            Function0 onClick, View view) {
        secondary$lambda$19$lambda$18(onClick, view);
    }

    private final int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private final int dp(int value) { return dp((float) value); }
}
