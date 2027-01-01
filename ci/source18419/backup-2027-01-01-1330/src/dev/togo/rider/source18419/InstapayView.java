package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.FileProvider;

import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.Instapay102;
import dev.togo.rider.offlinemap.LocationSource;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.SupportSheet;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

/**
 * 18428: نقل وحدة Instapay102 كاملة (مطالبة إنستاباي: صورة/إرسال/
 * متابعة رفض) من smali إلى سورس Java مترجم، تكافؤ سطر بسطر.
 * الحقول الستاتيك pollStarted/rejShown في smali.
 */
public final class InstapayView implements View.OnClickListener, Runnable {
    public static InstapayView current;

    public MainActivity act;
    public int action;
    public String b64;
    public String claimId;
    public Dialog dlg;
    public String maps;
    public String orderId;
    public String phone;
    public ImageView preview;
    public TextView previewText;
    public String resultMsg;
    public boolean resultOk;
    public TextView sendBtn;
    public SupportSheet sheet;
    public String source;
    public Typeface bold;

    public InstapayView(int action) {
        this.action = action;
    }

    public static void addBeforeLast(LinearLayout parent, View child) {
        int index = parent.getChildCount() - 1;
        if (index >= 0) {
            parent.addView(child, index);
        } else {
            parent.addView(child);
        }
    }

    public static void attach(SupportSheet sheet, LinearLayout parent, Typeface bold) {
        Context context = sheet.getContext();
        String orderId = SupportSheet.access$getOrderId$p(sheet);
        InstapayView owner = new InstapayView(0);
        owner.bold = bold;
        current = owner;
        owner.sheet = sheet;
        owner.orderId = orderId;
        if (context instanceof MainActivity) owner.act = (MainActivity) context;
        OrdersPage.Order order = null;
        OrdersPage.Order currentOrder = MainActivity.currentOrder;
        if (currentOrder != null && currentOrder.getId() != null
                && currentOrder.getId().equals(orderId)) {
            order = currentOrder;
        }
        String name = order != null ? order.getCustomerName() : null;
        if (name == null) name = "عميل";
        String due = "المبلغ غير متحقق";
        if (order != null && order.getCustomerDue() != null
                && order.getCustomerDue().length() != 0) {
            due = order.getCustomerDue();
        }
        TextView title = Ui102View.tv(context, name + " - المطلوب " + due,
            13f, -0x9b8b75, false, bold);
        title.setGravity(0x11);
        addBeforeLast(parent, title);
        View divider = new View(context);
        divider.setBackgroundColor(-0x344718);
        LinearLayout.LayoutParams dividerLp =
            Ui102View.lp(-1, Ui102View.dp(context, 1));
        dividerLp.topMargin = Ui102View.dp(context, 10);
        dividerLp.bottomMargin = Ui102View.dp(context, 2);
        divider.setLayoutParams(dividerLp);
        addBeforeLast(parent, divider);
        FrameLayout frame = new FrameLayout(context);
        android.graphics.drawable.GradientDrawable frameBg =
            Ui102View.bgStroke(context, -1, 16, -0x344718, 2);
        frameBg.setStroke(Ui102View.dp(context, 1), -0x344718,
            Ui102View.dp(context, 8), Ui102View.dp(context, 6));
        frame.setBackground(frameBg);
        int framePad = Ui102View.dp(context, 12);
        frame.setPadding(framePad, framePad, framePad, framePad);
        frame.setMinimumHeight(Ui102View.dp(context, 104));
        ImageView preview = new ImageView(context);
        preview.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        preview.setMaxHeight(Ui102View.dp(context,
            SupportInstapayRules.PREVIEW_MAX_HEIGHT_DP));
        preview.setAdjustViewBounds(SupportInstapayRules.PREVIEW_ADJUST_VIEW_BOUNDS);
        frame.addView(preview);
        owner.preview = preview;
        TextView previewText = Ui102View.tv(context,
            "معاينة صورة التحويل\nالصورة إجبارية قبل الإرسال",
            14f, -0x9b8b75, false, bold);
        previewText.setGravity(0x11);
        frame.addView(previewText);
        owner.previewText = previewText;
        LinearLayout.LayoutParams frameLp = Ui102View.lp(-1, -2);
        frameLp.topMargin = Ui102View.dp(context, 10);
        frame.setLayoutParams(frameLp);
        addBeforeLast(parent, frame);
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(0);
        row.setLayoutDirection(1);
        rowBtn(context, row, "تصوير شاشة التحويل", -1, -0xa1da70, 1, owner, bold);
        rowBtn(context, row, "تحميل من التليفون", -1, -0xa1da70, 2, owner, bold);
        LinearLayout.LayoutParams rowLp = Ui102View.lp(-1, -2);
        rowLp.topMargin = Ui102View.dp(context, 10);
        row.setLayoutParams(rowLp);
        addBeforeLast(parent, row);
        TextView send = UiButtonView.button(context, "إرسال إلى الدعم",
            -0x48602f, -1, 52, 16, 17f, bold);
        send.setEnabled(SupportInstapayRules.instapaySendEnabled(false));
        InstapayView sendListener = new InstapayView(3);
        sendListener.bold = bold;
        send.setOnClickListener(sendListener);
        owner.sendBtn = send;
        LinearLayout.LayoutParams sendLp = Ui102View.lp(-1, -2);
        sendLp.topMargin = Ui102View.dp(context, 10);
        send.setLayoutParams(sendLp);
        addBeforeLast(parent, send);
    }

