package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.offlinemap.Support102;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;

/**
 * 18427: نقل وحدة Support102 كاملة (محادثة الدعم) من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر. ENABLED في smali (false حاليًا).
 */
public final class SupportChatView implements View.OnClickListener, Runnable,
        DialogInterface.OnDismissListener {
    public static SupportChatView current;

    public MainActivity act;
    public int action;
    public String chip;
    public Dialog dlg;
    public EditText input;
    public String loaded;
    public LinearLayout msgs;
    public boolean open;
    public ScrollView scroll;
    public boolean sending;
    public String threadId;
    public Typeface bold;

    public SupportChatView(int action) {
        this.action = action;
    }

    public static void bubble(MainActivity activity, LinearLayout parent,
                              String text, boolean mine, Typeface bold) {
        FrameLayout frame = new FrameLayout(activity);
        parent.getLayoutDirection();
        int textColor = mine ? -1 : -0xeee7d9;
        int bgColor = mine ? -0xd95e5 : -1;
        TextView view = Ui102View.tv(activity, text, 15f, textColor, false, bold);
        if (mine) view.setTypeface(bold);
        int padH = Ui102View.dp(activity, 13);
        int padV = Ui102View.dp(activity, 9);
        view.setPadding(padH, padV, padH, padV);
        view.setBackground(Ui102View.bg(activity, bgColor, 18));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-2, -2);
        lp.gravity = mine ? 0x800005 : 0x800003;
        frame.addView(view, lp);
        LinearLayout.LayoutParams frameLp = Ui102View.lp(-1, -2);
        frameLp.bottomMargin = Ui102View.dp(activity, 8);
        parent.addView(frame, frameLp);
    }

    public static void chip(MainActivity activity, LinearLayout parent, String text,
                            SupportChatView owner, Typeface bold) {
        TextView button = UiButtonView.button(activity, text, -1, -0xeee7d9,
            40, 99, 14f, bold);
        SupportChatView listener = new SupportChatView(5);
        listener.chip = text;
        listener.bold = bold;
        current = owner;
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams lp = Ui102View.lp(0, -2);
        lp.weight = 1f;
        int margin = Ui102View.dp(activity, 4);
        lp.leftMargin = margin;
        lp.rightMargin = margin;
        parent.addView(button, lp);
    }

    public static void entry(Context context, LinearLayout parent, Typeface bold) {
        TextView button = UiButtonView.button(context, "التواصل مباشرة مع الدعم",
            -1, -0xeee7d9, 52, 14, 16f, bold);
        SupportChatView listener = new SupportChatView(1);
        listener.bold = bold;
        button.setOnClickListener(listener);
        if (!Support102.ENABLED) button.setVisibility(8);
        LinearLayout.LayoutParams lp = Ui102View.lp(-1, -2);
        lp.topMargin = Ui102View.dp(context, 12);
        parent.addView(button, lp);
    }

    public static String http(String method, String url, String body, String jwt)
            throws Exception {
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod(method);
        conn.setConnectTimeout(15000);
        conn.setReadTimeout(15000);
        conn.setRequestProperty("Authorization", "Bearer " + jwt);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Prefer", "return=representation");
        if (body != null) {
            conn.setDoOutput(true);
            OutputStream out = conn.getOutputStream();
            out.write(body.getBytes("UTF-8"));
            out.close();
        }
        InputStream in = conn.getResponseCode() < 300
            ? conn.getInputStream() : conn.getErrorStream();
        if (in == null) return "[]";
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] chunk = new byte[4096];
        int read;
        while ((read = in.read(chunk)) > 0) buffer.write(chunk, 0, read);
        in.close();
        return buffer.toString("UTF-8");
    }

    public static void openChat(MainActivity activity, String title, Typeface bold) {
        if (!Support102.ENABLED) {
            Ui102View.toast(activity,
                "التواصل مع الدعم متوقف مؤقتًا. بياناتك محفوظة.");
            return;
        }
        SupportChatView owner = new SupportChatView(0);
        owner.act = activity;
        owner.open = true;
        owner.bold = bold;
        Dialog dialog = new Dialog(activity);
        owner.dlg = dialog;
        dialog.requestWindowFeature(1);
        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(1);
        root.setLayoutDirection(1);
        root.setBackgroundColor(-1);
        LinearLayout header = new LinearLayout(activity);
        header.setOrientation(0);
        header.setLayoutDirection(1);
        header.setGravity(0x10);
        header.setBackgroundColor(-0x94ee);
        int headerPad = Ui102View.dp(activity, 18);
        header.setPadding(headerPad, 0, headerPad, 0);
        TextView headerTitle = Ui102View.tv(activity, "التواصل مباشرة مع الدعم",
            17f, -1, true, bold);
        LinearLayout.LayoutParams titleLp = Ui102View.lp(0, -2);
        titleLp.weight = 1f;
        header.addView(headerTitle, titleLp);
        TextView back = Ui102View.tv(activity, "‹ رجوع لأقسام الدعم", 14f, -1,
            false, bold);
        SupportChatView backListener = new SupportChatView(2);
        backListener.dlg = dialog;
        backListener.bold = bold;
        back.setOnClickListener(backListener);
        header.addView(back);
        root.addView(header, Ui102View.lp(-1, Ui102View.dp(activity, 62)));
        if (title == null) title = "محادثة عامة مع الدعم";
        TextView subtitle = Ui102View.tv(activity, title, 12f, -0x948d80,
            false, bold);
        int subPadH = Ui102View.dp(activity, 18);
        int subPadV = Ui102View.dp(activity, 12);
        subtitle.setPadding(subPadH, subPadV, subPadH, subPadV);
        root.addView(subtitle);
        ScrollView scroll = new ScrollView(activity);
        owner.scroll = scroll;
        LinearLayout msgs = new LinearLayout(activity);
        msgs.setOrientation(1);
        msgs.setLayoutDirection(1);
        int msgsPad = Ui102View.dp(activity, 14);
        msgs.setPadding(msgsPad, msgsPad, msgsPad, msgsPad);
        owner.msgs = msgs;
        scroll.addView(msgs);
        LinearLayout.LayoutParams scrollLp = Ui102View.lp(-1, 0);
        scrollLp.weight = 1f;
        root.addView(scroll, scrollLp);
        LinearLayout chips = new LinearLayout(activity);
        chips.setOrientation(0);
        chips.setLayoutDirection(1);
        chip(activity, chips, "مشكلة في الخريطة", owner, bold);
        chip(activity, chips, "مشكلة في الطلب", owner, bold);
        chip(activity, chips, "مشكلة في المحفظة", owner, bold);
        chip(activity, chips, "اقتراح", owner, bold);
        root.addView(chips);
        LinearLayout composer = new LinearLayout(activity);
        composer.setOrientation(0);
        composer.setLayoutDirection(1);
        composer.setGravity(0x10);
        int composerPad = Ui102View.dp(activity, 10);
        composer.setPadding(composerPad, composerPad, composerPad, composerPad);
        EditText input = new EditText(activity);
        input.setHint("اكتب مشكلتك أو رسالتك…");
        InputFilter[] filters = new InputFilter[2000];
        filters[0] = new InputFilter.LengthFilter(2000);
        input.setFilters(filters);
        owner.input = input;
        LinearLayout.LayoutParams inputLp = Ui102View.lp(0, -2);
        inputLp.weight = 1f;
        composer.addView(input, inputLp);
        TextView send = UiButtonView.button(activity, "➤", -0xd95e5, -1,
            46, 23, 20f, bold);
        SupportChatView sendListener = new SupportChatView(3);
        sendListener.bold = bold;
        current = owner;
        send.setOnClickListener(sendListener);
        composer.addView(send);
        root.addView(composer);
        dialog.setContentView(root);
        dialog.setOnDismissListener(owner);
        if (dialog.getWindow() != null) dialog.getWindow().setLayout(-1, -1);
        dialog.show();
        owner.action = 4;
        new Thread(owner).start();
    }

    @Override
    public void onClick(View view) {
        if (action == 1) {
            Context context = view.getContext();
            if (context instanceof MainActivity) {
                openChat((MainActivity) context, null, bold);
            }
            return;
        }
        if (action == 2) {
            if (dlg != null) dlg.dismiss();
            return;
        }
        SupportChatView owner = current;
        if (owner == null) return;
        if (action == 5) {
            EditText input = owner.input;
            String text = chip + ": ";
            input.setText(text);
            input.setSelection(text.length());
            input.requestFocus();
            return;
        }
        if (action == 3) {
            if (owner.sending) return;
            String text = owner.input.getText().toString().trim();
            if (text.length() == 0) return;
            owner.loaded = text;
            owner.sending = true;
            owner.action = 6;
            new Thread(owner).start();
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        open = false;
    }

    private static final String BASE =
        "https://ep-noisy-feather-b72o2ma5.apirest.c-13.us-east-1.aws.neon.tech/neondb/rest/v1/";

    @Override
    public void run() {
        if (action == 8) {
            if (!open) return;
            action = 4;
            new Thread(this).start();
            return;
        }
        if (action == 4) {
            try {
                String subject = Session.INSTANCE.subject(act);
                if (subject.length() == 0) return;
                String jwt = Session.INSTANCE.jwt(act);
                String threads = http("GET",
                    BASE + "support_threads?select=id,status,resolved_at&courier_id=eq."
                        + subject
                        + "&status=eq.open&resolved_at=is.null&order=updated_at.desc&limit=1",
                    null, jwt);
                JSONArray threadArray = new JSONArray(threads);
                if (threadArray.length() != 0) {
                    threadId = threadArray.optJSONObject(0).optString("id");
                    loaded = http("GET",
                        BASE + "support_messages?select=id,sender,body,created_at,read_by_courier&courier_id=eq."
                            + subject + "&thread_id=eq." + threadId
                            + "&order=created_at.asc",
                        null, jwt);
                } else {
                    loaded = "[]";
                }
                action = 7;
                act.runOnUiThread(this);
                SupportChatView poll = new SupportChatView(8);
                poll.act = act;
                poll.open = open;
                poll.bold = bold;
                current = this;
                new Handler(Looper.getMainLooper()).postDelayed(poll, 30000);
            } catch (Throwable ignored) {
            }
            return;
        }
        if (action == 6) {
            try {
                String subject = Session.INSTANCE.subject(act);
                String jwt = Session.INSTANCE.jwt(act);
                String body = loaded;
                String thread = threadId;
                if (thread == null) {
                    thread = UUID.randomUUID().toString();
                    JSONObject threadJson = new JSONObject();
                    threadJson.put("id", thread);
                    threadJson.put("courier_id", subject);
                    http("POST", BASE + "support_threads",
                        threadJson.toString(), jwt);
                    threadId = thread;
                }
                JSONObject message = new JSONObject();
                message.put("id", UUID.randomUUID().toString());
                message.put("thread_id", thread);
                message.put("courier_id", subject);
                message.put("sender", "courier");
                message.put("body", body);
                http("POST", BASE + "support_messages", message.toString(), jwt);
            } catch (Throwable ignored) {
            }
            sending = false;
            action = 4;
            new Thread(this).start();
            return;
        }
        if (action == 7) {
            if (msgs == null) return;
            msgs.removeAllViews();
            JSONArray array = null;
            boolean parseFailed = false;
            if (loaded != null) {
                try {
                    array = new JSONArray(loaded);
                    if (array.length() == 0) array = null;
                } catch (Throwable ignored) {
                    parseFailed = true;
                }
            }
            if (parseFailed) {
                // smali: خطأ التحليل يقفز للتمرير بلا رسالة فارغة
            } else if (array == null) {
                TextView empty = Ui102View.tv(act, "كيف يمكننا مساعدتك؟", 17f,
                    -0xeee7d9, true, bold);
                empty.setGravity(0x11);
                msgs.addView(empty);
            } else {
                try {
                    for (int i = 0; i < array.length(); i++) {
                        JSONObject row = array.optJSONObject(i);
                        if (row == null) continue;
                        bubble(act, msgs, row.optString("body"),
                            "courier".equals(row.optString("sender")), bold);
                    }
                } catch (Throwable ignored) {
                }
            }
            if (scroll != null) scroll.fullScroll(130);
        }
    }
}
