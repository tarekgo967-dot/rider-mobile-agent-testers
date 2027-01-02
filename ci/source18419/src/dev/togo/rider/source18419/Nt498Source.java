package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Nt498$1;
import dev.togo.rider.offlinemap.Nt498$10;
import dev.togo.rider.offlinemap.Nt498$11;
import dev.togo.rider.offlinemap.Nt498$12;
import dev.togo.rider.offlinemap.Nt498$13;
import dev.togo.rider.offlinemap.Nt498$14;
import dev.togo.rider.offlinemap.Nt498$15;
import dev.togo.rider.offlinemap.Nt498$16;
import dev.togo.rider.offlinemap.Nt498$17;
import dev.togo.rider.offlinemap.Nt498$18;
import dev.togo.rider.offlinemap.Nt498$19;
import dev.togo.rider.offlinemap.Nt498$2;
import dev.togo.rider.offlinemap.Nt498$20;
import dev.togo.rider.offlinemap.Nt498$3;
import dev.togo.rider.offlinemap.Nt498$4;
import dev.togo.rider.offlinemap.Nt498$5;
import dev.togo.rider.offlinemap.Nt498$6;
import dev.togo.rider.offlinemap.Nt498$7;
import dev.togo.rider.offlinemap.Nt498$8;
import dev.togo.rider.offlinemap.Nt498$9;
import dev.togo.rider.offlinemap.Nt498$CapScroll;
import dev.togo.rider.offlinemap.Nt498$Cb;
import dev.togo.rider.offlinemap.Nt498$Group;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.HomeOverlay;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.NotificationCenter;
import dev.togo.rider.offlinemap.NotificationPanel;
import dev.togo.rider.offlinemap.Nt498$1;
import dev.togo.rider.offlinemap.Nt498$10;
import dev.togo.rider.offlinemap.Nt498$11;
import dev.togo.rider.offlinemap.Nt498$12;
import dev.togo.rider.offlinemap.Nt498$13;
import dev.togo.rider.offlinemap.Nt498$14;
import dev.togo.rider.offlinemap.Nt498$15;
import dev.togo.rider.offlinemap.Nt498$16;
import dev.togo.rider.offlinemap.Nt498$17;
import dev.togo.rider.offlinemap.Nt498$18;
import dev.togo.rider.offlinemap.Nt498$19;
import dev.togo.rider.offlinemap.Nt498$2;
import dev.togo.rider.offlinemap.Nt498$20;
import dev.togo.rider.offlinemap.Nt498$3;
import dev.togo.rider.offlinemap.Nt498$4;
import dev.togo.rider.offlinemap.Nt498$5;
import dev.togo.rider.offlinemap.Nt498$6;
import dev.togo.rider.offlinemap.Nt498$7;
import dev.togo.rider.offlinemap.Nt498$8;
import dev.togo.rider.offlinemap.Nt498$9;
import dev.togo.rider.offlinemap.Nt498$CapScroll;
import dev.togo.rider.offlinemap.Nt498$Cb;
import dev.togo.rider.offlinemap.Nt498$Group;
import dev.togo.rider.offlinemap.NtLineSpan;
import dev.togo.rider.offlinemap.Typefaces;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;

/** 18466: نقل Nt498 الرئيسي (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول والثوابت والنصوص والدوال وحراس async-guard
 * وaccess$ ال25. الغلاف Nt498 في smali بنفس الاسم والأعلام
 * (public final، كونستركتور private) ويرث هذا السورس؛ لا
 * INSTANCE/Companion في الأصل (static مسطح) وclinit في تهيئة
 * الحقول بترتيب smali. الداخليات $1-$20 وCb/Group/CapScroll
 * نُقلت في 18465 وتُنشأ هنا بغلافاتها. أعلام الوصول حرفية من
 * smali مع بقاء رفع 18465 public للدوال المستعملة من داخليات
 * السورس؛ صادر عبر الباكدجات كله public أصلًا فلا رفع جديد.
 * tight أُعيد بناؤها من smali لفشل jadx فيها. */
public class Nt498Source {

    private static final int BG = -920328;
    private static final int INK = -15656921;
    private static final int MUT = -10193781;
    private static final int PRI = -890341;
    private static final String TAG = "RiderOfflineMap";
    private static MainActivity act;
    private static View card;
    private static View celView;
    private static View detailView;
    private static LinearLayout headerBox;
    private static LinearLayout listBox;
    private static NotificationPanel panelBox;
    private static View pointer;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static List<NotificationCenter.Item> list = new ArrayList();
    private static Boolean ok = null;
    private static long at = 0;
    private static boolean loading = false;
    private static boolean foreground = true;
    private static boolean timersStarted = false;
    private static final Set<String> fly = new HashSet();
    private static final Map<String, List<Nt498$Cb>> flyCbs = new HashMap();
    private static final Map<String, Long> conf = new HashMap();
    private static String pendingDetailId = null;
    private static boolean open = false;
    private static String detailId = null;
    private static String celId = null;
    private static final Pattern TECH = Pattern.compile("^[a-z]+(_[a-z0-9]+)+(\\s+v?\\d+)?$", 2);

    public static void celCheck() {
        try {
            celCheck$orig110();
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard110 celCheck", th);
        }
    }

    public static void ensure(Activity activity) {
        try {
            ensure$orig111(activity);
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntEnsure", th);
        }
    }

    public static void load(boolean z) {
        try {
            load$orig110(z);
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard110 ntLoad", th);
        }
    }

    public static void onResume(Activity activity) {
        try {
            onResume$orig111(activity);
        } catch (Throwable th) {
            Log.e("RiderOfflineMap", "async-guard111 ntOnResume", th);
        }
    }

    protected Nt498Source() {
    }

    public static void ensure$orig111(Activity activity) {
        if (activity instanceof MainActivity) {
            act = (MainActivity) activity;
        }
        if (act == null || timersStarted) {
            return;
        }
        timersStarted = true;
        MAIN.postDelayed(new Nt498$1(), 120000L);
        MAIN.postDelayed(new Nt498$2(), 5000L);
    }

    public static void onResume$orig111(Activity activity) {
        ensure(activity);
        foreground = true;
        load(false);
    }

    public static void onPause() {
        foreground = false;
    }

    public static void fromTap(Activity activity, final String str) {
        ensure(activity);
        pendingDetailId = str;
        load(true);
        MAIN.postDelayed(new Nt498$3(str), 400L);
    }

    private static SharedPreferences prefs() {
        return act.getSharedPreferences("nt498", 0);
    }