    public static void invRow(Context context, LinearLayout parent, String label,
                              String value, Typeface bold) {
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(0);
        row.setLayoutDirection(1);
        int padV = Ui102View.dp(context, 8);
        row.setPadding(0, padV, 0, padV);
        TextView labelView = Ui102View.tv(context, label, 14f, -0x9b8b75,
            false, bold);
        LinearLayout.LayoutParams labelLp = Ui102View.lp(0, -2);
        labelLp.weight = 1f;
        row.addView(labelView, labelLp);
        if (value == null) value = "—";
        row.addView(Ui102View.tv(context, value, 14f, -0xeee7d9, true, bold));
        addBeforeLast(parent, row);
    }

    public static boolean isSeen(Context context, String claimId) {
        if (claimId == null) return false;
        try {
            String seen = context.getSharedPreferences("rider-rej102", 0)
                .getString("seen", "[]");
            JSONArray array = new JSONArray(seen);
            for (int i = 0; i < array.length(); i++) {
                if (claimId.equals(array.optString(i))) return true;
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    public static void markSeen(Context context, String claimId) {
        if (claimId == null) return;
        try {
            android.content.SharedPreferences prefs =
                context.getSharedPreferences("rider-rej102", 0);
            JSONArray array = new JSONArray(prefs.getString("seen", "[]"));
            array.put(claimId);
            JSONArray trimmed = new JSONArray();
            int start = array.length() - 50;
            if (start < 0) start = 0;
            for (int i = start; i < array.length(); i++) {
                trimmed.put(array.optString(i));
            }
            prefs.edit().putString("seen", trimmed.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    public static boolean onResult(MainActivity activity, int requestCode,
                                   int resultCode, Intent data) {
        Log.i("RiderSupport", "instapay-result req=" + requestCode
            + " res=" + resultCode + " data=" + (data != null));
        if (requestCode != 4712 && requestCode != 4713) return false;
        if (resultCode == -1 && current != null) {
            try {
                Bitmap bitmap;
                String source;
                if (requestCode == 4713) {
                    File file = new File(activity.getCacheDir(), "instapay102.jpg");
                    bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                    source = "camera";
                } else {
                    if (data == null || data.getData() == null) return true;
                    bitmap = BitmapFactory.decodeFileDescriptor(
                        activity.getContentResolver()
                            .openFileDescriptor(data.getData(), "r")
                            .getFileDescriptor());
                    source = "gallery";
                }
                Log.i("RiderSupport",
                    bitmap != null ? "instapay-bitmap ok" : "instapay-bitmap NULL");
                if (bitmap != null) {
                    processBitmap(current, bitmap, source);
                    return true;
                }
            } catch (Throwable t) {
                Log.e("RiderSupport", t.getClass().getName());
                if (t.getMessage() != null) Log.e("RiderSupport", t.getMessage());
            }
            Ui102View.toast(activity, "تعذّرت معالجة الصورة");
        }
        return true;
    }

    public static void processBitmap(InstapayView owner, Bitmap bitmap, String source) {
        Bitmap scaled = scaleTo(bitmap, 1600);
        String encoded = tryCompress(scaled);
        if (encoded == null) {
            scaled = scaleTo(bitmap, 900);
            encoded = tryCompress(scaled);
        }
        if (encoded == null) {
            Ui102View.toast(owner.act,
                "الصورة كبيرة. صوّر الشاشة مرة أخرى من مسافة قريبة.");
            return;
        }
        owner.b64 = encoded;
        owner.source = source;
        owner.preview.setImageBitmap(scaled);
        owner.previewText.setVisibility(8);
        owner.sendBtn.setEnabled(SupportInstapayRules.instapaySendEnabled(true));
        owner.sendBtn.setBackground(Ui102View.bg(owner.act, -0xa1da70, 16));
    }

    public static void rejBtn(MainActivity activity, LinearLayout parent, String text,
                              int bg, int textColor, int action, String phone,
                              String maps, JSONObject row, Typeface bold) {
        TextView button = UiButtonView.button(activity, text, bg, textColor,
            52, 12, 15f, bold);
        InstapayView listener = new InstapayView(action);
        listener.act = activity;
        listener.phone = phone;
        listener.maps = maps;
        listener.bold = bold;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams lp = Ui102View.lp(0, -2);
        lp.weight = 1f;
        int margin = Ui102View.dp(activity, 4);
        lp.leftMargin = margin;
        lp.rightMargin = margin;
        parent.addView(button, lp);
    }

    public static void rowBtn(Context context, LinearLayout parent, String text,
                              int bg, int textColor, int action, InstapayView owner,
                              Typeface bold) {
        TextView button = UiButtonView.button(context, text, bg, textColor,
            52, 12, 14f, bold);
        button.setSingleLine(true);
        int padH = Ui102View.dp(context, 6);
        button.setPadding(padH, 0, padH, 0);
        button.setTextColor(-0xa1da70);
        button.setBackground(Ui102View.bgStroke(context, -1, 16, -0x344718, 1));
        InstapayView listener = new InstapayView(action);
        listener.bold = bold;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams lp = Ui102View.lp(0, -2);
        lp.weight = 1f;
        int margin = Ui102View.dp(context, 4);
        lp.leftMargin = margin;
        lp.rightMargin = margin;
        parent.addView(button, lp);
    }

    public static Bitmap scaleTo(Bitmap bitmap, int maxSide) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int max = Math.max(width, height);
        if (max > maxSide) {
            float ratio = (float) maxSide / (float) max;
            int newWidth = Math.max((int) (width * ratio), 1);
            int newHeight = Math.max((int) (height * ratio), 1);
            return Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true);
        }
        return bitmap;
    }

    public static void showRejection(MainActivity activity, JSONObject row,
                                     Typeface bold) {
        Instapay102.rejShown = true;
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(1);
        content.setLayoutDirection(1);
        content.addView(Ui102View.tv(activity,
            "أوردر " + row.optString("reference"), 13f, -0x948d80, false, bold));
        String reason = row.optString("reject_reason");
        if (reason == null || reason.length() == 0) reason = "لم يُذكر سبب.";
        TextView reasonView = Ui102View.tv(activity, reason, 14f, -0xeee7d9,
            false, bold);
        reasonView.setBackground(Ui102View.bgStroke(activity, -0x10d0e, 12,
            -0x13536, 1));
        int reasonPad = Ui102View.dp(activity, 12);
        reasonView.setPadding(reasonPad, reasonPad, reasonPad, reasonPad);
        LinearLayout.LayoutParams reasonLp = Ui102View.lp(-1, -2);
        reasonLp.topMargin = Ui102View.dp(activity, 10);
        content.addView(reasonView, reasonLp);
        String phone = row.optString("phone").replaceAll("\\s+", "");
        if (phone.length() != 0) {
            content.addView(Ui102View.tv(activity, "رقم العميل", 12f, -0x948d80,
                false, bold));
            TextView phoneView = Ui102View.tv(activity, phone, 17f, -0xeee7d9,
                true, bold);
            phoneView.setTextDirection(3);
            content.addView(phoneView);
        }
        String maps = null;
        if (!row.isNull("latitude") && !row.isNull("longitude")) {
            maps = "https://www.google.com/maps?q=" + row.optDouble("latitude")
                + "," + row.optDouble("longitude");
        } else {
            maps = row.optString("location_link");
            if (maps.length() == 0) maps = null;
        }
        LinearLayout buttons = new LinearLayout(activity);
        buttons.setOrientation(0);
        buttons.setLayoutDirection(1);
        if (phone.length() != 0) {
            rejBtn(activity, buttons, "اتصال بالعميل", -0xf0ddc8, -1, 5,
                phone, maps, row, bold);
        }
        if (maps != null) {
            rejBtn(activity, buttons, "فتح اللوكيشن", -0xd95e5, -1, 6,
                phone, maps, row, bold);
        }
        content.addView(buttons);
        final InstapayView owner = new InstapayView(7);
        owner.act = activity;
        owner.claimId = row.optString("claim_id");
        owner.bold = bold;
        owner.dlg = Ui102View.sheet(activity, "المطالبة مرفوضة", content, null, null,
            "تم", new DialogInterface.OnClickListener() {
                @Override public void onClick(DialogInterface dialog, int which) {
                    owner.onClick(null);
                }
            }, -0x110e11, 16, bold);
    }

    public static void startPoll(MainActivity activity, Typeface bold) {
        if (Instapay102.pollStarted) return;
        Instapay102.pollStarted = true;
        InstapayView job = new InstapayView(11);
        job.act = activity;
        job.bold = bold;
        new Handler(Looper.getMainLooper()).postDelayed(job, 9000);
    }

    public static String tryCompress(Bitmap bitmap) {
        int quality = 72;
        while (quality >= 30) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, out);
            String encoded = Base64.encodeToString(out.toByteArray(), 2);
            if (encoded.length() <= 93936) return encoded;
            quality -= 10;
        }
        return null;
    }

    @Override
    public void onClick(View view) {
        InstapayView owner = action >= 5 ? this : current;
        if (owner == null || owner.act == null) return;
        MainActivity activity = owner.act;
        if (action == 1) {
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File file = new File(activity.getCacheDir(), "instapay102.jpg");
                intent.putExtra("output", FileProvider.getUriForFile(activity,
                    "dev.togo.rider.offlinemap.updates", file));
                intent.addFlags(3);
                activity.startActivityForResult(intent, 4713);
            } catch (Throwable t) {
                Ui102View.toast(activity, "تعذّرت معالجة الصورة");
            }
            return;
        }
        if (action == 2) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            activity.startActivityForResult(intent, 4712);
            return;
        }
        if (action == 3) {
            if (owner.b64 == null) return;
            owner.sendBtn.setEnabled(false);
            owner.sendBtn.setText("جاري التسجيل…");
            owner.action = 4;
            new Thread(owner).start();
            return;
        }
        if (action == 5) {
            if (phone == null) return;
            activity.startActivity(new Intent("android.intent.action.DIAL",
                Uri.parse("tel:" + phone)));
            return;
        }
        if (action == 6) {
            if (maps == null) return;
            activity.startActivity(new Intent("android.intent.action.VIEW",
                Uri.parse(maps)));
            return;
        }
        if (action == 7) {
            markSeen(activity, claimId);
            if (dlg != null) {
                dlg.dismiss();
                Instapay102.rejShown = false;
            }
        }
    }

