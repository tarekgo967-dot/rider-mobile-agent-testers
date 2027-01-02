package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.SupportSheet$showReason$send$1;

import android.text.Editable;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.offlinemap.SupportSheet$showReason$send$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/**
 * 18458: نقل SupportSheet$showReason$send$1 (عنقود C4) حرفيًا:
 * قصّ السبب وحرّاس reasonValid/canReview/postponeDateValid
 * ونفس النصوص واللوجات وpacked115 وproceed115. الغلاف في
 * smali يحتفظ بـinvoke()V ويفوّض لجسم invoke()Object هنا؛
 * وُسّع وصول الكلاس والكونستركتور إلى public لأن السورس في
 * حزمة أخرى (سابقة install$lambda$2 في 18457)، بلا تغيير
 * توقيع أو سلوك.
 */
public class SupportSheetShowReasonSendSource extends Lambda
        implements Function0 {
    final EditText $field;
    final SupportSheet this$0;
    final String $kind;
    public String packed115;
    public String note115;
    public String order115;

    public SupportSheetShowReasonSendSource(EditText field,
            SupportSheet sheet, String kind) {
        super(0);
        this.$field = field;
        this.this$0 = sheet;
        this.$kind = kind;
    }

    @Override
    public final Object invoke() {
        Editable text = this.$field.getText();
        String obj = text == null || text.toString() == null
                ? null : StringsKt.trim(text.toString()).toString();
        if (obj == null) {
            obj = "";
        }
        String orderId = SupportSheet.access$getOrderId$p(this.this$0);
        if (orderId == null) {
            return Unit.INSTANCE;
        }
        if (!SupportInstapayRules.reasonValid(obj)) {
            Log.i("RiderSupport",
                    "support-claim refused reason=short-note len="
                            + obj.length());
            return Unit.INSTANCE;
        }
        this.note115 = obj;
        this.order115 = orderId;
        if (this.$kind.equals("other")) {
            proceed115();
            return Unit.INSTANCE;
        }
        CheckBox checkBox = this.this$0.decideCustody115;
        if (!DecideRules.canReview(obj,
                checkBox != null && checkBox.isChecked())) {
            Toast.makeText(this.this$0.getContext(),
                    "أكمل السبب وتأكيد العهدة", 0).show();
            return Unit.INSTANCE;
        }
        String date = "";
        if (this.$kind.equals("postpone")
                && this.this$0.decideDate115 != null) {
            date = this.this$0.decideDate115.getText().toString().trim();
            if (!DecideRules.postponeDateValid(date)) {
                Toast.makeText(this.this$0.getContext(),
                        "اكتب اليوم بصيغة سنة-شهر-يوم أو سيبه فاضي",
                        0).show();
                return Unit.INSTANCE;
            }
        }
        this.packed115 = this.$kind + "|" + date;
        this.this$0.showDecideConfirm118(
                (SupportSheet$showReason$send$1) this,
                this.$kind, obj, date);
        return Unit.INSTANCE;
    }

    public final void proceed115() {
        String note = this.note115;
        String order = this.order115;
        Log.i("RiderSupport", "support-claim send kind=" + this.$kind
                + " order=" + order + " note_len=" + note.length());
        Function3 onClaim = this.this$0.getOnClaim();
        if (onClaim != null) {
            String kind = this.$kind;
            if (this.packed115 != null) {
                kind = this.packed115;
            }
            onClaim.invoke(order, kind, note);
        }
        this.this$0.close();
    }
}
