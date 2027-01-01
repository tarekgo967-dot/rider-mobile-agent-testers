package dev.togo.rider.source18419;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Support102;
import dev.togo.rider.offlinemap.Typefaces;

/**
 * 18458: نقل Support102 (عنقود C4) من smali حرفيًا: ENABLED
 * false والحقول والتفويض لـSupportChatView مع Typefaces.bold()
 * ونسخ الحقول دخولًا وخروجًا في onClick/onDismiss/run، وchip
 * ينسخ ستة حقول دخولًا بلا خروج — كما في الأصل. الغلاف في
 * smali يرث هذا السورس. لا إرسال دعم يُنفَّذ في البوابة.
 */
public class Support102Source implements View.OnClickListener, Runnable,
        DialogInterface.OnDismissListener {
    public static final boolean ENABLED = false;
    public static Support102 current;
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

    public Support102Source(int action) {
        this.action = action;
    }

    private static void bubble(MainActivity activity,
            LinearLayout parent, String text, boolean mine) {
        SupportChatView.bubble(activity, parent, text, mine,
                Typefaces.INSTANCE.bold());
    }

    private static void chip(MainActivity activity, LinearLayout parent,
            String text, Support102 owner) {
        SupportChatView view = new SupportChatView(0);
        view.act = owner.act;
        view.input = owner.input;
        view.msgs = owner.msgs;
        view.scroll = owner.scroll;
        view.dlg = owner.dlg;
        SupportChatView.chip(activity, parent, text, view,
                Typefaces.INSTANCE.bold());
    }

    public static void entry(Context context, LinearLayout parent) {
        SupportChatView.entry(context, parent, Typefaces.INSTANCE.bold());
    }

    private static String http(String url, String method, String body,
            String token) throws Exception {
        return SupportChatView.http(url, method, body, token);
    }

    public static void openChat(MainActivity activity, String orderId) {
        SupportChatView.openChat(activity, orderId,
                Typefaces.INSTANCE.bold());
    }

    private SupportChatView delegateIn() {
        SupportChatView view = new SupportChatView(this.action);
        view.act = this.act;
        view.chip = this.chip;
        view.dlg = this.dlg;
        view.input = this.input;
        view.loaded = this.loaded;
        view.msgs = this.msgs;
        view.scroll = this.scroll;
        view.threadId = this.threadId;
        view.open = this.open;
        view.sending = this.sending;
        view.bold = Typefaces.INSTANCE.bold();
        return view;
    }

    private void delegateOut(SupportChatView view) {
        this.act = view.act;
        this.chip = view.chip;
        this.dlg = view.dlg;
        this.input = view.input;
        this.loaded = view.loaded;
        this.msgs = view.msgs;
        this.scroll = view.scroll;
        this.threadId = view.threadId;
        this.open = view.open;
        this.sending = view.sending;
        this.action = view.action;
    }

    @Override
    public void onClick(View view) {
        SupportChatView delegate = delegateIn();
        delegate.onClick(view);
        delegateOut(delegate);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        SupportChatView delegate = delegateIn();
        delegate.onDismiss(dialog);
        delegateOut(delegate);
    }

    @Override
    public void run() {
        SupportChatView delegate = delegateIn();
        delegate.run();
        delegateOut(delegate);
    }
}
