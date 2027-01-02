package dev.togo.rider.source18419;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/**
 * 18446: نقل وحدة VoiceDurations كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: نفس table الستاتيك volatile وكاش load من
 * voice/durations.json (optDouble افتراضي 2.5، أي Throwable ←
 * emptyMap ويتكاش) وseconds/phraseSeconds (2.5 عند الفراغ/الصفر).
 * load أُعيد بناؤها من smali لأن jadx لخبط runCatching/closeFinally؛
 * سلوك الإغلاق عند الاستثناء محفوظ (closeFinally بالسبب ثم إعادة رمي،
 * والكل يقع في catch الخارجي زي الأصل).
 * VoiceDurations في smali غلاف يرث VoiceDurationsSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص.
 */
/* loaded from: classes.dex */
public class VoiceDurationsSource {
    private static volatile Map table;

    protected VoiceDurationsSource() {
    }

    public final Map load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map map = table;
        if (map != null) {
            return map;
        }
        Map result;
        try {
            InputStream open = context.getAssets().open("voice/durations.json");
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader
                    ? (BufferedReader) inputStreamReader
                    : new BufferedReader(inputStreamReader, 8192);
            String readText;
            try {
                readText = TextStreamsKt.readText(bufferedReader);
            } catch (Throwable th) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th;
            }
            CloseableKt.closeFinally(bufferedReader, null);
            JSONObject jSONObject = new JSONObject(readText);
            HashMap hashMap = new HashMap(jSONObject.length());
            Iterator keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = (String) keys.next();
                Intrinsics.checkNotNull(next);
                hashMap.put(next, Double.valueOf(jSONObject.optDouble(next, 2.5d)));
            }
            result = hashMap;
        } catch (Throwable th) {
            result = MapsKt.emptyMap();
        }
        table = result;
        return result;
    }

    public final Double seconds(Context context, String clip) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clip, "clip");
        return (Double) load(context).get(clip);
    }

    public final double phraseSeconds(Context context, List clips) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clips, "clips");
        Map load = load(context);
        if (load.isEmpty() || clips.isEmpty()) {
            return 2.5d;
        }
        Iterator it = clips.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            Double d2 = (Double) load.get((String) it.next());
            d += d2 != null ? d2.doubleValue() : 2.5d;
        }
        if (d <= 0.0d) {
            return 2.5d;
        }
        return d;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.nav.voice.VoiceDurations بنفس الترتيب
    public static dev.togo.rider.offlinemap.nav.voice.VoiceDurations clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.nav.voice.VoiceDurations();
    }
}
