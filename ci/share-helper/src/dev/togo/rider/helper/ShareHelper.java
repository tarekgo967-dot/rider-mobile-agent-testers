package dev.togo.rider.helper;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Amount share, exact copy of 498 amount-share.js behaviour, with Tarek's
 * two approved differences: the preview card is exactly centred on screen,
 * and it disappears once sharing is launched (WhatsApp/chooser).
 * No explanatory strip is shown to the rider.
 */
public final class ShareHelper {
    private static final String TAG = "RiderOfflineMap";
    private static boolean busy;

    private ShareHelper() {}

    static final class Model {
        String phone, id, name, ref;
        long goods, shipping, due, paid;
        boolean same(Model o) {
            return o != null && phone.equals(o.phone) && id.equals(o.id)
                && name.equals(o.name) && ref.equals(o.ref)
                && goods == o.goods && shipping == o.shipping
                && due == o.due && paid == o.paid;
        }
    }

    // ---- pure validation (498 model/phoneNumber, unit tested in CI) ----
    public static String phoneNumber(String value) {
        if (value == null) return null;
        String s = value.trim().replaceAll("[\\s().\\-]", "");
        if (s.matches("01[0125]\\d{8}")) s = "20" + s.substring(1);
        else if (s.startsWith("+")) s = s.substring(1);
        else if (s.startsWith("00")) s = s.substring(2);
        return s.matches("[1-9]\\d{7,14}") ? s : null;
    }

    public static long minor(String v) {
        if (v == null || !v.matches("\\d+")) throw new IllegalStateException("المبلغ غير متحقق");
        try {
            long x = Long.parseLong(v);
            if (x > 9007199254740991L) throw new IllegalStateException("المبلغ خارج النطاق");
            return x;
        } catch (NumberFormatException e) {
            throw new IllegalStateException("المبلغ خارج النطاق");
        }
    }

    /** WhatsApp chat address for the customer, no typing/searching by rider */
    public static String whatsappJid(String phone) {
        return phone + "@s.whatsapp.net";
    }

    /** direct WhatsApp package only; never a generic chooser */
    public static String whatsappPackage(boolean consumer, boolean business) {
        if (consumer) return "com.whatsapp";
        if (business) return "com.whatsapp.w4b";
        return null;
    }

    /** returns {goodsRemaining, shippingRemaining, due, paid} or throws Arabic 498 message */
    public static long[] amounts(String goods, String shipping, String gp, String sp, String due) {
        long g = minor(goods), s = minor(shipping), a = minor(gp), b = minor(sp), d = minor(due);
        if (a > g || b > s || g + s - a - b != d)
            throw new IllegalStateException("تفاصيل المبلغ لا تطابق المطلوب الحالي. راجع الإدارة.");
        return new long[]{g - a, s - b, d, a + b};
    }

    // ---- entry point called from onShareClick ----
    public static void open(final Activity act, final String orderId) {
        if (act == null || orderId == null || orderId.length() == 0) return;
        synchronized (ShareHelper.class) {
            if (busy) return;
            busy = true;
        }
        Log.i(TAG, "amount-share open order=" + orderId);
        new Thread(new Runnable() {
            public void run() {
                try {
                    final Model m = fetch(act, orderId);
                    final Bitmap bmp = image(act, m);
                    act.runOnUiThread(new Runnable() {
                        public void run() {
                            synchronized (ShareHelper.class) { busy = false; }
                            try { show(act, orderId, m, bmp); }
                            catch (Throwable e) { Log.i(TAG, "amount-share show failed " + e); toast(act, "تعذرت المشاركة."); }
                        }
                    });
                } catch (final Throwable e) {
                    Log.i(TAG, "amount-share open failed " + e);
                    act.runOnUiThread(new Runnable() {
                        public void run() {
                            synchronized (ShareHelper.class) { busy = false; }
                            toast(act, msg(e));
                        }
                    });
                }
            }
        }, "amount-share").start();
    }

