package dev.togo.rider.offlinemap;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import dev.togo.rider.offlinemap.Delete102;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class SettingsPage extends FrameLayout {

    private final TextView avatarView;
    private final float density;
    private final Typeface digitsFace;
    private TextView exactAction;
    private TextView exactState;
    private final Set<String> expanded;
    private View headerView;
    private int insetBottom;
    private int insetTop;
    private final EditText nameField;
    private TextView notifAction;
    private TextView notifState;
    private Function1 onActivatePlace;
    private Function0 onAlarmTest;
    private Function0 onBack;
    private Function0 onDelete;
    private Function0 onOpen;
    private Function0 onOpenExactAlarmSettings;
    private Function0 onOpenNotificationSettings;
    private Function0 onPickImage;
    private Function1 onSaveName;
    private Function2 onSavePlace;
    private Function1 onStopPlace;
    private boolean open;
    private final TextView statusLine;

    public SettingsPage(Context context) {
        super(context);
        if (context == null) throw new NullPointerException("context");
        density = getResources().getDisplayMetrics().density;
        Typeface created = Typeface.create(Typeface.SANS_SERIF, 1);
        if (created == null) throw new NullPointerException("create(...)");
        digitsFace = created;
        setBackgroundColor(ProfilePage.Companion.getBG());
        setVisibility(8);
        setLayoutDirection(1);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            public WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                if (view == null)
                    throw new NullPointerException("<anonymous parameter 0>");
                if (insets == null) throw new NullPointerException("insets");
                if (Build.VERSION.SDK_INT >= 30) {
                    Insets bars = insets.getInsets(
                        WindowInsets.Type.systemBars()
                            | WindowInsets.Type.displayCutout());
                    if (bars == null)
                        throw new NullPointerException("getInsets(...)");
                    setInsets$app_release(bars.top, bars.bottom);
                }
                return insets;
            }
        });
        LinearLayout column = new LinearLayout(context);
        column.setOrientation(1);
        column.setPadding(dp(16), 0, dp(16), dp(24));
        headerView = header();
        column.addView(headerView);
        View profile = sectionProfile();
        View nameView = profile.findViewWithTag("name");
        if (nameView == null) throw new NullPointerException(
            "null cannot be cast to non-null type android.widget.EditText");
        nameField = (EditText) nameView;
        column.addView(profile);
        View child = column.getChildAt(1);
        if (child == null) throw new NullPointerException(
            "null cannot be cast to non-null type android.view.ViewGroup");
        View avatar = ((ViewGroup) child).findViewWithTag("avatar");
        if (avatar == null) throw new NullPointerException(
            "null cannot be cast to non-null type android.widget.TextView");
        avatarView = (TextView) avatar;
        child = column.getChildAt(1);
        if (child == null) throw new NullPointerException(
            "null cannot be cast to non-null type android.view.ViewGroup");
        View status = ((ViewGroup) child).findViewWithTag("status");
        if (status == null) throw new NullPointerException(
            "null cannot be cast to non-null type android.widget.TextView");
        statusLine = (TextView) status;
        column.addView(sectionHomeWork());
        column.addView(sectionPassword());
        column.addView(sectionAlarm());
        column.addView(Delete102.section(context));
        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        scroll.addView(column, -1, -2);
        addView(scroll, new FrameLayout.LayoutParams(-1, -1));
        expanded = new LinkedHashSet<String>();
    }

    private void applyInsetsNow() {
        if (Build.VERSION.SDK_INT < 30) return;
        WindowInsets insets = getRootWindowInsets();
        if (insets != null) {
            Insets bars = insets.getInsets(
                WindowInsets.Type.systemBars()
                    | WindowInsets.Type.displayCutout());
            if (bars != null) setInsets$app_release(bars.top, bars.bottom);
        }
    }

    private void bindPlace(String key, SettingsPage.Place place,
                           String activeKey) {
        TextView state = (TextView) findViewWithTag(key + "State");
        TextView coords = (TextView) findViewWithTag(key + "Coords");
        View body = findViewWithTag(key + "Body");
        if (state != null) {
            state.setText(place == null ? "غير محدد"
                : (activeKey != null && activeKey.equals(key)
                    ? "محفوظ · نشط" : "محفوظ"));
        }
        if (coords != null) {
            coords.setText(place == null ? "لا يوجد موقع محفوظ بعد"
                : "الموقع المحفوظ: " + place.getLat() + ", " + place.getLng());
        }
        if (body != null) {
            body.setVisibility(expanded.contains(key) ? 0 : 8);
        }
    }

    private GradientDrawable block(int color, float radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(0);
        drawable.setCornerRadius(dpf(radius));
        drawable.setColor(color);
        return drawable;
    }

    private LinearLayout card() {
        LinearLayout card = new LinearLayout(getContext());
        card.setOrientation(1);
        card.setBackground(block(-1, 16.0f));
        card.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(12);
        card.setLayoutParams(lp);
        return card;
    }

    private int dp(int value) {
        return (int) (value * density);
    }

    private float dpf(float value) {
        return value * density;
    }

    private View header() {
        FrameLayout frame = new FrameLayout(getContext());
        frame.setLayoutParams(
            new LinearLayout.LayoutParams(-1, dp(48)));
        frame.setBackgroundColor(-0x8bea);
        TextView title = txt(19.0f, -1, "الإعدادات", true);
        title.setGravity(0x11);
        frame.addView(title, new FrameLayout.LayoutParams(-1, -1));
        TextView back = new TextView(frame.getContext());
        back.setText("→");
        back.setTextSize(22.0f);
        back.setTextColor(-1);
        back.setGravity(0x11);
        back.setBackground(null);
        back.setClickable(true);
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (onBack != null) onBack.invoke();
            }
        });
        FrameLayout.LayoutParams lp =
            new FrameLayout.LayoutParams(dp(40), dp(40));
        lp.gravity = 0x15;
        frame.addView(back, lp);
        return frame;
    }

    private TextView heading(String text) {
        return txt(16.0f, ProfilePage.Companion.getINK(), text, true);
    }

    private TextView note(String text) {
        TextView view = txt(12.5f, ProfilePage.Companion.getMUTED(),
                            text, false);
        view.setLineSpacing(dpf(4.0f), 1.0f);
        return view;
    }

    private View placeCard(String title, String stateTag,
                           final String coordsTag) {
        final LinearLayout box = new LinearLayout(getContext());
        box.setOrientation(1);
        box.setBackground(block(ProfilePage.Companion.getSHIFT_BG(), 12.0f));
        box.setPadding(dp(12), dp(12), dp(12), dp(12));
        final String key = stateTag.startsWith("home") ? "home" : "work";
        LinearLayout row = new LinearLayout(getContext());
        row.setOrientation(0);
        row.setGravity(0x10);
        LinearLayout texts = new LinearLayout(getContext());
        texts.setOrientation(1);
        texts.setLayoutDirection(1);
        texts.addView(txt(14.5f, ProfilePage.Companion.getINK(), title, true));
        TextView state = new TextView(getContext());
        state.setTag(stateTag);
        state.setText("غير محدد");
        state.setTextSize(12.0f);
        state.setTypeface(Typefaces.INSTANCE.regular());
        state.setTextColor(ProfilePage.Companion.getMUTED());
        texts.addView(state);
        row.setClickable(true);
        row.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                togglePlace(key);
            }
        });
        row.addView(texts, new LinearLayout.LayoutParams(0, -2, 1.0f));
        ImageView chevron = new ImageView(getContext());
        chevron.setImageResource(R.drawable.ic_chevron_left);
        chevron.setColorFilter(ProfilePage.Companion.getMUTED());
        chevron.setScaleType(ImageView.ScaleType.CENTER);
        row.addView(chevron, new LinearLayout.LayoutParams(-2, -2));
        box.addView(row);
        LinearLayout body = new LinearLayout(getContext());
        body.setOrientation(1);
        body.setTag(key + "Body");
        body.setVisibility(8);
        box.addView(body);
        TextView coords = txt(12.0f, ProfilePage.Companion.getMUTED(),
                              "لا يوجد موقع محفوظ بعد", false);
        coords.setTag(coordsTag);
        LinearLayout.LayoutParams coordsLp =
            new LinearLayout.LayoutParams(-1, -2);
        coordsLp.topMargin = dp(8);
        body.addView(coords, coordsLp);
        EditText link = new EditText(getContext());
        link.setTag(key + "Link");
        link.setHint("الصق رابط الموقع من خرائط جوجل");
        link.setHintTextColor(ProfilePage.Companion.getSECTION());
        link.setTextColor(ProfilePage.Companion.getINK());
        link.setTextSize(13.0f);
        link.setTypeface(Typefaces.INSTANCE.regular());
        link.setGravity(5);
        link.setInputType(0x11);
        link.setMaxLines(1);
        link.setBackground(block(-1, 10.0f));
        link.setPadding(dp(10), dp(10), dp(10), dp(10));
        LinearLayout.LayoutParams linkLp =
            new LinearLayout.LayoutParams(-1, -2);
        linkLp.topMargin = dp(8);
        body.addView(link, linkLp);
        LinearLayout buttons = new LinearLayout(getContext());
        buttons.setOrientation(0);
        buttons.setLayoutDirection(1);
        TextView save = primary("حفظ", new Function0() {
            public Object invoke() {
                EditText field =
                    (EditText) box.findViewWithTag(key + "Link");
                if (onSavePlace != null) {
                    String text = null;
                    if (field != null && field.getText() != null) {
                        text = field.getText().toString();
                    }
                    onSavePlace.invoke(key, text == null ? "" : text);
                }
                return null;
            }
        });
        buttons.addView(save, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView activate = quiet("تفعيل", new Function0() {
            public Object invoke() {
                if (onActivatePlace != null) onActivatePlace.invoke(key);
                return null;
            }
        });
        LinearLayout.LayoutParams activateLp =
            new LinearLayout.LayoutParams(0, -2, 1.0f);
        activateLp.setMarginStart(dp(8));
        buttons.addView(activate, activateLp);
        TextView stop = quiet("إيقاف", new Function0() {
            public Object invoke() {
                if (onStopPlace != null) onStopPlace.invoke(key);
                return null;
            }
        });
        LinearLayout.LayoutParams stopLp =
            new LinearLayout.LayoutParams(0, -2, 1.0f);
        stopLp.setMarginStart(dp(8));
        buttons.addView(stop, stopLp);
        LinearLayout.LayoutParams buttonsLp =
            new LinearLayout.LayoutParams(-1, -2);
        buttonsLp.topMargin = dp(10);
        body.addView(buttons, buttonsLp);
        TextView status = txt(12.0f, ProfilePage.Companion.getMUTED(),
                              "", false);
        status.setTag(key + "Status");
        LinearLayout.LayoutParams statusLp =
            new LinearLayout.LayoutParams(-1, -2);
        statusLp.topMargin = dp(8);
        body.addView(status, statusLp);
        return box;
    }

    private TextView primary(String text, final Function0 action) {
        TextView view = txt(15.0f, -1, text, true);
        view.setGravity(0x11);
        view.setBackground(block(ProfilePage.Companion.getORANGE(), 12.0f));
        view.setPadding(0, dp(13), 0, dp(13));
        view.setClickable(true);
        view.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                action.invoke();
            }
        });
        return view;
    }

    private TextView quiet(String text, final Function0 action) {
        TextView view = txt(15.0f, ProfilePage.Companion.getINK(),
                            text, true);
        view.setGravity(0x11);
        view.setBackground(block(ProfilePage.Companion.getFIELD_BG(), 12.0f));
        view.setPadding(0, dp(12), 0, dp(12));
        view.setClickable(true);
        view.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                action.invoke();
            }
        });
        return view;
    }

    private View sectionAlarm() {
        LinearLayout card = card();
        card.addView(heading("المنبه"));
        LinearLayout.LayoutParams noteLp =
            new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(6);
        card.addView(note("جرّب صوت منبّه بداية المناوبة الحقيقي: سيعمل بعد دقيقة — أغلق الشاشة واستمع إليه."), noteLp);
        TextView test = quiet("تجربة المنبه", new Function0() {
            public Object invoke() {
                if (onAlarmTest != null) onAlarmTest.invoke();
                return null;
            }
        });
        LinearLayout.LayoutParams testLp =
            new LinearLayout.LayoutParams(-1, -2);
        testLp.topMargin = dp(12);
        card.addView(test, testLp);
        notifState = txt(12.5f, ProfilePage.Companion.getMUTED(), "", false);
        notifState.setTag("notifState");
        LinearLayout.LayoutParams notifStateLp =
            new LinearLayout.LayoutParams(-1, -2);
        notifStateLp.topMargin = dp(14);
        card.addView(notifState, notifStateLp);
        notifAction = quiet("فتح إعدادات الإشعارات", new Function0() {
            public Object invoke() {
                if (onOpenNotificationSettings != null) {
                    onOpenNotificationSettings.invoke();
                }
                return null;
            }
        });
        notifAction.setTag("notifOpen");
        notifAction.setVisibility(8);
        LinearLayout.LayoutParams notifActionLp =
            new LinearLayout.LayoutParams(-1, -2);
        notifActionLp.topMargin = dp(8);
        card.addView(notifAction, notifActionLp);
        exactState = txt(12.5f, ProfilePage.Companion.getMUTED(), "", false);
        exactState.setTag("exactState");
        LinearLayout.LayoutParams exactStateLp =
            new LinearLayout.LayoutParams(-1, -2);
        exactStateLp.topMargin = dp(10);
        card.addView(exactState, exactStateLp);
        exactAction = quiet("فتح إعدادات المنبهات", new Function0() {
            public Object invoke() {
                if (onOpenExactAlarmSettings != null) {
                    onOpenExactAlarmSettings.invoke();
                }
                return null;
            }
        });
        exactAction.setTag("exactOpen");
        exactAction.setVisibility(8);
        LinearLayout.LayoutParams exactActionLp =
            new LinearLayout.LayoutParams(-1, -2);
        exactActionLp.topMargin = dp(8);
        card.addView(exactAction, exactActionLp);
        return card;
    }

    private View sectionHomeWork() {
        LinearLayout card = card();
        card.addView(heading("المنزل والعمل"));
        LinearLayout.LayoutParams noteLp =
            new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(6);
        card.addView(note("وجهة واحدة نشطة في الوقت نفسه، وتبقى مفعّلة حتى توقفها أو تبدّلها. المحطة الأخيرة تكون الأقرب إلى الوجهة النشطة، ومواعيد العملاء لها الأولوية دائمًا."), noteLp);
        LinearLayout.LayoutParams homeLp =
            new LinearLayout.LayoutParams(-1, -2);
        homeLp.topMargin = dp(12);
        card.addView(placeCard("المنزل", "homeState", "homeCoords"), homeLp);
        LinearLayout.LayoutParams workLp =
            new LinearLayout.LayoutParams(-1, -2);
        workLp.topMargin = dp(8);
        card.addView(placeCard("العمل", "workState", "workCoords"), workLp);
        return card;
    }

    private View sectionPassword() {
        LinearLayout card = card();
        card.addView(heading("كلمة المرور"));
        LinearLayout.LayoutParams noteLp =
            new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(6);
        card.addView(note("تغيير كلمة المرور غير متاح بعد."), noteLp);
        return card;
    }

    private View sectionProfile() {
        LinearLayout card = card();
        card.addView(heading("الملف الشخصي"));
        LinearLayout avatarBox = new LinearLayout(getContext());
        avatarBox.setOrientation(1);
        avatarBox.setGravity(0x11);
        TextView avatar = new TextView(getContext());
        avatar.setTag("avatar");
        avatar.setText("");
        avatar.setTextSize(34.0f);
        avatar.setTypeface(Typefaces.INSTANCE.bold());
        avatar.setTextColor(-1);
        avatar.setGravity(0x11);
        GradientDrawable oval = new GradientDrawable();
        oval.setShape(1);
        oval.setColor(ProfilePage.Companion.getAVATAR_BG());
        avatar.setBackground(oval);
        String image = RiderProfile.INSTANCE.image(getContext());
        if (image != null) {
            Drawable drawable = Drawable.createFromPath(image);
            if (drawable != null) avatar.setBackground(drawable);
        }
        avatarBox.addView(avatar,
            new LinearLayout.LayoutParams(dp(96), dp(96)));
        TextView edit = txt(13.0f, ProfilePage.Companion.getORANGE(),
                            "تعديل الصورة", true);
        edit.setGravity(0x11);
        edit.setClickable(true);
        edit.setPadding(0, dp(10), 0, 0);
        edit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (onPickImage != null) onPickImage.invoke();
            }
        });
        avatarBox.addView(edit, new LinearLayout.LayoutParams(-2, -2));
        TextView hint = txt(11.5f, ProfilePage.Companion.getSECTION(),
                            "اختر صورة JPG أو PNG أو WebP حتى 8 ميجابايت",
                            false);
        hint.setGravity(0x11);
        hint.setVisibility(8);
        hint.setPadding(0, dp(4), 0, 0);
        avatarBox.addView(hint, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams avatarBoxLp =
            new LinearLayout.LayoutParams(-1, -2);
        avatarBoxLp.topMargin = dp(12);
        avatarBoxLp.bottomMargin = dp(12);
        card.addView(avatarBox, avatarBoxLp);
        TextView label = txt(12.0f, ProfilePage.Companion.getSECTION(),
                             "الاسم", false);
        LinearLayout.LayoutParams labelLp =
            new LinearLayout.LayoutParams(-2, -2);
        labelLp.topMargin = dp(8);
        card.addView(label, labelLp);
        EditText name = new EditText(getContext());
        name.setTag("name");
        name.setTextColor(ProfilePage.Companion.getINK());
        name.setTextSize(16.0f);
        name.setTypeface(Typefaces.INSTANCE.regular());
        name.setGravity(0x15);
        name.setTextDirection(4);
        name.setInputType(0x80001);
        name.setMaxLines(1);
        name.setSingleLine(true);
        name.setBackground(block(ProfilePage.Companion.getFIELD_BG(), 12.0f));
        name.setPadding(dp(12), 0, dp(12), 0);
        LinearLayout.LayoutParams nameLp =
            new LinearLayout.LayoutParams(-1, dp(52));
        nameLp.topMargin = dp(6);
        card.addView(name, nameLp);
        LinearLayout.LayoutParams noteLp =
            new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(8);
        card.addView(note("اسم العرض في التطبيق. بيانات العمل الرسمية لدى الإدارة."), noteLp);
        TextView preview = note("معاينة فقط، اضغط حفظ لاعتمادها");
        preview.setTag("previewNote");
        preview.setVisibility(8);
        LinearLayout.LayoutParams previewLp =
            new LinearLayout.LayoutParams(-1, -2);
        previewLp.topMargin = dp(4);
        card.addView(preview, previewLp);
        TextView save = primary("حفظ الاسم والصورة", new Function0() {
            public Object invoke() {
                if (onSaveName != null) {
                    Editable text = nameField.getText();
                    String value = text == null ? null : text.toString();
                    onSaveName.invoke(value == null ? "" : value);
                }
                return null;
            }
        });
        LinearLayout.LayoutParams saveLp =
            new LinearLayout.LayoutParams(-1, -2);
        saveLp.topMargin = dp(14);
        card.addView(save, saveLp);
        TextView status = txt(12.5f, ProfilePage.Companion.getMUTED(),
                              "", false);
        status.setTag("status");
        LinearLayout.LayoutParams statusLp =
            new LinearLayout.LayoutParams(-1, -2);
        statusLp.topMargin = dp(8);
        card.addView(status, statusLp);
        return card;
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

    public void close() {
        open = false;
        animate().alpha(0.0f).setDuration(120L)
            .withEndAction(new Runnable() {
                public void run() {
                    if (!open) setVisibility(8);
                }
            }).start();
    }

    public String debugNameText$app_release() {
        Editable text = nameField.getText();
        String value = text == null ? null : text.toString();
        return value == null ? "" : value;
    }

    public int debugTopInset$app_release() {
        return insetTop;
    }

    public Function1 getOnActivatePlace() { return onActivatePlace; }
    public Function0 getOnAlarmTest() { return onAlarmTest; }
    public Function0 getOnBack() { return onBack; }
    public Function0 getOnDelete() { return onDelete; }
    public Function0 getOnOpen() { return onOpen; }
    public Function0 getOnOpenExactAlarmSettings() {
        return onOpenExactAlarmSettings;
    }
    public Function0 getOnOpenNotificationSettings() {
        return onOpenNotificationSettings;
    }
    public Function0 getOnPickImage() { return onPickImage; }
    public Function1 getOnSaveName() { return onSaveName; }
    public Function2 getOnSavePlace() { return onSavePlace; }
    public Function1 getOnStopPlace() { return onStopPlace; }

    public boolean isPageOpen() {
        return open;
    }

    public void open() {
        open = true;
        setVisibility(0);
        requestApplyInsets();
        applyInsetsNow();
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(140L).start();
        if (onOpen != null) onOpen.invoke();
    }

    public void refreshPermissions$app_release(boolean notifications,
                                              boolean exact) {
        if (notifState != null) {
            notifState.setText(notifications
                ? "الإشعارات مفتوحة — منبه المناوبة سيظهر."
                : "الإشعارات مقفولة — منبه المناوبة لن يظهر.");
            notifState.setTextColor(notifications
                ? ProfilePage.Companion.getMUTED()
                : ProfilePage.Companion.getORANGE());
        }
        if (notifAction != null) {
            notifAction.setVisibility(notifications ? 8 : 0);
        }
        if (exactState != null) {
            exactState.setText(exact
                ? "المنبه دقيق — يعمل في وقته."
                : "المنبه غير دقيق — قد يتأخر. اسمح بـ«المنبهات والتذكيرات».");
            exactState.setTextColor(exact
                ? ProfilePage.Companion.getMUTED()
                : ProfilePage.Companion.getORANGE());
        }
        if (exactAction != null) {
            exactAction.setVisibility(exact ? 8 : 0);
        }
    }

    public void render(String name, String phone,
                       SettingsPage.Place home, SettingsPage.Place work,
                       String activeKey) {
        if (name == null) throw new NullPointerException("name");
        avatarView.setText(RiderName.INSTANCE.initial(name));
        nameField.setText(name);
        nameField.setSelection(nameField.getText().length());
        bindPlace("home", home, activeKey);
        bindPlace("work", work, activeKey);
    }

    public void setInsets$app_release(int top, int bottom) {
        insetTop = top;
        insetBottom = bottom;
        if (headerView != null) {
            ViewGroup.LayoutParams raw = headerView.getLayoutParams();
            if (raw == null) throw new NullPointerException(
                "null cannot be cast to non-null type "
                    + "android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) raw;
            lp.height = dp(64) + top;
            headerView.setLayoutParams(lp);
            headerView.setPadding(0, top, 0, 0);
        }
        View child = getChildAt(0);
        if (child == null) throw new NullPointerException(
            "null cannot be cast to non-null type android.view.View");
        child.setPadding(0, 0, 0, bottom);
    }

    public void setOnActivatePlace(Function1 value) {
        onActivatePlace = value;
    }
    public void setOnAlarmTest(Function0 value) { onAlarmTest = value; }
    public void setOnBack(Function0 value) { onBack = value; }
    public void setOnDelete(Function0 value) { onDelete = value; }
    public void setOnOpen(Function0 value) { onOpen = value; }
    public void setOnOpenExactAlarmSettings(Function0 value) {
        onOpenExactAlarmSettings = value;
    }
    public void setOnOpenNotificationSettings(Function0 value) {
        onOpenNotificationSettings = value;
    }
    public void setOnPickImage(Function0 value) { onPickImage = value; }
    public void setOnSaveName(Function1 value) { onSaveName = value; }
    public void setOnSavePlace(Function2 value) { onSavePlace = value; }
    public void setOnStopPlace(Function1 value) { onStopPlace = value; }

    public void setPhotoPreview(String path) {
        if (path == null) throw new NullPointerException("path");
        Drawable drawable = Drawable.createFromPath(path);
        if (drawable != null) avatarView.setBackground(drawable);
        View preview = findViewWithTag("previewNote");
        // حرفيًا كما في smali الأصلي: الشرط مقلوب (if-nez يقفز للنهاية)
        if (preview == null) preview.setVisibility(0);
    }

    public void setPlaceStatus(String key, String text, boolean danger) {
        if (key == null) throw new NullPointerException("key");
        if (text == null) throw new NullPointerException("text");
        TextView view = (TextView) findViewWithTag(key + "Status");
        if (view != null) {
            view.setText(text);
            view.setTextColor(danger ? ProfilePage.Companion.getDANGER()
                                     : ProfilePage.Companion.getMUTED());
        }
    }

    public void setStatus(String text, boolean danger) {
        if (text == null) throw new NullPointerException("text");
        statusLine.setText(text);
        statusLine.setTextColor(danger ? ProfilePage.Companion.getDANGER()
                                       : ProfilePage.Companion.getMUTED());
    }

    public void togglePlace(String key) {
        if (key == null) throw new NullPointerException("key");
        if (!expanded.add(key)) expanded.remove(key);
        View body = findViewWithTag(key + "Body");
        if (body != null) {
            body.setVisibility(expanded.contains(key) ? 0 : 8);
        }
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public static void render$default(dev.togo.rider.offlinemap.SettingsPage a0, java.lang.String a1, java.lang.String a2, dev.togo.rider.offlinemap.SettingsPage.Place a3, dev.togo.rider.offlinemap.SettingsPage.Place a4, java.lang.String a5, int a6, java.lang.Object a7) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.SettingsPageDefault.render$default(a0, a1, a2, a3, a4, a5, a6, a7);
        return;
    }
    public static void setPlaceStatus$default(dev.togo.rider.offlinemap.SettingsPage a0, java.lang.String a1, java.lang.String a2, boolean a3, int a4, java.lang.Object a5) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.SettingsPageDefault.setPlaceStatus$default(a0, a1, a2, a3, a4, a5);
        return;
    }
    public static void setStatus$default(dev.togo.rider.offlinemap.SettingsPage a0, java.lang.String a1, boolean a2, int a3, java.lang.Object a4) {
        dev.togo.rider.source18419.RemainingDefaults18482Source.SettingsPageDefault.setStatus$default(a0, a1, a2, a3, a4);
        return;
    }
    public static final class Place {

        protected final double lat;
        protected final double lng;

        public Place(double lat, double lng) {
            this.lat = lat;
            this.lng = lng;
        }

        public final double getLat() { return lat; }
        public final double component1() { return lat; }
        public final double getLng() { return lng; }
        public final double component2() { return lng; }
        public final SettingsPage.Place copy(double lat, double lng) {
            return new SettingsPage.Place(lat, lng);
        }

        public static SettingsPage.Place copy$default(SettingsPage.Place self, double lat, double lng,
                int mask, Object marker) {
            if ((mask & 1) != 0) lat = self.lat;
            if ((mask & 2) != 0) lng = self.lng;
            return self.copy(lat, lng);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof SettingsPage.Place)) return false;
            SettingsPage.Place o = (SettingsPage.Place) other;
            if (Double.compare(lat, o.lat) != 0) return false;
            if (Double.compare(lng, o.lng) != 0) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Double.hashCode(lat);
            result = result * 31 + Double.hashCode(lng);
            return result;
        }

        @Override public String toString() {
            return "Place(lat=" + lat
                + ", lng=" + lng
                + ")";
        }
    }
}
