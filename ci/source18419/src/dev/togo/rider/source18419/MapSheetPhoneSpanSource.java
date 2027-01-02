package dev.togo.rider.source18419;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Toast;

/** 18470: نقل MapSheet$PhoneSpan حرفيًا (18391: ضغطة التليفون
 * تتصل DIAL بلا إرسال، وأي رقم آخر نسخ فقط؛ 18392: كل رقم
 * قابل للنسخ أزرق -14856488 بلا خط تحت). الغلاف بنفس الاسم
 * public final يرث هذا السورس وisPhone public كما الأصل. */
public class MapSheetPhoneSpanSource extends ClickableSpan {
    private final Context ctx;
    private final String num;
    public final boolean isPhone;

    protected MapSheetPhoneSpanSource(Context ctx, String num,
            boolean isPhone) {
        this.ctx = ctx;
        this.num = num;
        this.isPhone = isPhone;
    }

    public void copyNumber() {
        ((ClipboardManager) this.ctx.getSystemService("clipboard"))
                .setPrimaryClip(ClipData.newPlainText("phone", this.num));
        Toast.makeText(this.ctx,
                "\u0627\u062a\u0646\u0633\u062e \u0627\u0644\u0631\u0642\u0645",
                0).show();
    }

    @Override
    public void onClick(View view) {
        if (!this.isPhone) {
            copyNumber();
            return;
        }
        try {
            this.ctx.startActivity(new Intent(
                    "android.intent.action.DIAL",
                    Uri.parse("tel:" + this.num.replaceAll(
                            "[^0-9+]", ""))));
        } catch (Exception e) {
            copyNumber();
        }
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(-14856488);
        textPaint.setUnderlineText(false);
    }
}
