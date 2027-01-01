package dev.togo.rider.helper;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Break confirm dialog + 30-minute reminder, exact 498 wording. */
public final class BreakHelper {
    private static final String TAG = "RiderBreak";
    public static final long REMINDER_MS = 30L * 60L * 1000L;
    static final int REQ = 49830;
    private static boolean showing;

    private BreakHelper() {}

    public static long reminderAt(long startMs) { return startMs + REMINDER_MS; }

    public static void confirm(final Activity activity, final Runnable onStart) {
        if (activity == null || onStart == null || showing) return;
        showing = true;
        try {
            final Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            float d = activity.getResources().getDisplayMetrics().density;
            int pad = Math.round(22 * d);

            LinearLayout card = new LinearLayout(activity);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setGravity(Gravity.CENTER_HORIZONTAL);
            card.setPadding(pad, pad, pad, Math.round(14 * d));
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(Color.WHITE);
            bg.setCornerRadius(24 * d);
            card.setBackground(bg);
            card.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

            TextView title = new TextView(activity);
            title.setText("بدء استراحة");
            title.setTextColor(Color.rgb(0x0B, 0x2B, 0x44));
            title.setTextSize(24);
            title.setTypeface(Typeface.DEFAULT_BOLD);
            title.setGravity(Gravity.CENTER);
            card.addView(title, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            TextView msg = new TextView(activity);
            msg.setText("أثناء الاستراحة يتوقف اتصال التطبيق تمامًا حتى تضغط إنهاء الاستراحة.");
            msg.setTextColor(Color.rgb(0x2B, 0x3A, 0x4A));
            msg.setTextSize(17);
            msg.setGravity(Gravity.CENTER);
            msg.setLineSpacing(0, 1.25f);
            LinearLayout.LayoutParams mp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            mp.topMargin = Math.round(16 * d);
            mp.bottomMargin = Math.round(20 * d);
            card.addView(msg, mp);

            TextView start = new TextView(activity);
            start.setText("بدء الاستراحة");
            start.setTextColor(Color.WHITE);
            start.setTextSize(18);
            start.setTypeface(Typeface.DEFAULT_BOLD);
            start.setGravity(Gravity.CENTER);
            GradientDrawable btn = new GradientDrawable();
            btn.setColor(Color.rgb(0x0B, 0x2B, 0x44));
            btn.setCornerRadius(14 * d);
            start.setBackground(btn);
            start.setClickable(true);
            card.addView(start, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, Math.round(56 * d)));

            TextView cancel = new TextView(activity);
            cancel.setText("إلغاء");
            cancel.setTextColor(Color.rgb(0x6B, 0x7A, 0x8A));
            cancel.setTextSize(17);
            cancel.setGravity(Gravity.CENTER);
            cancel.setClickable(true);
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, Math.round(48 * d));
            cp.topMargin = Math.round(6 * d);
            card.addView(cancel, cp);

            start.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    v.setEnabled(false);
                    dialog.dismiss();
                    onStart.run();
                }
            });
            cancel.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { dialog.dismiss(); }
            });
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override public void onDismiss(DialogInterface dlg) { showing = false; }
            });
            dialog.setContentView(card);
            Window w = dialog.getWindow();
            if (w != null) {
                w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                int width = Math.round(activity.getResources().getDisplayMetrics().widthPixels * 0.86f);
                w.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
                w.setGravity(Gravity.CENTER);
            }
            dialog.show();
            Log.i(TAG, "break-confirm shown");
        } catch (Throwable t) {
            showing = false;
            Log.e(TAG, "break-confirm failed", t);
        }
    }

    private static PendingIntent pending(Context ctx) {
        Intent i = new Intent(ctx, BreakReminderReceiver.class);
        i.setAction("dev.togo.rider.BREAK_REMINDER");
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= 23) flags |= PendingIntent.FLAG_IMMUTABLE;
        return PendingIntent.getBroadcast(ctx, REQ, i, flags);
    }

    public static void scheduleReminder(Context ctx) {
        try {
            AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
            if (am == null) return;
            long at = reminderAt(System.currentTimeMillis());
            PendingIntent pi = pending(ctx);
            if (Build.VERSION.SDK_INT >= 31 && am.canScheduleExactAlarms()) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
            } else {
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
            }
            Log.i(TAG, "break-reminder scheduled at=" + at);
        } catch (Throwable t) {
            Log.e(TAG, "break-reminder schedule failed", t);
        }
    }

    public static void cancelReminder(Context ctx) {
        try {
            AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
            if (am != null) am.cancel(pending(ctx));
            Log.i(TAG, "break-reminder cancelled");
        } catch (Throwable t) {
            Log.e(TAG, "break-reminder cancel failed", t);
        }
    }
}
