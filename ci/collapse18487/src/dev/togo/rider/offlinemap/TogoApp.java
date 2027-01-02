package dev.togo.rider.offlinemap;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Process;
import android.widget.Toast;
import dev.togo.rider.offlinemap.CrashLog;
import dev.togo.rider.source18419.*;
import java.io.PrintWriter;
import java.io.StringWriter;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class TogoApp extends Application {

    public TogoApp() {
    }

    public static final class Handler implements Thread.UncaughtExceptionHandler {
        private final TogoApp app;
        private final Thread.UncaughtExceptionHandler prev;

        Handler(TogoApp app) {
            this.app = app;
            this.prev = Thread.getDefaultUncaughtExceptionHandler();
        }

        public void uncaughtException(Thread thread, Throwable th) {
            try {
                StringWriter writer = new StringWriter();
                th.printStackTrace(new PrintWriter(writer));
                String text = writer.toString();
                if (text.length() > 2000) {
                    text = text.substring(0, 2000);
                }
                this.app.getSharedPreferences("diag", 0).edit()
                        .putString("crash", text).commit();
            } catch (Throwable ignored) {
            }
            Thread.UncaughtExceptionHandler previous = this.prev;
            if (previous != null) {
                previous.uncaughtException(thread, th);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(10);
            }
        }
    }

    private void showLast() {
        SharedPreferences prefs = getSharedPreferences("diag", 0);
        String crash = prefs.getString("crash", null);
        if (crash != null && crash.length() > 0) {
            prefs.edit().remove("crash").commit();
            if (crash.length() > 400) {
                crash.substring(0, 400);
            }
            Toast.makeText(this,
                    "حصلت مشكلة في التطبيق. افتحه تاني، ولو اتكررت بلّغ الإدارة.",
                    1).show();
        }
        String startupFail = prefs.getString("startup-fail", null);
        if (startupFail == null || startupFail.length() <= 0) {
            return;
        }
        prefs.edit().remove("startup-fail").commit();
        if (startupFail.length() > 400) {
            startupFail.substring(0, 400);
        }
        Toast.makeText(this,
                "حصلت مشكلة في التطبيق. افتحه تاني، ولو اتكررت بلّغ الإدارة.",
                1).show();
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Thread.setDefaultUncaughtExceptionHandler(new Handler(this));
        CrashLog.install(this);
        try {
            showLast();
        } catch (Throwable th) {
        }
    }
}
