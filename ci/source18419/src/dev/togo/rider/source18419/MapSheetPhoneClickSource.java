package dev.togo.rider.source18419;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.Toast;

/** 18470: نقل MapSheet$PhoneClick حرفيًا (نسخ الرقم للحافظة
 * + توست «اتنسخ الرقم»). بلا مراجع خارج ملفه في tree169
 * (ميت لكن محفوظ، لا كنس يتامى)؛ مكرر منطق copyNumber في
 * PhoneSpan كما الأصل، وقراره لطارق. */
public class MapSheetPhoneClickSource
        implements View.OnClickListener {
    private final Context ctx;
    private final String num;

    protected MapSheetPhoneClickSource(Context ctx, String num) {
        this.ctx = ctx;
        this.num = num;
    }

    @Override
    public void onClick(View view) {
        ((ClipboardManager) this.ctx.getSystemService("clipboard"))
                .setPrimaryClip(ClipData.newPlainText("phone", this.num));
        Toast.makeText(this.ctx,
                "\u0627\u062a\u0646\u0633\u062e \u0627\u0644\u0631\u0642\u0645",
                0).show();
    }
}
