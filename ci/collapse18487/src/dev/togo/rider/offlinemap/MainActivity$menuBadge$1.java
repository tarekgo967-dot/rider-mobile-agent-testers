package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.RatingPage;
import dev.togo.rider.source18419.*;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MainActivity$menuBadge$1 extends Lambda implements Function0 {

    public final MainActivity this$0;

    public MainActivity$menuBadge$1(MainActivity this_0) {
        super(0);
        this.this$0 = this_0;
    }

    @Override
    public final Object invoke() {
        RatingPage ratingPage = MainActivity.access$ratingPage(this.this$0);
        String str = "";
        String str2 = "";
        String str3 = null;
        String str4 = null;
        String str5 = null;
        boolean z = false;
        JSONObject json = this.this$0.ratingJson;
        int optInt;
        if (json != null && (optInt = json.optInt("score_max", 0)) > 0) {
            str = ((int) Math.round((json.optDouble("score") / optInt) * 100.0d)) + "٪";
            str2 = json.optString("week_start", "") + " ← " + json.optString("week_end", "");
            JSONObject components = json.optJSONObject("components");
            if (components != null) {
                JSONObject shiftStart = components.optJSONObject("shift_start");
                int optInt4;
                if (shiftStart != null && (optInt4 = shiftStart.optInt("max", 0)) > 0) {
                    str3 = pts(optInt4);
                }
                JSONObject work = components.optJSONObject("work_execution");
                int optInt3;
                if (work != null && (optInt3 = work.optInt("max", 0)) > 0) {
                    str4 = pts(optInt3);
                }
                JSONObject recording = components.optJSONObject("recording_accuracy");
                int optInt2;
                if (recording != null && (optInt2 = recording.optInt("max", 0)) > 0) {
                    str5 = pts(optInt2);
                }
                z = true;
            }
        }
        ratingPage.setData(str, str2, str3, str4, str5, z, null);
        ratingPage.open();
        return Unit.INSTANCE;
    }

    private final String pts(int i) {
        return i + " نقطة";
    }
    // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
    public final void invoke() {
        invoke();
        return;
    }
}