    @Override
    public void run() {
        if (action == 11) {
            action = 9;
            new Thread(this).start();
            InstapayView next = new InstapayView(11);
            next.act = act;
            next.bold = bold;
            new Handler(Looper.getMainLooper()).postDelayed(next, 60000);
            return;
        }
        if (action == 4) {
            resultOk = false;
            resultMsg = null;
            try {
                JSONObject body = new JSONObject();
                body.put("order_id", orderId);
                body.put("source_event_id", UUID.randomUUID().toString());
                body.put("image_base64", b64);
                body.put("image_mime", "image/jpeg");
                body.put("image_source", source);
                SimpleDateFormat format = new SimpleDateFormat(
                    "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                format.setTimeZone(TimeZone.getTimeZone("UTC"));
                body.put("device_at", format.format(new Date()));
                Object gps = JSONObject.NULL;
                if (act.location != null) {
                    LocationSource.Fix fix = act.location.getLastFix();
                    if (fix != null) {
                        JSONObject gpsJson = new JSONObject();
                        gpsJson.put("lat", fix.getLat());
                        gpsJson.put("lng", fix.getLng());
                        gpsJson.put("acc", (double) fix.getAccuracyMeters());
                        gps = gpsJson;
                    }
                }
                body.put("gps", gps);
                String jwt = Session.INSTANCE.jwt(act);
                if (jwt == null) jwt = "";
                GatewayClient.Answer answer = new PostgrestClient(jwt)
                    .riderPost("/rider/rider_instapay_claim",
                        SmallUnitsView.homeWrap(body));
                resultOk = answer.getOk();
                if (answer.getData() != null) {
                    resultMsg = answer.getData().optString("message");
                }
            } catch (Throwable ignored) {
            }
            action = 8;
            act.runOnUiThread(this);
            return;
        }
        if (action == 8) {
            if (resultOk) {
                Ui102View.toast(act, "أُرسلت المطالبة إلى الدعم");
                if (sheet != null) sheet.close();
                act.home102Reload();
                try {
                    new File(act.getCacheDir(), "instapay102.jpg").delete();
                } catch (Throwable ignored) {
                }
            } else {
                String message = resultMsg;
                if (message == null || message.length() == 0) {
                    message = "تعذّرت إرسال المطالبة. أعد المحاولة.";
                }
                Ui102View.toast(act, message);
                sendBtn.setEnabled(true);
                sendBtn.setText("إرسال إلى الدعم");
            }
            return;
        }
        if (action == 9) {
            if (Instapay102.rejShown) return;
            try {
                String jwt = Session.INSTANCE.jwt(act);
                if (jwt == null || jwt.length() == 0) return;
                GatewayClient.Answer answer = new PostgrestClient(jwt)
                    .rpc("rider_instapay_claim_state", new JSONObject());
                if (!answer.getOk() || answer.getData() == null) return;
                JSONArray rows = answer.getData().optJSONArray("rows");
                if (rows == null) rows = answer.getData().optJSONArray("data");
                if (rows == null) return;
                for (int i = 0; i < rows.length(); i++) {
                    JSONObject row = rows.optJSONObject(i);
                    if (row == null) continue;
                    if (!"rejected".equals(row.optString("state"))) continue;
                    if (isSeen(act, row.optString("claim_id"))) continue;
                    resultMsg = row.toString();
                    action = 10;
                    act.runOnUiThread(this);
                    return;
                }
            } catch (Throwable ignored) {
            }
            return;
        }
        if (action == 10) {
            if (resultMsg == null || Instapay102.rejShown) return;
            try {
                showRejection(act, new JSONObject(resultMsg), bold);
            } catch (Throwable ignored) {
            }
        }
    }
}
