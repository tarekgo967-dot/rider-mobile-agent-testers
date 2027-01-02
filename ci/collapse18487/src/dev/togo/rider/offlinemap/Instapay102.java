package dev.togo.rider.offlinemap;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.source18419.*;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public class Instapay102 implements View.OnClickListener, Runnable {

    public static Instapay102 current;
    public static boolean pollStarted;
    public static boolean rejShown;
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

    public Instapay102(int action) {
        this.action = action;
    }

    private static void addBeforeLast(LinearLayout parent, View child) {
        InstapayView.addBeforeLast(parent, child);
    }

    public static void attach(SupportSheet sheet, LinearLayout parent) {
        InstapayView.attach(sheet, parent, Typefaces.INSTANCE.bold());
    }

    private static void invRow(Context context, LinearLayout parent,
            String label, String value) {
        InstapayView.invRow(context, parent, label, value,
                Typefaces.INSTANCE.bold());
    }

    private static boolean isSeen(Context context, String claimId) {
        return InstapayView.isSeen(context, claimId);
    }

    private static void markSeen(Context context, String claimId) {
        InstapayView.markSeen(context, claimId);
    }

    public static boolean onResult(MainActivity activity,
            int requestCode, int resultCode, Intent intent) {
        return InstapayView.onResult(activity, requestCode, resultCode,
                intent);
    }

    private static void processBitmap(Instapay102 owner, Bitmap bitmap,
            String source) {
        InstapayView view = new InstapayView(0);
        view.act = owner.act;
        view.preview = owner.preview;
        view.previewText = owner.previewText;
        view.sendBtn = owner.sendBtn;
        InstapayView.processBitmap(view, bitmap, source);
        owner.b64 = view.b64;
        owner.source = view.source;
    }

    private static void rejBtn(MainActivity activity,
            LinearLayout parent, String text, int bg, int fg, int action,
            String claimId, String orderId, JSONObject row) {
        InstapayView.rejBtn(activity, parent, text, bg, fg, action,
                claimId, orderId, row, Typefaces.INSTANCE.bold());
    }

    private static void rowBtn(Context context, LinearLayout parent,
            String text, int bg, int fg, int action, Instapay102 owner) {
        InstapayView.rowBtn(context, parent, text, bg, fg, action,
                new InstapayView(0), Typefaces.INSTANCE.bold());
    }

    private static Bitmap scaleTo(Bitmap bitmap, int maxSide) {
        return InstapayView.scaleTo(bitmap, maxSide);
    }

    private static void showRejection(MainActivity activity,
            JSONObject row) {
        InstapayView.showRejection(activity, row,
                Typefaces.INSTANCE.bold());
    }

    public static void startPoll(MainActivity activity) {
        InstapayView.startPoll(activity, Typefaces.INSTANCE.bold());
    }

    private static String tryCompress(Bitmap bitmap) {
        return InstapayView.tryCompress(bitmap);
    }

    private InstapayView delegateIn() {
        InstapayView view = new InstapayView(this.action);
        view.act = this.act;
        view.b64 = this.b64;
        view.claimId = this.claimId;
        view.dlg = this.dlg;
        view.maps = this.maps;
        view.orderId = this.orderId;
        view.phone = this.phone;
        view.preview = this.preview;
        view.previewText = this.previewText;
        view.resultMsg = this.resultMsg;
        view.sendBtn = this.sendBtn;
        view.sheet = this.sheet;
        view.source = this.source;
        view.resultOk = this.resultOk;
        view.bold = Typefaces.INSTANCE.bold();
        return view;
    }

    private void delegateOut(InstapayView view) {
        this.act = view.act;
        this.b64 = view.b64;
        this.claimId = view.claimId;
        this.dlg = view.dlg;
        this.maps = view.maps;
        this.orderId = view.orderId;
        this.phone = view.phone;
        this.preview = view.preview;
        this.previewText = view.previewText;
        this.resultMsg = view.resultMsg;
        this.sendBtn = view.sendBtn;
        this.sheet = view.sheet;
        this.source = view.source;
        this.resultOk = view.resultOk;
        this.action = view.action;
    }

    @Override
    public void onClick(View view) {
        InstapayView delegate = delegateIn();
        delegate.onClick(view);
        delegateOut(delegate);
    }

    @Override
    public void run() {
        InstapayView delegate = delegateIn();
        delegate.run();
        delegateOut(delegate);
    }
    public static class RejOk implements android.content.DialogInterface.OnClickListener {

        public dev.togo.rider.offlinemap.Instapay102 owner;

        public RejOk(
                dev.togo.rider.offlinemap.Instapay102 owner) {
            this.owner = owner;
        }
        // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
        public void onClick(android.content.DialogInterface a0, int a1) {
            dev.togo.rider.source18419.RemainingSmall18482Source.Instapay102RejOkSmall.onClick(this, a0, a1);
            return;
        }
    }
}
