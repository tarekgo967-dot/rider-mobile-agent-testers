package dev.togo.rider.source18419;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18455: نقل UpdateLog (object) من smali إلى سورس Java
 * مترجم؛ INSTANCE وclinit في الغلاف، وFILE وKEEP وlines
 * بنفس القيم، وwrite/tail متزامنتان وحد 50 سطرًا وكتابة
 * UTF-8 بلا فشل ظاهر كما في runCatching الأصلية.
 */
public class UpdateLogSource {
    private static final String FILE = "update-log.txt";
    private static final int KEEP = 50;
    private static final ArrayDeque lines = new ArrayDeque();

    protected UpdateLogSource() {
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
    public static dev.togo.rider.offlinemap.UpdateLog clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.UpdateLog();
    }
}
