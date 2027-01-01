package dev.togo.rider.source18419;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.widget.Toast;
import dev.togo.rider.offlinemap.Home103;

/**
 * 18454: نقل CrashLog من smali إلى سورس Java مترجم (jadx متقاطعًا
 * مع smali tree153) بنقل حرفي: نفس مفاتيح diag ونص التنبيه
 * وأكواد crash110/crash110-retry وحد 4 أسطر stack؛ كتلة Toast
 * الميتة بعد goto في smali (stage:) لا تُنفذ أصلًا فحُذفت
 * سلوكيًا بلا تغيير، وstartup-fail يُقرأ كما في الأصل.
 * install تنشئ CrashLogSource نفسه معالجًا افتراضيًا وprev في
 * السورس؛ الغلاف يرث install/stage بنفس التوقيعين.
 */
public class CrashLogSource implements Thread.UncaughtExceptionHandler {
    private static Thread.UncaughtExceptionHandler prev;
    private final Context ctx;

    protected CrashLogSource(Context context) {
        this.ctx = context;
    }

    public static final void install(Context context) {
        boolean reported = false;
        try {
            SharedPreferences prefs = context.getSharedPreferences("diag", 0);
            String crash = prefs.getString("crash", "");
            if (crash != null && crash.length() > 0) {
                reported = true;
                Home103 first = new Home103();
                first.act = context;
                first.code = "crash110";
                first.msg = crash;
                prefs.edit().putString("diag_pending", crash).commit();
                Home103 second = new Home103();
                second.act = context;
                second.code = "crash110";
                second.msg = crash;
                new Thread(second).start();
                Toast.makeText(context,
                        "حصلت مشكلة في التطبيق. افتحه تاني، ولو اتكررت بلّغ الإدارة.",
                        1).show();
                prefs.edit().remove("crash").apply();
            }
            if (!reported) {
                String pending = prefs.getString("diag_pending", "");
                if (pending != null && pending.length() > 0) {
                    Home103 retry = new Home103();
                    retry.act = context;
                    retry.code = "crash110-retry";
                    retry.msg = pending;
                    new Thread(retry).start();
                }
            }
            String startupFail = prefs.getString("startup-fail", "");
            if (startupFail != null && startupFail.length() > 0) {
                reported = true;
            }
            String stage = prefs.getString("stage", "");
            if (stage != null && stage.length() > 0) {
                prefs.edit().remove("stage").apply();
            }
            prev = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(
                    new CrashLogSource(context));
        } catch (Throwable th) {
        }
    }

    public static final void stage(Context context, String str) {
        try {
            context.getSharedPreferences("diag", 0).edit()
                    .putString("stage", str).commit();
        } catch (Throwable unused) {
        }
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(th.toString());
            StackTraceElement[] stackTrace = th.getStackTrace();
            int length = stackTrace.length;
            for (int i = 0; i < length && i < 4; i++) {
                sb.append(" | ");
                sb.append(stackTrace[i].toString());
            }
            this.ctx.getSharedPreferences("diag", 0).edit()
                    .putString("crash", sb.toString()).commit();
        } catch (Throwable unused) {
        }
        Thread.UncaughtExceptionHandler previous = prev;
        if (previous != null) {
            previous.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
        }
    }
}