    private static String msg(Throwable e) {
        String m = e == null ? null : e.getMessage();
        return (m == null || m.length() == 0) ? "تعذرت المشاركة." : m;
    }

    private static void toast(Activity act, String s) {
        Toast.makeText(act, s, Toast.LENGTH_LONG).show();
    }

    // ---- fresh data + validation, twice (open and share), like 498 ----
    private static Model fetch(Activity act, String orderId) throws Exception {
        Class<?> sessionCls = Class.forName("dev.togo.rider.offlinemap.Session");
        Object session = sessionCls.getField("INSTANCE").get(null);
        String jwt = (String) sessionCls.getMethod("jwt", Context.class).invoke(session, act);
        if (jwt == null || jwt.trim().length() == 0)
            throw new IllegalStateException("المشاركة متاحة بعد التحقق من قاعدة التشغيل فقط.");

        Class<?> apiCls = Class.forName("dev.togo.rider.offlinemap.DataApiClient");
        Object api = apiCls.getConstructor(String.class).newInstance(jwt);

        Object stateOut = apiCls.getMethod("state").invoke(api);
        JSONObject state = outcomeRow(stateOut);
        JSONObject assignment = find(state == null ? null : state.optJSONArray("orders"), orderId);

        JSONObject p = new JSONObject();
        p.put("p", new JSONObject());
        Object termsOut = apiCls.getMethod("rpc", String.class, JSONObject.class)
            .invoke(api, "trip_support_state", p);
        JSONObject termsRow = outcomeRow(termsOut);
        JSONObject terms = find(termsRow == null ? null : termsRow.optJSONArray("order_terms"), orderId);

        if (assignment == null
                || "reported".equals(assignment.optString("state"))
                || "reported".equals(assignment.optString("status")))
            throw new IllegalStateException("لم يعد الطلب نشطًا. حدّث الطلبات.");
        if (terms == null)
            throw new IllegalStateException("تفاصيل المبلغ غير متاحة الآن. لم تُنشأ صورة.");

        long[] a = amounts(str(terms, "goods_minor"), str(terms, "shipping_minor"),
            str(terms, "company_goods_paid_minor"), str(terms, "company_shipping_paid_minor"),
            str(assignment, "customer_due_minor"));

        String rawPhone = first(assignment, "phone", "customer_phone", "mobile", "phone_number");
        String phone = phoneNumber(rawPhone);
        if (phone == null)
            throw new IllegalStateException("رقم العميل غير صالح. راجع بيانات الطلب.");

        Model m = new Model();
        m.phone = phone;
        m.id = orderId;
        m.name = first(assignment, "customer_name");
        if (m.name.length() == 0) m.name = "عميل";
        m.ref = first(assignment, "ref", "invoice_no", "reference");
        m.goods = a[0]; m.shipping = a[1]; m.due = a[2]; m.paid = a[3];
        return m;
    }

    private static JSONObject outcomeRow(Object out) throws Exception {
        if (out == null) return null;
        boolean ok = (Boolean) out.getClass().getMethod("getOk").invoke(out);
        if (!ok) return null;
        return (JSONObject) out.getClass().getMethod("getRow").invoke(out);
    }