    private static boolean onBreak() {
        try {
            if (act != null) {
                return BreakFlag.INSTANCE.isOn(act);
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean offline() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) act.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void observeShift() {
        if (act == null) {
            return;
        }
        try {
            String openShiftId = act.ntShiftKey();
            SharedPreferences prefs = prefs();
            if (openShiftId != null && !openShiftId.isEmpty()) {
                if (!openShiftId.equals(prefs.getString("shift_key", null))) {
                    prefs.edit().putString("shift_key", openShiftId).putLong("shift_open_at", System.currentTimeMillis()).apply();
                }
            }
            if (prefs.getLong("shift_open_at", 0L) != 0 || prefs.getString("shift_key", null) != null) {
                prefs.edit().remove("shift_open_at").remove("shift_key").apply();
            }
        } catch (Exception e) {
        }
    }

    static boolean alert(NotificationCenter.Item item) {
        return item != null && "admin_message".equals(item.getKind()) && ("high".equals(item.priority) || "urgent".equals(item.priority));
    }

    public static boolean pend(NotificationCenter.Item item) {
        return alert(item) && effAck(item) == null;
    }

    static String effOpened(NotificationCenter.Item item) {
        return item.ntOpened != null ? item.ntOpened : item.getOpenedAt();
    }

    static String effRead(NotificationCenter.Item item) {
        return item.ntRead != null ? item.ntRead : item.getReadAt();
    }

    static String effAck(NotificationCenter.Item item) {
        return item.ntAck != null ? item.ntAck : item.getAcknowledgedAt();
    }

    static String effDelivered(NotificationCenter.Item item) {
        return item.ntDelivered != null ? item.ntDelivered : item.deliveredAt;
    }

    public static boolean itemUnread(NotificationCenter.Item item) {
        return effRead(item) == null || pend(item);
    }

    public static boolean itemPending(NotificationCenter.Item item) {
        return pend(item);
    }

    private static boolean useful(NotificationCenter.Item item) {
        return item.getAmountMinor() != null || !(item.reason == null || item.reason.isEmpty()) || (!(item.reference == null || item.reference.isEmpty()) || String.valueOf(item.getBody()).length() > 70);
    }

    private static boolean tech(String str) {
        String trim = str == null ? "" : str.trim();
        return TECH.matcher(trim).matches() || trim.equalsIgnoreCase("system");
    }

    private static String techKey(NotificationCenter.Item item) {
        String[] strArr = {item.getTitle(), item.getBody()};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            if (tech(str)) {
                return str.trim().split("\\s+")[0].toLowerCase(Locale.ROOT);
            }
        }
        return "";
    }

    private static String[] techText(String str) {
        if ("order_removed".equals(str)) {
            return new String[]{"تم إلغاء طلب من رحلتك", "الطلب لم يعد ضمن الرحلة"};
        }
        if ("order_assigned".equals(str)) {
            return new String[]{"تم تكليفك بطلب", "افتح الطلبات لمراجعته"};
        }
        if ("order_updated".equals(str)) {
            return new String[]{"تم تعديل طلب", "افتح الطلبات لمراجعته"};
        }
        if ("system".equals(str)) {
            return new String[]{"تحديث من الإدارة", ""};
        }
        return null;
    }

    static String title(NotificationCenter.Item item) {
        String title = item.getTitle() == null ? "" : item.getTitle();
        if (!tech(title)) {
            return title;
        }
        String[] techText = techText(techKey(item));
        return techText != null ? techText[0] : "تحديث في رحلتك";
    }

    static String body(NotificationCenter.Item item) {
        String body = item.getBody() == null ? "" : item.getBody();
        if (!tech(body)) {
            return body;
        }
        String[] techText = techText(techKey(item));
        return techText != null ? techText[1] : "";
    }

    static long parseIso(String str) {
        if (str == null) {
            return Long.MIN_VALUE;
        }
        try {
            String trim = str.trim();
            String str2 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
            if (trim.endsWith("Z")) {
                String substring = trim.substring(0, trim.length() - 1);
                if (!substring.contains(".")) {
                    str2 = "yyyy-MM-dd'T'HH:mm:ss";
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date parse = simpleDateFormat.parse(substring);
                if (parse == null) {
                    return Long.MIN_VALUE;
                }
                return parse.getTime();
            }
            int max = Math.max(trim.lastIndexOf(43), trim.lastIndexOf(45, 11));
            if (max > 10) {
                String substring2 = trim.substring(0, max);
                Date parse2 = new SimpleDateFormat(substring2.contains(".") ? "yyyy-MM-dd'T'HH:mm:ss.SSSZ" : "yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(substring2 + trim.substring(max).replace(":", ""));
                if (parse2 == null) {
                    return Long.MIN_VALUE;
                }
                return parse2.getTime();
            }
            if (!trim.contains(".")) {
                str2 = "yyyy-MM-dd'T'HH:mm:ss";
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str2, Locale.US);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("Africa/Cairo"));
            Date parse3 = simpleDateFormat2.parse(trim);
            if (parse3 == null) {
                return Long.MIN_VALUE;
            }
            return parse3.getTime();
        } catch (Exception e) {
            return Long.MIN_VALUE;
        }
    }

    private static boolean lagHide(NotificationCenter.Item item) {
        try {
            if (act != null && "order_assigned".equals(item.getKind())) {
                long j = prefs().getLong("shift_open_at", 0L);
                String openShiftId = act.ntShiftKey();
                if (j != 0 && openShiftId != null && !openShiftId.isEmpty()) {
                    long parseIso = parseIso(item.getCreatedAt());
                    return parseIso != Long.MIN_VALUE && parseIso <= j + 120000;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public static String groupKey(NotificationCenter.Item item) {
        String kind = item.getKind() == null ? "" : item.getKind();
        if (!kind.equals("order_assigned") && !kind.equals("order_removed")) {
            return kind + "|" + title(item) + "|" + body(item) + "|" + (item.getAmountMinor() == null ? "" : item.getAmountMinor()) + "|" + (item.reference != null ? item.reference : "");
        }
        long parseIso = parseIso(item.getCreatedAt());
        return kind + "|" + title(item) + "|" + (parseIso != Long.MIN_VALUE ? String.valueOf(parseIso / 120000) : "");
    }

    static List<Nt498$Group> groupsOf(List<NotificationCenter.Item> list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (NotificationCenter.Item item : list2) {
            String groupKey = groupKey(item);
            Nt498$Group group = (Nt498$Group) linkedHashMap.get(groupKey);
            if (group == null) {
                group = new Nt498$Group();
                linkedHashMap.put(groupKey, group);
            }
            group.all.add(item);
        }
        ArrayList<Nt498$Group> arrayList = new ArrayList(linkedHashMap.values());
        for (Nt498$Group group2 : arrayList) {
            group2.n = (NotificationCenter.Item) group2.all.get(0);
            for (Object obj : group2.all) {
                NotificationCenter.Item item2 = (NotificationCenter.Item) obj;
                if (effRead(item2) == null || pend(item2)) {
                    group2.n = item2;
                    break;
                }
            }
        }
        return arrayList;
    }

    private static List<NotificationCenter.Item> prepared(List<NotificationCenter.Item> list2) {
        ArrayList arrayList = new ArrayList();
        if (list2 == null) {
            return arrayList;
        }
        for (NotificationCenter.Item item : list2) {
            if (item != null && item.getId() != null && (item.reversedBy == null || item.reversedBy.isEmpty())) {
                if (!lagHide(item)) {
                    arrayList.add(item);
                }
            }
        }
        return arrayList;
    }

    public static int unreadCount(List<NotificationCenter.Item> list2) {
        int i = 0;
        if (list2 == null) {
            return 0;
        }
        Iterator<Nt498$Group> it = groupsOf(prepared(list2)).iterator();
        while (it.hasNext()) {
            for (Object obj : it.next().all) {
                NotificationCenter.Item item = (NotificationCenter.Item) obj;
                if (effRead(item) == null || pend(item)) {
                    i++;
                    break;
                }
            }
        }
        return i;
    }

    public static String badgeText(List<NotificationCenter.Item> list2) {
        int unreadCount = unreadCount(list2);
        return unreadCount == 0 ? "" : unreadCount > 99 ? "99+" : String.valueOf(unreadCount);
    }

    static int sign(NotificationCenter.Item item) {
        String str;
        String kind = item.getKind();
        if ("bonus".equals(kind)) {
            return 1;
        }
        if ("deduction".equals(kind)) {
            return -1;
        }
        if ("reversal".equals(kind)) {
            if (item.reverses != null) {
                for (NotificationCenter.Item item2 : list) {
                    if (item.reverses.equals(item2.getId())) {
                        str = item2.getKind();
                        break;
                    }
                }
            }
            str = null;
            if (str == null) {
                String title = item.getTitle() == null ? "" : item.getTitle();
                if (!title.contains("خصم")) {
                    str = title.contains("مكافأة") ? "bonus" : "";
                } else {
                    str = "deduction";
                }
            }
            if ("deduction".equals(str)) {
                return 1;
            }
            return "bonus".equals(str) ? -1 : 0;
        }
        return 0;
    }

    static String money(NotificationCenter.Item item) {
        String valueOf;
        String str = "";
        if (item.getAmountMinor() == null) {
            return "";
        }
        long longValue = item.getAmountMinor().longValue();
        if (longValue % 100 != 0) {
            valueOf = String.format(Locale.US, "%.2f", Double.valueOf(longValue / 100.0d));
        } else {
            valueOf = String.valueOf(longValue / 100);
        }
        int sign = sign(item);
        StringBuilder sb = new StringBuilder();
        if (sign > 0) {
            str = "+";
        } else if (sign < 0) {
            str = "-";
        }
        return sb.append(str).append(valueOf).append(" ج.م").toString();
    }

    private static Calendar cairo(long j) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Africa/Cairo"));
        calendar.setTimeInMillis(j);
        return calendar;
    }

    private static String hourMin(long j) {
        Calendar cairo = cairo(j);
        int i = cairo.get(10);
        if (i == 0) {
            i = 12;
        }
        return i + ":" + String.format(Locale.US, "%02d", Integer.valueOf(cairo.get(12))) + " " + (cairo.get(9) == 0 ? "ص" : "م");
    }

    static String when(String str) {
        long parseIso = parseIso(str);
        if (parseIso == Long.MIN_VALUE) {
            return "";
        }
        long currentTimeMillis = (System.currentTimeMillis() - parseIso) / 60000;
        if (currentTimeMillis < 1) {
            return "الآن";
        }
        if (currentTimeMillis < 60) {
            return "منذ " + currentTimeMillis + " د";
        }
        Calendar cairo = cairo(System.currentTimeMillis());
        Calendar cairo2 = cairo(parseIso);
        Calendar cairo3 = cairo(System.currentTimeMillis() - 86400000);
        if (sameDay(cairo, cairo2)) {
            return "منذ " + (currentTimeMillis / 60) + " س";
        }
        return sameDay(cairo3, cairo2) ? "أمس " + hourMin(parseIso) : cairo2.get(5) + " " + new String[]{"يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو", "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"}[cairo2.get(2)];
    }

    private static boolean sameDay(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    private static NotificationCenter.Item find(String str) {
        for (NotificationCenter.Item item : list) {
            if (item.getId().equals(str)) {
                return item;
            }
        }
        return null;
    }

    private static List<NotificationCenter.Item> groupOf(NotificationCenter.Item item) {
        String groupKey = groupKey(item);
        ArrayList arrayList = new ArrayList();
        for (NotificationCenter.Item item2 : list) {
            if (groupKey(item2).equals(groupKey)) {
                arrayList.add(item2);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(item);
        }
        return arrayList;
    }

    public static void load$orig110(boolean z) {
        if (act == null) {
            return;
        }
        observeShift();
        if (onBreak() || loading) {
            return;
        }
        if (z || System.currentTimeMillis() - at >= 60000) {
            loading = true;
            new Thread(new Nt498$4()).start();
        }
    }

    private static String effField(NotificationCenter.Item item, String str) {
        return "opened".equals(str) ? effOpened(item) : "read".equals(str) ? effRead(item) : "acknowledged".equals(str) ? effAck(item) : effDelivered(item);
    }

    private static void setField(NotificationCenter.Item item, String str, String str2) {
        if (!"opened".equals(str)) {
            if (!"read".equals(str)) {
                if (!"acknowledged".equals(str)) {
                    item.ntDelivered = str2;
                    return;
                } else {
                    item.ntAck = str2;
                    return;
                }
            }
            item.ntRead = str2;
            return;
        }
        item.ntOpened = str2;
    }

    private static String isoOf(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date(j));
    }

    public static void mark(final NotificationCenter.Item item, final String str, final boolean z, final Nt498$Cb cb) {
        if (effField(item, str) != null) {
            if (cb != null) {
                cb.run(true);
                return;
            }
            return;
        }
        final String str2 = item.getId() + ":" + str;
        synchronized (fly) {
            if (fly.contains(str2)) {
                if (cb != null) {
                    List<Nt498$Cb> list2 = flyCbs.get(str2);
                    if (list2 == null) {
                        list2 = new ArrayList<>();
                        flyCbs.put(str2, list2);
                    }
                    list2.add(cb);
                }
                return;
            }
            fly.add(str2);
            if (act == null || onBreak() || offline()) {
                finishMark(str2, false);
                if (z) {
                    toastFail();
                }
                if (cb != null) {
                    cb.run(false);
                    return;
                }
                return;
            }
            new Thread(new Nt498$5(str2, item, str, z, cb)).start();
        }
    }

    private static void finishMark(String str, boolean z) {
        List<Nt498$Cb> remove;
        synchronized (fly) {
            fly.remove(str);
            remove = flyCbs.remove(str);
        }
        if (remove != null) {
            Iterator<Nt498$Cb> it = remove.iterator();
            while (it.hasNext()) {
                it.next().run(z);
            }
        }
    }

    private static void toastFail() {
        if (act == null) {
            return;
        }
        MAIN.post(new Nt498$6());
    }

    public static void seq(NotificationCenter.Item item, String[] strArr, boolean z, Nt498$Cb cb) {
        seqStep(groupOf(item), strArr, 0, 0, z, true, cb);
    }

    private static void seqStep(final List<NotificationCenter.Item> list2, final String[] strArr, final int i, final int i2, final boolean z, final boolean z2, final Nt498$Cb cb) {
        if (i >= list2.size()) {
            if (cb != null) {
                cb.run(z2);
            }
        } else if (i2 >= strArr.length) {
            seqStep(list2, strArr, i + 1, 0, z, z2, cb);
        } else {
            mark(list2.get(i), strArr[i2], z, new Nt498$7(list2, strArr, i, z, cb, i2, z2));
        }
    }

    public static void renderBadge() {
        HomeOverlay home;
        if (act == null || (home = act.ntHome()) == null) {
            return;
        }
        home.setBellBadge(badgeText(list));
        try {
            View bellBadgeForShots$app_release = home.bellBadgeForShots$app_release();
            bellBadgeForShots$app_release.setElevation(dp(4.0f));
            bellBadgeForShots$app_release.setOutlineProvider(new Nt498$8());
            bellBadgeForShots$app_release.bringToFront();
        } catch (Exception e) {
        }
    }

    private static void localNotify(NotificationCenter.Item item) {
        Notification.Builder builder;
        try {
            SharedPreferences prefs = prefs();
            String string = prefs.getString("ln_seen", "");
            if ((" " + string + " ").contains(" " + item.getId() + " ")) {
                return;
            }
            String[] split = (string + " " + item.getId()).trim().split(" ");
            StringBuilder sb = new StringBuilder();
            for (int max = Math.max(0, split.length - 200); max < split.length; max++) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(split[max]);
            }
            prefs.edit().putString("ln_seen", sb.toString()).apply();
            NotificationManager notificationManager = (NotificationManager) act.getSystemService("notification");
            if (notificationManager == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel("admin1", "رسائل الإدارة", 4);
                notificationChannel.setDescription("إنذارات ورسائل من إدارة العمليات");
                notificationChannel.enableVibration(true);
                notificationChannel.setLockscreenVisibility(0);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            int i = 0;
            for (char c : item.getId().toCharArray()) {
                i = (i * 31) + c;
            }
            int abs = Math.abs(i % 400) + 9500;
            Intent intent = new Intent(act, (Class<?>) MainActivity.class);
            intent.setFlags(872415232);
            intent.putExtra("nt_id", item.getId());
            PendingIntent activity = PendingIntent.getActivity(act, abs, intent, 201326592);
            if (Build.VERSION.SDK_INT >= 26) {
                builder = new Notification.Builder(act, "admin1");
            } else {
                builder = new Notification.Builder(act);
            }
            builder.setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("إشعار جديد من الإدارة").setContentText("افتح التطبيق لعرض التفاصيل").setContentIntent(activity).setAutoCancel(true).setVisibility(0);
            if (Build.VERSION.SDK_INT < 26) {
                builder.setPriority(1);
                builder.setDefaults(2);
            }
            notificationManager.notify(abs, builder.build());
            Log.i("RiderOfflineMap", "nt-local posted id=" + abs);
        } catch (Exception e) {
            Log.i("RiderOfflineMap", "nt-local failed " + e);
        }
    }

    private static float density() {
        return act.getResources().getDisplayMetrics().density;
    }

    private static int dp(float f) {
        return Math.round(f * density());
    }

    private static GradientDrawable round(int i, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dp(f));
        return gradientDrawable;
    }

    private static GradientDrawable oval(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private static TextView text(String str, float f, int i, boolean z) {
        TextView textView = new TextView(act);
        textView.setText(str);
        textView.setTextSize(1, f);
        textView.setTextColor(i);
        textView.setIncludeFontPadding(false);
        Typefaces typefaces = Typefaces.INSTANCE;
        Typeface bold = z ? typefaces.bold() : typefaces.regular();
        if (bold == null) {
            bold = z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
        }
        textView.setTypeface(bold);
        textView.setIncludeFontPadding(false);
        tight(textView, 1.5f);
        return textView;
    }

    private static void tight(TextView textView, float f) {
        CharSequence text = textView.getText();
        if (text == null || !(text instanceof Spannable)
                || ((Spannable) text).getSpans(0, text.length(),
                        NtLineSpan.class).length <= 0) {
            CharSequence text2 = textView.getText();
            if (text2.length() > 0) {
                SpannableString spannableString = new SpannableString(text2);
                spannableString.setSpan(new NtLineSpan(f), 0, text2.length(), 18);
                textView.setText(spannableString);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Math.round(f * textView.getPaint().getTextSize());
            textView.setLineSpacing(0.0f, 1.0f);
            return;
        }
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        float f2 = (fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading;
        textView.setLineSpacing((f * textView.getPaint().getTextSize()) - f2, 1.0f);
    }

    private static String iconKind(NotificationCenter.Item item) {
        String kind = item.getKind() == null ? "" : item.getKind();
        if (alert(item)) {
            return "admin_message";
        }
        if (kind.equals("admin_message")) {
            return "msg";
        }
        if (kind.equals("customer_complaint") || kind.equals("complaint_warning") || kind.equals("complaint")) {
            return "complaint";
        }
        if (kind.equals("late") || kind.equals("late_warning") || kind.equals("delay") || kind.equals("order_late")) {
            return "late";
        }
        if (kind.equals("order_postponed") || kind.equals("postponed") || kind.equals("order_deferred")) {
            return "postponed";
        }
        if (kind.equals("offer") || kind.equals("promo") || kind.equals("order_offer")) {
            return "offer";
        }
        if (kind.equals("bonus") || kind.equals("deduction") || kind.equals("reversal") || kind.equals("order_assigned")) {
            return kind;
        }
        return "generic";
    }

    private static int iconColor(NotificationCenter.Item item) {
        String iconKind = iconKind(item);
        if (iconKind.equals("bonus") || iconKind.equals("offer")) {
            return -890341;
        }
        if (iconKind.equals("deduction")) {
            return -1096636;
        }
        if (iconKind.equals("reversal")) {
            return -15293622;
        }
        if (iconKind.equals("admin_message")) {
            return -2349530;
        }
        if (iconKind.equals("msg") || iconKind.equals("order_assigned")) {
            return -12102295;
        }
        if (iconKind.equals("complaint")) {
            return -4645860;
        }
        if (iconKind.equals("late")) {
            return -2525434;
        }
        return iconKind.equals("postponed") ? -15829872 : -10193781;
    }

    private static ImageView iconImage(NotificationCenter.Item item, int i) {
        ImageView imageView = new ImageView(act);
        int identifier = act.getResources().getIdentifier("nt_" + iconKind(item), "drawable", act.getPackageName());
        if (identifier != 0) {
            imageView.setImageResource(identifier);
        }
        float f = i;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(dp(f), dp(f), 17));
        return imageView;
    }

    private static FrameLayout iconCircle(NotificationCenter.Item item, int i, int i2) {
        FrameLayout frameLayout = new FrameLayout(act);
        frameLayout.setBackground(oval(iconColor(item)));
        float f = i;
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(dp(f), dp(f)));
        frameLayout.addView(iconImage(item, i2));
        return frameLayout;
    }

    public static boolean isOpen() {
        return (!open && detailId == null && celId == null) ? false : true;
    }

    public static boolean outsideCard(float f, float f2) {
        if (detailId != null || celId != null) {
            return false;
        }
        if (!open || card == null) {
            return true;
        }
        int[] iArr = new int[2];
        card.getLocationOnScreen(iArr);
        return f < ((float) iArr[0]) || f > ((float) (iArr[0] + card.getWidth())) || f2 < ((float) iArr[1]) || f2 > ((float) (iArr[1] + card.getHeight()));
    }

    public static void showPanel(NotificationPanel notificationPanel, List<NotificationCenter.Item> list2) {
        if (notificationPanel.getContext() instanceof MainActivity) {
            ensure((MainActivity) notificationPanel.getContext());
        }
        if (act == null) {
            return;
        }
        panelBox = notificationPanel;
        if (open) {
            renderPanel();
            return;
        }
        open = true;
        buildPanel();
        renderPanel();
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            mark((NotificationCenter.Item) it.next(), "opened", false, null);
        }
        load(true);
        Log.i("RiderOfflineMap", "panel-open rows=" + list.size() + " unread=" + unreadCount(list));
    }

    private static int bellCentreX() {
        HomeOverlay home = act.ntHome();
        Integer bellCentreX = home == null ? null : home.bellCentreX();
        return (bellCentreX == null || bellCentreX.intValue() <= 0) ? act.getResources().getDisplayMetrics().widthPixels - dp(120.0f) : bellCentreX.intValue();
    }

    private static int topInset() {
        if (panelBox != null && panelBox.getTopInsetPx() > 0) {
            return panelBox.getTopInsetPx();
        }
        HomeOverlay home = act.ntHome();
        if (home == null) {
            return 0;
        }
        return home.topInsetPx();
    }

    private static void buildPanel() {
        panelBox.removeAllViews();
        panelBox.setVisibility(0);
        panelBox.bringToFront();
        View view = new View(act);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setOnClickListener(new Nt498$9());
        panelBox.addView(view);
        int dp = topInset() + dp(70.0f);
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        linearLayout.setBackground(round(-1, 22.0f));
        linearLayout.setElevation(dp(14.0f));
        linearLayout.setClickable(true);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = dp(12.0f);
        layoutParams.rightMargin = dp(12.0f);
        layoutParams.topMargin = dp;
        linearLayout.setLayoutParams(layoutParams);
        card = linearLayout;
        headerBox = new LinearLayout(act);
        headerBox.setOrientation(0);
        headerBox.setLayoutDirection(1);
        headerBox.setGravity(16);
        headerBox.setPadding(dp(16.0f), dp(14.0f), dp(16.0f), dp(6.0f));
        linearLayout.addView(headerBox);
        Nt498$CapScroll capScroll = new Nt498$CapScroll(act);
        capScroll.setVerticalScrollBarEnabled(false);
        capScroll.setOverScrollMode(2);
        int i = act.getResources().getDisplayMetrics().heightPixels;
        int dp2 = dp(120.0f);
        int dp3 = (i - dp(200.0f)) - topInset();
        Resources resources = act.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            dp3 -= resources.getDimensionPixelSize(identifier);
        }
        capScroll.capPx = Math.max(dp2, dp3);
        listBox = new LinearLayout(act);
        listBox.setOrientation(1);
        listBox.setLayoutDirection(1);
        listBox.setPadding(dp(10.0f), dp(4.0f), dp(10.0f), dp(12.0f));
        capScroll.addView(listBox, new ViewGroup.LayoutParams(-1, -2));
        linearLayout.addView(capScroll, new LinearLayout.LayoutParams(-1, -2));
        panelBox.addView(linearLayout);
        View view2 = new View(act);
        view2.setBackground(round(-1, 3.0f));
        view2.setRotation(45.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dp(14.0f), dp(14.0f));
        layoutParams2.leftMargin = bellCentreX() - dp(7.0f);
        layoutParams2.topMargin = dp - dp(7.0f);
        view2.setLayoutParams(layoutParams2);
        pointer = view2;
        panelBox.addView(view2);
        if (!animationsOff()) {
            linearLayout.setPivotX(bellCentreX() - dp(12.0f));
            linearLayout.setPivotY(0.0f);
            linearLayout.setScaleX(0.12f);
            linearLayout.setScaleY(0.12f);
            linearLayout.setAlpha(0.0f);
            linearLayout.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f)).start();
            view2.setAlpha(0.0f);
            view2.animate().alpha(1.0f).setDuration(240L).start();
        }
    }

    private static boolean animationsOff() {
        try {
            return Settings.Global.getFloat(act.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
        } catch (Exception e) {
            return false;
        }
    }

    public static void renderPanel() {
        if (!open || headerBox == null || listBox == null) {
            return;
        }
        headerBox.removeAllViews();
        headerBox.addView(text("الإشعارات", 19.0f, -15656921, true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (unreadCount(list) > 0) {
            TextView text = text("تحديد الكل كمقروء", 13.0f, -890341, true);
            text.setPadding(0, dp(6.0f), 0, dp(6.0f));
            text.setOnClickListener(new Nt498$10());
            headerBox.addView(text);
        }
        listBox.removeAllViews();
        if (list.isEmpty()) {
            TextView text2 = text(Boolean.FALSE.equals(ok) ? "تعذر تحميل الإشعارات" : "لا توجد إشعارات", 15.0f, -10193781, false);
            text2.setGravity(17);
            text2.setPadding(dp(12.0f), dp(28.0f), dp(12.0f), dp(28.0f));
            listBox.addView(text2, new LinearLayout.LayoutParams(-1, -2));
            return;
        }
        Iterator<Nt498$Group> it = groupsOf(list).iterator();
        while (it.hasNext()) {
            listBox.addView(row(it.next()));
        }
    }

    private static View row(Nt498$Group group) {
        int i;
        int i2;
        final NotificationCenter.Item item = group.n;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = true;
        for (Object obj : group.all) {
            NotificationCenter.Item item2 = (NotificationCenter.Item) obj;
            if (pend(item2)) {
                z = true;
            }
            if (effRead(item2) == null) {
                z2 = true;
            }
            if (effAck(item2) == null) {
                z3 = false;
            }
            if (effRead(item2) == null) {
                z4 = false;
            }
        }
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutDirection(1);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dp(10.0f), dp(10.0f), dp(10.0f), dp(10.0f));
        if (z) {
            i = -72990;
        } else {
            i = z2 ? -2838 : -1;
        }
        linearLayout.setBackground(round(i, 16.0f));
        if (!z2 && !z) {
            linearLayout.setAlpha(0.78f);
        }
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOnClickListener(new Nt498$11(item));
        linearLayout.addView(iconCircle(item, 40, 22));
        LinearLayout linearLayout2 = new LinearLayout(act);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(10.0f));
        linearLayout2.setLayoutParams(layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(act);
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutDirection(1);
        linearLayout3.setGravity(16);
        linearLayout3.addView(text(title(item), 15.0f, z ? -6743269 : -15656921, true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (group.all.size() > 1) {
            TextView text = text("×" + group.all.size(), 12.0f, -1, true);
            text.setTextDirection(3);
            text.setBackground(round(-890341, 99.0f));
            text.setPadding(dp(8.0f), 0, dp(8.0f), 0);
            text.setGravity(17);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, dp(18.0f));
            layoutParams2.setMarginStart(dp(6.0f));
            linearLayout3.addView(text, layoutParams2);
        }
        if (z2) {
            View view = new View(act);
            view.setBackground(oval(-890341));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(8.0f), dp(8.0f));
            layoutParams3.setMarginStart(dp(6.0f));
            linearLayout3.addView(view, layoutParams3);
        }
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(linearLayout3);
        String body = body(item);
        if (!body.isEmpty()) {
            TextView text2 = text(body, 12.5f, -10193781, false);
            text2.setMaxLines(2);
            text2.setEllipsize(TextUtils.TruncateAt.END);
            tight(text2, 1.5f);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = dp(2.0f);
            linearLayout2.addView(text2, layoutParams4);
        }
        if (z) {
            TextView text3 = text("استلمت", 13.0f, -1, true);
            text3.setGravity(17);
            text3.setBackground(round(-2349530, 99.0f));
            text3.setPadding(dp(18.0f), 0, dp(18.0f), 0);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, dp(34.0f));
            layoutParams5.topMargin = dp(8.0f);
            layoutParams5.gravity = 8388611;
            text3.setLayoutParams(layoutParams5);
            text3.setOnClickListener(new Nt498$12(item));
            linearLayout2.addView(text3);
        }
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout4 = new LinearLayout(act);
        linearLayout4.setOrientation(1);
        linearLayout4.setGravity(8388613);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.setMarginStart(dp(10.0f));
        linearLayout4.setLayoutParams(layoutParams6);
        linearLayout4.setMinimumWidth(dp(44.0f));
        linearLayout4.setMinimumHeight(dp(61.0f));
        String money = money(item);
        if (!money.isEmpty()) {
            int sign = sign(item);
            if (sign > 0) {
                i2 = -15293622;
            } else {
                i2 = sign < 0 ? -2349530 : -15656921;
            }
            TextView text4 = text(money, 16.0f, i2, true);
            text4.setGravity(8388613);
            linearLayout4.addView(text4);
        }
        TextView text5 = text(when(item.getCreatedAt()), 11.0f, -10193781, false);
        text5.setGravity(8388613);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams7.topMargin = dp(2.0f);
        layoutParams7.gravity = 8388613;
        linearLayout4.addView(text5, layoutParams7);
        String str = z3 ? "تم الاستلام" : z4 ? "مقروء" : "";
        if (!str.isEmpty()) {
            TextView text6 = text(str, 11.0f, -10193781, false);
            text6.setGravity(8388613);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams8.topMargin = dp(2.0f);
            layoutParams8.gravity = 8388613;
            linearLayout4.addView(text6, layoutParams8);
        }
        linearLayout.addView(linearLayout4);
        return linearLayout;
    }

    private static void rowTap(final NotificationCenter.Item item) {
        Log.i("RiderOfflineMap", "panel-row id=" + item.getId() + " kind=" + item.getKind());
        if ("bonus".equals(item.getKind())) {
            mark(item, "opened", false, new Nt498$13(item));
            celShow(item);
        } else if (useful(item)) {
            detail(item.getId());
        } else {
            seq(item, new String[]{"opened", "read"}, true, null);
        }
    }

    public static void closePanel() {
        if (celId != null) {
            celClose();
            return;
        }
        if (detailId != null) {
            detailClose(false);
            return;
        }
        if (open) {
            open = false;
            final NotificationPanel notificationPanel = panelBox;
            if (notificationPanel != null) {
                notificationPanel.setClickable(false);
                int childCount = notificationPanel.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    notificationPanel.getChildAt(i).setClickable(false);
                }
            }
            View view = card;
            View view2 = pointer;
            card = null;
            pointer = null;
            headerBox = null;
            listBox = null;
            if (notificationPanel == null) {
                return;
            }
            if (view != null && !animationsOff()) {
                view.animate().scaleX(0.12f).scaleY(0.12f).alpha(0.0f).setDuration(320L).setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f)).withEndAction(new Nt498$14(notificationPanel)).start();
                if (view2 != null) {
                    view2.animate().alpha(0.0f).setDuration(280L).start();
                    return;
                }
                return;
            }
            notificationPanel.removeAllViews();
            notificationPanel.setVisibility(8);
        }
    }

