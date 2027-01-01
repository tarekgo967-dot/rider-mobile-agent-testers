package dev.togo.rider.source18419;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.Typefaces;
import kotlin.jvm.functions.Function4;

/**
 * 18458: نقل Home103 (عنقود C4) من smali حرفيًا: الستاتيك
 * channelCode/channelJson/diagView والحقول والتفويض لـ
 * Home103View مع Typefaces.bold()، وonClick/run ينسخان
 * الحقول دخولًا بلا نسخ خروج كما في الأصل. الغلاف في smali
 * يرث هذا السورس.
 */
public class Home103Source implements DialogInterface.OnClickListener,
        View.OnClickListener, Runnable {
    public static String channelCode;
    public static String channelJson;
    public static View diagView;
    public String a;
    public Context act;
    public String b;
    public String c;
    public String code;
    public String d;
    public Function4 fn;
    public String msg;

    public Home103Source() {
    }

    private static View card(Context context, String title,
            String body, String button) {
        return Home103View.card(context, title, body, button,
                Typefaces.INSTANCE.bold());
    }

    private static TextView closeBtn(Context context) {
        return Home103View.closeBtn(context, Typefaces.INSTANCE.bold());
    }

    public static void confirm(Context context, Function4 fn,
            String title, String body, String ok, String cancel) {
        Home103View.confirm(context, fn, title, body, ok, cancel,
                Typefaces.INSTANCE.bold());
    }

    public static void diag(Context context) {
        Home103View.diag(context, Typefaces.INSTANCE.bold());
    }

    private static TextView diagLine(Context context, String text) {
        return Home103View.diagLine(context, text,
                Typefaces.INSTANCE.bold());
    }

    private static String moneyFmt(String value) {
        return Home103View.moneyFmt(value);
    }

    private static void moveChild(LinearLayout parent, int from,
            int to) {
        Home103View.moveChild(parent, from, to);
    }

    public static Context noopCtx(Context context) {
        return Home103View.noopCtx(context);
    }

    public static void show(SupportSheet sheet, LinearLayout parent,
            String handle) {
        Home103View.show(sheet, parent, handle,
                Typefaces.INSTANCE.bold());
    }

    public static void stash(String code, String json) {
        Home103View.stash(code, json);
    }

    private Home103View delegateIn() {
        Home103View view = new Home103View();
        view.a = this.a;
        view.act = this.act;
        view.b = this.b;
        view.c = this.c;
        view.code = this.code;
        view.d = this.d;
        view.fn = this.fn;
        view.msg = this.msg;
        view.bold = Typefaces.INSTANCE.bold();
        return view;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        delegateIn().onClick(dialog, which);
    }

    @Override
    public void onClick(View view) {
        delegateIn().onClick(view);
    }

    @Override
    public void run() {
        delegateIn().run();
    }
}