    private static JSONObject find(JSONArray arr, String id) {
        if (arr == null) return null;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.optJSONObject(i);
            if (o != null && id.equals(o.optString("id"))) return o;
        }
        return null;
    }

    private static String str(JSONObject o, String k) {
        if (o == null || o.isNull(k)) return null;
        Object v = o.opt(k);
        if (v instanceof Number) {
            double d = ((Number) v).doubleValue();
            if (d == Math.floor(d) && !Double.isInfinite(d)) return String.valueOf((long) d);
        }
        return String.valueOf(v);
    }

    private static String first(JSONObject o, String... keys) {
        for (String k : keys) {
            String v = o.optString(k, "");
            if (v != null && v.trim().length() > 0 && !"null".equals(v)) return v;
        }
        return "";
    }

    // ---- summary image, 498 canvas coordinates ----
    private static Typeface font(Activity act, String asset, int style) {
        try { return Typeface.createFromAsset(act.getAssets(), asset); }
        catch (Throwable e) { return Typeface.create(Typeface.SANS_SERIF, style); }
    }

    private static String num(long minor) {
        NumberFormat f = NumberFormat.getInstance(Locale.US);
        f.setMaximumFractionDigits(2);
        f.setMinimumFractionDigits(0);
        return f.format(minor / 100.0);
    }

    private static void text(Canvas c, String s, float x, float y, float max,
                             Paint p, Paint.Align align) {
        p.setTextAlign(align);
        String a = s == null ? "" : s;
        while (p.measureText(a) > max && a.length() > 1)
            a = a.substring(0, a.length() - 2) + "…";
        c.drawText(a, x, y, p);
    }

    private static Paint paint(Typeface tf, float size, int color) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setTypeface(tf);
        p.setTextSize(size);
        p.setColor(color);
        return p;
    }

    static Bitmap image(Activity act, Model m) {
        int h = m.paid > 0 ? 870 : 800;
        Bitmap bmp = Bitmap.createBitmap(720, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        Typeface regular = font(act, "fonts/OrdersArabic-400.ttf", Typeface.NORMAL);
        Typeface semi = font(act, "fonts/OrdersArabic-600.ttf", Typeface.BOLD);
        int ink = Color.parseColor("#12263c");
        int grey = Color.parseColor("#64748b");

        c.drawColor(Color.WHITE);
        Paint bg = new Paint();
        bg.setColor(Color.parseColor("#0f2238"));
        c.drawRect(0, 0, 720, 140, bg);

        try {
            InputStream in = act.getAssets().open("startup-logo.png");
            Bitmap logo = BitmapFactory.decodeStream(in);
            in.close();
            if (logo != null) {
                float lh = logo.getHeight() * 190f / logo.getWidth();
                c.drawBitmap(logo, null, new RectF(475, 70 - lh / 2, 665, 70 + lh / 2),
                    new Paint(Paint.FILTER_BITMAP_FLAG));
            }
        } catch (Throwable ignored) {}

        text(c, "ملخص الطلب", 260, 83, 220, paint(regular, 23, Color.parseColor("#d3dde8")), Paint.Align.CENTER);
        text(c, "طلب " + m.ref, 665, 204, 610, paint(regular, 24, grey), Paint.Align.RIGHT);
        text(c, m.name, 665, 270, 610, paint(semi, 30, ink), Paint.Align.RIGHT);

        Paint line = new Paint();
        line.setColor(Color.parseColor("#e5e9ef"));
        line.setStrokeWidth(1);
        c.drawLine(55, 310, 665, 310, line);

        text(c, m.paid > 0 ? "المنتجات المتبقية" : "قيمة المنتجات", 665, 375, 330, paint(regular, 24, ink), Paint.Align.RIGHT);
        text(c, "ج.م " + num(m.goods), 55, 375, 260, paint(regular, 27, ink), Paint.Align.LEFT);
        text(c, m.paid > 0 ? "الشحن المتبقي" : "الشحن", 665, 448, 330, paint(regular, 24, ink), Paint.Align.RIGHT);
        text(c, "ج.م " + num(m.shipping), 55, 448, 260, paint(regular, 27, ink), Paint.Align.LEFT);

        float y = 500;
        if (m.paid > 0) {
            text(c, "مدفوع سابقًا للشركة: " + num(m.paid) + " ج.م", 665, 515, 610, paint(regular, 21, grey), Paint.Align.RIGHT);
            y = 570;
        }
        Paint box = new Paint(Paint.ANTI_ALIAS_FLAG);
        box.setColor(Color.parseColor("#fff1e6"));
        c.drawRoundRect(new RectF(50, y, 670, y + 140), 24, 24, box);
        text(c, "المطلوب دفعه", 640, y + 82, 260, paint(regular, 25, ink), Paint.Align.RIGHT);
        text(c, "ج.م " + num(m.due), 80, y + 85, 300, paint(semi, 43, ink), Paint.Align.LEFT);
        text(c, "ملخص للمبلغ المطلوب، وليس إيصال سداد", 360, y + 205, 630, paint(regular, 20, grey), Paint.Align.CENTER);
        return bmp;
    }

    // ---- centred preview card (498 dialog, centred exactly) ----
    private static int dp(Activity act, float v) {
        return Math.round(v * act.getResources().getDisplayMetrics().density);
    }

    private static GradientDrawable rounded(int fill, int stroke, float radiusDp, Activity act) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(dp(act, radiusDp));
        if (stroke != 0) d.setStroke(Math.max(1, dp(act, 1)), stroke);
        return d;
    }

    private static void show(final Activity act, final String orderId, final Model m, Bitmap bmp) {
        if (act.isFinishing()) return;
        Typeface regular = font(act, "fonts/OrdersArabic-400.ttf", Typeface.NORMAL);
        Typeface semi = font(act, "fonts/OrdersArabic-600.ttf", Typeface.BOLD);
        int ink = Color.parseColor("#12263c");

        LinearLayout card = new LinearLayout(act);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        card.setBackground(rounded(Color.WHITE, 0, 20, act));
        int pad = dp(act, 18);
        card.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(act);
        title.setText("مشاركة");
        title.setTextSize(18);
        title.setTypeface(semi);
        title.setTextColor(ink);
        title.setGravity(Gravity.RIGHT);
        card.addView(title);

        TextView recipient = new TextView(act);
        recipient.setText(m.name + " · \u2066+" + m.phone + "\u2069");
        recipient.setTextSize(13);
        recipient.setTypeface(regular);
        recipient.setTextColor(ink);
        recipient.setGravity(Gravity.RIGHT);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rp.topMargin = dp(act, 4);
        rp.bottomMargin = dp(act, 10);
        card.addView(recipient, rp);

        ImageView img = new ImageView(act);
        img.setImageBitmap(bmp);
        img.setAdjustViewBounds(true);
        img.setScaleType(ImageView.ScaleType.FIT_CENTER);
        img.setBackground(rounded(Color.WHITE, Color.parseColor("#e5e9ef"), 14, act));
        img.setClipToOutline(true);
        card.addView(img, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final TextView status = new TextView(act);
        status.setTextSize(12);
        status.setTypeface(regular);
        status.setTextColor(ink);
        status.setGravity(Gravity.RIGHT);

        final Button share = new Button(act);
        share.setText("مشاركة");
        share.setTextSize(13);
        share.setTypeface(semi);
        share.setTextColor(Color.WHITE);
        share.setBackground(rounded(Color.parseColor("#0f2238"), 0, 12, act));
        share.setAllCaps(false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        sp.topMargin = dp(act, 12);
        sp.bottomMargin = dp(act, 8);
        card.addView(share, sp);

        final Button cancel = new Button(act);
        cancel.setText("إلغاء");
        cancel.setTextSize(13);
        cancel.setTypeface(semi);
        cancel.setTextColor(ink);
        cancel.setBackground(rounded(Color.WHITE, Color.parseColor("#cbd5e1"), 12, act));
        cancel.setAllCaps(false);
        card.addView(cancel, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout.LayoutParams stp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        stp.topMargin = dp(act, 8);
        card.addView(status, stp);

        ScrollView scroll = new ScrollView(act);
        scroll.addView(card);

        final Dialog dialog = new Dialog(act);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(scroll);
        Window w = dialog.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            w.setDimAmount(0.6f);
            w.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            DisplayMetrics dm = act.getResources().getDisplayMetrics();
            int width = Math.min(dp(act, 440), dm.widthPixels - dp(act, 24));
            int maxH = Math.round(dm.heightPixels * 0.90f);
            w.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
            w.setGravity(Gravity.CENTER); // exactly centred, not bottom/side
            scroll.setLayoutParams(new FrameLayout.LayoutParams(width, ViewGroup.LayoutParams.WRAP_CONTENT));
            // cap height at 90% like 498 max-height:90dvh, content scrolls inside
            card.measure(View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            if (card.getMeasuredHeight() > maxH)
                w.setLayout(width, maxH);
        }
        cancel.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { dialog.dismiss(); }
        });
        share.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                synchronized (ShareHelper.class) {
                    if (busy) return;
                    busy = true;
                }
                share.setEnabled(false);
                cancel.setEnabled(false);
                status.setText("جارٍ تجهيز المشاركة…");
                new Thread(new Runnable() {
                    public void run() {
                        try {
                            Model fresh = fetch(act, orderId);
                            if (!fresh.same(m))
                                throw new IllegalStateException("تغيّرت بيانات الطلب. أغلق المعاينة وافتحها مجددًا.");
                            final Intent intent = shareIntent(act, m);
                            act.runOnUiThread(new Runnable() {
                                public void run() {
                                    synchronized (ShareHelper.class) { busy = false; }
                                    try {
                                        act.startActivity(intent); // WhatsApp, customer chat
                                        dialog.dismiss(); // card served its purpose, disappears
                                        Log.i(TAG, "amount-share launched whatsapp order=" + orderId);
                                    } catch (ActivityNotFoundException e) {
                                        share.setEnabled(true);
                                        cancel.setEnabled(true);
                                        status.setText("واتساب مش متثبت على الجهاز. لم يُرسل شيء.");
                                    } catch (Throwable e) {
                                        toast(act, "تعذرت المشاركة. لم يرسل التطبيق أي رسالة.");
                                    }
                                }
                            });
                        } catch (final Throwable e) {
                            Log.i(TAG, "amount-share share failed " + e);
                            act.runOnUiThread(new Runnable() {
                                public void run() {
                                    synchronized (ShareHelper.class) { busy = false; }
                                    share.setEnabled(true);
                                    cancel.setEnabled(true);
                                    status.setText(msg(e));
                                }
                            });
                        }
                    }
                }, "amount-share-send").start();
            }
        });
        dialog.show();
        Window w2 = dialog.getWindow();
        if (w2 != null) {
            WindowManager.LayoutParams lp2 = w2.getAttributes();
            lp2.gravity = Gravity.CENTER;
            lp2.y = -dp(act, 14); // centre on full screen, not below status bar
            w2.setAttributes(lp2);
        }
        Log.i(TAG, "amount-share preview shown centred order=" + orderId);
    }

    private static boolean installed(Activity act, String pkg) {
        try {
            act.getPackageManager().getPackageInfo(pkg, 0);
            return true;
        } catch (Throwable e) {
            return false;
        }
    }

    private static Intent shareIntent(Activity act, Model m) throws Exception {
        Bitmap bmp = image(act, m);
        File dir = new File(act.getCacheDir(), "amount-share");
        if (!dir.exists()) dir.mkdirs();
        File file = new File(dir, "amount-" + m.id + ".png");
        FileOutputStream out = new FileOutputStream(file);
        bmp.compress(Bitmap.CompressFormat.PNG, 100, out);
        out.close();

        Class<?> fp = Class.forName("androidx.core.content.FileProvider");
        Method getUri = fp.getMethod("getUriForFile", Context.class, String.class, File.class);
        Uri uri = (Uri) getUri.invoke(null, act, act.getPackageName() + ".updates", file);

        // 498 mechanism: image goes to WhatsApp on the customer's own chat,
        // addressed by his number. No generic chooser, no typing/searching.
        String pkg = whatsappPackage(installed(act, "com.whatsapp"),
                                     installed(act, "com.whatsapp.w4b"));
        if (pkg == null)
            throw new IllegalStateException("واتساب مش متثبت على الجهاز. لم يُرسل شيء.");
        act.grantUriPermission(pkg, uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("image/png");
        send.setPackage(pkg);
        send.putExtra(Intent.EXTRA_STREAM, uri);
        send.putExtra("jid", whatsappJid(m.phone));
        send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        return send;
    }
}