    private static FrameLayout overlayRoot() {
        View findViewById = act.findViewById(android.R.id.content);
        if (findViewById instanceof FrameLayout) {
            return (FrameLayout) findViewById;
        }
        return null;
    }

    public static void detail(String str) {
        int i;
        String str2;
        NotificationCenter.Item find = find(str);
        if (find == null || act == null) {
            return;
        }
        detailId = str;
        seq(find, new String[]{"opened", "read"}, true, null);
        renderBadge();
        if (open) {
            renderPanel();
        }
        FrameLayout overlayRoot = overlayRoot();
        if (overlayRoot == null) {
            return;
        }
        if (detailView != null) {
            overlayRoot.removeView(detailView);
        }
        ScrollView scrollView = new ScrollView(act);
        scrollView.setBackgroundColor(BG);
        scrollView.setFillViewport(true);
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(1);
        try {
            WindowInsets rootWindowInsets = act.getWindow().getDecorView().getRootWindowInsets();
            i = rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetBottom() : 0;
        } catch (Exception e) {
            i = 0;
        }
        linearLayout.setPadding(dp(14.0f), topInset() + dp(14.0f), dp(14.0f), dp(18.0f) + i);
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(act);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setGravity(16);
        int i2 = -15656921;
        TextView text = text("→", 20.0f, -15656921, false);
        text.setGravity(17);
        text.setBackground(oval(-1));
        text.setElevation(dp(4.0f));
        text.setOnClickListener(new Nt498$15());
        linearLayout2.addView(text, new LinearLayout.LayoutParams(dp(44.0f), dp(44.0f)));
        TextView text2 = text("تفاصيل الإشعار", 18.0f, -15656921, true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(dp(14.0f));
        linearLayout2.addView(text2, layoutParams);
        linearLayout.addView(linearLayout2);
        View iconCircle = iconCircle(find, 76, 40);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(76.0f), dp(76.0f));
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = dp(22.0f);
        layoutParams2.bottomMargin = dp(10.0f);
        linearLayout.addView(iconCircle, layoutParams2);
        TextView text3 = text(title(find), 19.0f, -15656921, true);
        text3.setGravity(17);
        linearLayout.addView(text3);
        int sign = sign(find);
        String money = money(find);
        if (!money.isEmpty()) {
            if (sign > 0) {
                i2 = -15293622;
            } else if (sign < 0) {
                i2 = -2349530;
            }
            TextView text4 = text(money, 30.0f, i2, true);
            text4.setGravity(17);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = dp(6.0f);
            layoutParams3.bottomMargin = dp(2.0f);
            linearLayout.addView(text4, layoutParams3);
        }
        if (sign > 0) {
            str2 = "reversal".equals(find.getKind()) ? "أُعيد إلى رصيدك في المحفظة" : "أُضيف إلى رصيدك في المحفظة";
        } else {
            str2 = sign < 0 ? "خُصم من رصيدك في المحفظة" : "";
        }
        if (!str2.isEmpty()) {
            TextView text5 = text(str2, 15.0f, -10193781, false);
            text5.setGravity(17);
            linearLayout.addView(text5);
        }
        String str3 = (find.reason == null || tech(find.reason)) ? null : find.reason;
        if (str3 == null) {
            String body = body(find);
            int indexOf = body.indexOf("السبب:");
            if (indexOf >= 0) {
                body = body.substring(indexOf + "السبب:".length());
            }
            str3 = body;
        }
        LinearLayout linearLayout3 = new LinearLayout(act);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackground(round(-1, 16.0f));
        linearLayout3.setElevation(dp(2.0f));
        linearLayout3.setPadding(dp(14.0f), dp(2.0f), dp(14.0f), dp(2.0f));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dp(16.0f);
        layoutParams4.bottomMargin = dp(22.0f);
        linearLayout.addView(linearLayout3, layoutParams4);
        addDetailRow(linearLayout3, "السبب", str3 != null ? str3.trim() : "");
        addDetailRow(linearLayout3, "التاريخ", fullDate(find.getCreatedAt()));
        if (find.reference != null && !find.reference.isEmpty()) {
            addDetailRow(linearLayout3, "الطلب", "#" + find.reference);
        }
        boolean z = true;
        boolean z2 = true;
        for (NotificationCenter.Item item : groupOf(find)) {
            if (effAck(item) == null) {
                z2 = false;
            }
            if (effRead(item) == null) {
                z = false;
            }
        }
        addDetailRow(linearLayout3, "الحالة", z2 ? "تم الاستلام" : (z || fly.contains(new StringBuilder().append(find.getId()).append(":read").toString())) ? "مقروء" : "غير مقروء");
        String str4 = find.sender;
        if (str4 == null || str4.isEmpty() || str4.equalsIgnoreCase("system") || str4.matches("(?i)[0-9a-f]{8}-[0-9a-f]{4}-.*")) {
            str4 = "إدارة العمليات";
        }
        addDetailRow(linearLayout3, "المصدر", str4);
        linearLayout.addView(new View(act), new LinearLayout.LayoutParams(1, 0, 1.0f));
        final TextView text6 = text(alert(find) ? "استلمت" : "حسنًا", 17.0f, -1, true);
        text6.setGravity(17);
        text6.setBackground(round(-890341, 14.0f));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, dp(50.0f));
        layoutParams5.topMargin = dp(16.0f);
        layoutParams5.bottomMargin = dp(4.0f);
        text6.setOnClickListener(new Nt498$16(text6));
        linearLayout.addView(text6, layoutParams5);
        detailView = scrollView;
        overlayRoot.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        scrollView.bringToFront();
        Log.i("RiderOfflineMap", "nt-detail id=" + str);
    }

    private static void addDetailRow(LinearLayout linearLayout, String str, String str2) {
        LinearLayout linearLayout2 = new LinearLayout(act);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutDirection(1);
        linearLayout2.setPadding(0, dp(12.0f), 0, dp(12.0f));
        linearLayout2.addView(text(str, 14.0f, -10193781, false));
        TextView text = text(str2, 14.0f, -15656921, false);
        text.setGravity(8388613);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(dp(16.0f));
        linearLayout2.addView(text, layoutParams);
        linearLayout.addView(linearLayout2);
    }

    private static String fullDate(String str) {
        long parseIso = parseIso(str);
        if (parseIso == Long.MIN_VALUE) {
            return "";
        }
        Calendar cairo = cairo(parseIso);
        return new String[]{"الأحد", "الاثنين", "الثلاثاء", "الأربعاء", "الخميس", "الجمعة", "السبت"}[cairo.get(7) - 1] + "، " + cairo.get(5) + " " + new String[]{"يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو", "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"}[cairo.get(2)] + "، " + hourMin(parseIso);
    }

    public static void detailClose(boolean z) {
        detailClose(z, null);
    }

    public static void detailClose(boolean z, final Nt498$Cb cb) {
        NotificationCenter.Item find = detailId == null ? null : find(detailId);
        if (z && find != null) {
            seq(find, new String[]{"opened", "read", "acknowledged"}, true, new Nt498$17(cb));
            return;
        }
        hideDetail();
        if (cb != null) {
            cb.run(true);
        }
    }

    private static void hideDetail() {
        detailId = null;
        if (detailView != null && (detailView.getParent() instanceof ViewGroup)) {
            ((ViewGroup) detailView.getParent()).removeView(detailView);
        }
        detailView = null;
        renderBadge();
        if (open) {
            renderPanel();
        }
    }

    public static void celCheck$orig110() {
        if (act == null || !foreground || celId != null || onBreak() || detailId != null || act.ntMenuOpen() || !act.ntHomeVisible()) {
            return;
        }
        Set<String> seenSet = seenSet("cel_seen");
        long currentTimeMillis = System.currentTimeMillis();
        for (NotificationCenter.Item item : list) {
            if ("bonus".equals(item.getKind()) && effAck(item) == null && !seenSet.contains(item.getId())) {
                long parseIso = parseIso(item.getCreatedAt());
                if (parseIso != Long.MIN_VALUE && currentTimeMillis - parseIso < 604800000) {
                    celShow(item);
                    return;
                }
            }
        }
    }

    private static Set<String> seenSet(String str) {
        HashSet hashSet = new HashSet();
        String string = prefs().getString(str, "");
        if (!string.isEmpty()) {
            for (String str2 : string.split(" ")) {
                hashSet.add(str2);
            }
        }
        return hashSet;
    }

    private static void seenAdd(String str, String str2) {
        Set<String> seenSet = seenSet(str);
        seenSet.add(str2);
        List<String> arrayList = new ArrayList(seenSet);
        if (arrayList.size() > 200) {
            arrayList = arrayList.subList(arrayList.size() - 200, arrayList.size());
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : arrayList) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(str3);
        }
        prefs().edit().putString(str, sb.toString()).apply();
    }

    static void celShow(NotificationCenter.Item item) {
        if (celId != null || act == null) {
            return;
        }
        celId = item.getId();
        FrameLayout overlayRoot = overlayRoot();
        if (overlayRoot == null) {
            celId = null;
            return;
        }
        FrameLayout frameLayout = new FrameLayout(act);
        frameLayout.setBackgroundColor(-1442115040);
        frameLayout.setPadding(dp(24.0f), dp(24.0f), dp(24.0f), dp(24.0f));
        frameLayout.setClickable(true);
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setBackground(round(-1, 28.0f));
        linearLayout.setElevation(dp(20.0f));
        linearLayout.setPadding(dp(22.0f), dp(30.0f), dp(22.0f), dp(22.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.min(dp(420.0f), act.getResources().getDisplayMetrics().widthPixels - dp(48.0f)), -2);
        layoutParams.gravity = 17;
        frameLayout.addView(linearLayout, layoutParams);
        FrameLayout frameLayout2 = new FrameLayout(act);
        frameLayout2.setBackground(oval(-3095));
        ImageView imageView = new ImageView(act);
        int identifier = act.getResources().getIdentifier("nt_star_orange", "drawable", act.getPackageName());
        if (identifier != 0) {
            imageView.setImageResource(identifier);
        }
        imageView.setLayoutParams(new FrameLayout.LayoutParams(dp(52.0f), dp(52.0f), 17));
        frameLayout2.addView(imageView);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(150.0f), dp(150.0f));
        layoutParams2.bottomMargin = dp(18.0f);
        linearLayout.addView(frameLayout2, layoutParams2);
        TextView text = text("مبروك!", 32.0f, -15656921, true);
        text.setGravity(17);
        linearLayout.addView(text);
        TextView text2 = text("حصلت على حافز من الإدارة", 18.0f, -10193781, false);
        text2.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(8.0f);
        linearLayout.addView(text2, layoutParams3);
        TextView text3 = text(money(item), 54.0f, -15293622, true);
        text3.setGravity(17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dp(18.0f);
        layoutParams4.bottomMargin = dp(6.0f);
        linearLayout.addView(text3, layoutParams4);
        TextView text4 = text("أُضيف إلى رصيدك في المحفظة", 15.0f, -7035976, false);
        text4.setGravity(17);
        linearLayout.addView(text4);
        TextView text5 = text("حسنًا، شكرًا", 20.0f, -1, true);
        text5.setGravity(17);
        text5.setBackground(round(-890341, 18.0f));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, dp(58.0f));
        layoutParams5.topMargin = dp(24.0f);
        text5.setOnClickListener(new Nt498$18());
        linearLayout.addView(text5, layoutParams5);
        TextView text6 = text("التفاصيل", 14.0f, -10193781, false);
        text6.setGravity(17);
        text6.setPadding(dp(8.0f), dp(8.0f), dp(8.0f), dp(8.0f));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = dp(10.0f);
        text6.setOnClickListener(new Nt498$19());
        linearLayout.addView(text6, layoutParams6);
        celView = frameLayout;
        overlayRoot.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.bringToFront();
        if (!animationsOff()) {
            linearLayout.setScaleX(0.88f);
            linearLayout.setScaleY(0.88f);
            linearLayout.setAlpha(0.0f);
            linearLayout.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(300L).setInterpolator(new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f)).start();
        }
        Log.i("RiderOfflineMap", "reward-due id=" + item.getId() + " amount=" + item.getAmountMinor());
    }

    public static void celClose() {
        final NotificationCenter.Item find = celId == null ? null : find(celId);
        if (celView != null && (celView.getParent() instanceof ViewGroup)) {
            ((ViewGroup) celView.getParent()).removeView(celView);
        }
        celView = null;
        celId = null;
        if (find == null) {
            return;
        }
        seenAdd("cel_seen", find.getId());
        mark(find, "opened", false, new Nt498$20(find));
    }

    // access$ ال25 حرفيًا من smali (synthetic، رُفع علمها public
    // في 18465 لأن داخليات السورس في باكدج أخرى تناديها)
    public static boolean access$000() { return foreground; }
    public static Handler access$100() { return MAIN; }
    public static String access$200() { return pendingDetailId; }
    public static String access$202(String v) { pendingDetailId = v; return v; }
    public static NotificationCenter.Item access$300(String id) { return find(id); }
    public static MainActivity access$400() { return act; }
    public static boolean access$502(boolean v) { loading = v; return v; }
    public static Boolean access$600() { return ok; }
    public static Boolean access$602(Boolean v) { ok = v; return v; }
    public static List access$700() { return list; }
    public static List access$702(List v) { list = v; return v; }
    public static boolean access$800() { return open; }
    public static List access$900(List items) { return prepared(items); }
    public static Map access$1000() { return conf; }
    public static String access$1100(NotificationCenter.Item item, String f) { return effField(item, f); }
    public static String access$1200(long v) { return isoOf(v); }
    public static void access$1300(NotificationCenter.Item item, String f, String v) { setField(item, f, v); }
    public static long access$1402(long v) { at = v; return v; }
    public static void access$1500(NotificationCenter.Item item) { localNotify(item); }
    public static void access$1600(String key, boolean ok2) { finishMark(key, ok2); }
    public static void access$1700() { toastFail(); }
    public static void access$1800(List grp, String[] evs, int mi, int ei, boolean loud, boolean okSoFar, Nt498$Cb cb) { seqStep(grp, evs, mi, ei, loud, okSoFar, cb); }
    public static void access$1900(NotificationCenter.Item item) { rowTap(item); }
    public static void access$2000() { hideDetail(); }
    public static String access$2100() { return celId; }
}
