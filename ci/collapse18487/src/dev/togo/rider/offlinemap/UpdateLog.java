package dev.togo.rider.offlinemap;

import android.content.Context;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class UpdateLog {

    private static final String FILE = "update-log.txt";
    private static final int KEEP = 50;
    private static final ArrayDeque lines = new ArrayDeque();

    public UpdateLog() {
    }

    public final synchronized void write(Context context, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        lines.addLast(line);
        while (lines.size() > KEEP) {
            lines.removeFirst();
        }
        if (context == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            boolean first = true;
            for (Object item : lines) {
                if (!first) {
                    sb.append("\n");
                }
                first = false;
                sb.append((String) item);
            }
            FileOutputStream out = new FileOutputStream(
                    new File(context.getFilesDir(), FILE));
            try {
                out.write(sb.toString().getBytes("UTF-8"));
            } finally {
                out.close();
            }
        } catch (Throwable th) {
            // runCatching الأصلية: الفشل صامت
        }
    }

    public final synchronized List tail() {
        return new ArrayList(lines);
    }

    public final File file(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), FILE);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.UpdateLog بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.UpdateLog INSTANCE = new dev.togo.rider.offlinemap.UpdateLog();
}
