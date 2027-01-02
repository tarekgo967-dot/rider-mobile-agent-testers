import dev.togo.rider.source18419.DownloadGuardSource;
import dev.togo.rider.source18419.InstallSessionSource;
import dev.togo.rider.source18419.UpdateCardTextSource;
import dev.togo.rider.source18419.UpdateServiceCompanionSource;
import dev.togo.rider.source18419.UpdateServiceSource;
import dev.togo.rider.offlinemap.DownloadGuard;
import dev.togo.rider.offlinemap.InstallSession;
import dev.togo.rider.offlinemap.UpdateCardContent;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.offlinemap.UpdateCardText;
import dev.togo.rider.offlinemap.UpdateService;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/** اختبار وحدات 18449: عنقود Install/UpdateSvc (InstallSession+
 * UpdateService+Companion+DownloadGuard+Failure+UpdateCardState+
 * UpdateCardText). قيم ذهبية من smali بمدخلات ثابتة؛ التنزيل/
 * التثبيت الفعلي لا يثبت هنا (بوابة Revyl بحدودها). */
public class Units18449Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(InstallSession.class.getSuperclass() == InstallSessionSource.class, "InstallSession wrapper");
        ok(UpdateService.class.getSuperclass() == UpdateServiceSource.class, "UpdateService wrapper");
        ok(UpdateService.Companion.class.getSuperclass() == UpdateServiceCompanionSource.class, "Companion wrapper");
        ok(DownloadGuard.class.getSuperclass() == DownloadGuardSource.class, "DownloadGuard wrapper");
        ok(UpdateCardText.class.getSuperclass() == UpdateCardTextSource.class, "UpdateCardText wrapper");
        ok(InstallSession.INSTANCE != null && DownloadGuard.INSTANCE != null
           && UpdateCardText.INSTANCE != null && UpdateService.Companion != null, "INSTANCE/Companion");
        ok(Modifier.isPrivate(InstallSession.class.getDeclaredConstructor().getModifiers()), "InstallSession private ctor");
        ok(Modifier.isPrivate(DownloadGuard.class.getDeclaredConstructor().getModifiers()), "DownloadGuard private ctor");
        ok(Modifier.isPrivate(UpdateCardText.class.getDeclaredConstructor().getModifiers()), "UpdateCardText private ctor");
        ok(Modifier.isPublic(UpdateService.class.getDeclaredConstructor().getModifiers()), "UpdateService public ctor");
        ok(Modifier.isPrivate(UpdateService.Companion.class.getDeclaredConstructor().getModifiers()), "Companion private ctor");

        // توقيعات مكشوفة حرفية
        ok(InstallSession.class.getMethod("cardFor", int.class).getReturnType() == Pair.class
           && InstallSession.class.getMethod("describe", int.class) != null
           && InstallSession.class.getMethod("hasRoomFor", long.class, long.class).getReturnType() == boolean.class
           && InstallSession.class.getMethod("logLine", int.class, String.class) != null
           && InstallSession.class.getMethod("needsUserAction", int.class) != null
           && InstallSession.class.getMethod("finishActive") != null
           && InstallSession.class.getMethod("openFallback", android.content.Context.class, File.class).getReturnType() == boolean.class
           && InstallSession.class.getMethod("requiredBytes", long.class).getReturnType() == long.class
           && InstallSession.class.getMethod("sizeText", long.class) != null
           && InstallSession.class.getMethod("start", android.content.Context.class, File.class, Function2.class).getReturnType() == boolean.class
           && InstallSession.class.getMethod("startInternal", android.content.Context.class, File.class, Function2.class).getReturnType() == boolean.class, "InstallSession sigs");
        ok(UpdateService.class.getMethod("onBind", android.content.Intent.class).getReturnType() == android.os.IBinder.class
           && UpdateService.class.getMethod("onStartCommand", android.content.Intent.class, int.class, int.class).getReturnType() == int.class
           && UpdateService.class.getMethod("onDestroy") != null
           && UpdateService.Companion.class.getMethod("begin", android.content.Context.class) != null, "UpdateService sigs");
        ok(DownloadGuard.class.getMethod("capWrite", long.class, long.class, int.class).getReturnType() == int.class
           && DownloadGuard.class.getMethod("failureText", DownloadGuard.Failure.class, long.class, long.class, String.class) != null
           && DownloadGuard.class.getMethod("mb", long.class) != null
           && DownloadGuard.class.getMethod("oversize", long.class, long.class) != null
           && DownloadGuard.class.getMethod("rangeMatches", String.class, long.class) != null
           && DownloadGuard.class.getMethod("resumePoint", long.class, long.class).getReturnType() == long.class, "DownloadGuard sigs");
        ok(UpdateCardText.class.getMethod("of", UpdateCardState.class, String.class, Float.class, String.class).getReturnType() == UpdateCardContent.class, "UpdateCardText sig");

        // ثوابت مكشوفة
        eq(InstallSession.ACTION, "dev.togo.rider.offlinemap.INSTALL_STATUS", "ACTION");
        eq(InstallSessionSource.ACTION, InstallSession.ACTION, "ACTION source same");
        eq(InstallSession.TAG, "RiderUpdate", "TAG");
        eq(UpdateService.CHANNEL, "rider_update_download", "CHANNEL");
        eq(UpdateServiceSource.CHANNEL, UpdateService.CHANNEL, "CHANNEL source same");
        ok(UpdateService.NOTIF_ID == 4711 && UpdateServiceSource.NOTIF_ID == 4711, "NOTIF_ID");

        // enums: ترتيب clinit الأصلي وordinal وentries
        eq(Arrays.toString(UpdateCardState.values()),
           "[HIDDEN, AVAILABLE, DOWNLOADING, READY, INSTALLING, DOWNLOAD_FAILED, INSTALL_FAILED, OFFLINE, NO_SPACE, PERMISSION_DENIED, METERED, UNSUPPORTED]",
           "UpdateCardState order");
        ok(UpdateCardState.HIDDEN.ordinal() == 0 && UpdateCardState.READY.ordinal() == 3
           && UpdateCardState.UNSUPPORTED.ordinal() == 11, "UpdateCardState ordinals");
        ok(UpdateCardState.getEntries().size() == 12
           && UpdateCardState.getEntries().get(3) == UpdateCardState.READY, "UpdateCardState entries");
        ok(UpdateCardState.valueOf("METERED") == UpdateCardState.METERED, "UpdateCardState valueOf");
        eq(Arrays.toString(DownloadGuard.Failure.values()),
           "[OVERSIZE, RANGE_MISMATCH, NETWORK, SIZE, SHA, STORE]", "Failure order");
        ok(DownloadGuard.Failure.OVERSIZE.ordinal() == 0
           && DownloadGuard.Failure.STORE.ordinal() == 5, "Failure ordinals");
        ok(DownloadGuard.Failure.getEntries().size() == 6
           && DownloadGuard.Failure.getEntries().get(2) == DownloadGuard.Failure.NETWORK, "Failure entries");

        // DownloadGuard الذهبية
        DownloadGuard g = DownloadGuard.INSTANCE;
        ok(g.capWrite(0, 0, 100) == 100, "capWrite size0");
        ok(g.capWrite(50, -1, 100) == 100, "capWrite size negative");
        ok(g.capWrite(100, 100, 50) == 0, "capWrite full");
        ok(g.capWrite(150, 100, 50) == 0, "capWrite over");
        ok(g.capWrite(90, 100, 50) == 10, "capWrite capped");
        ok(g.capWrite(0, 100, 50) == 50, "capWrite chunk");
        ok(g.oversize(101, 100) && !g.oversize(100, 100) && !g.oversize(101, 0), "oversize");
        ok(g.resumePoint(50, 100) == 0 && g.resumePoint(0, 0) == 0, "resumePoint always 0");
        eq(g.mb(0), "0.0", "mb 0");
        eq(g.mb(1048576), "1.0", "mb 1MiB");
        eq(g.mb(1572864), "1.5", "mb 1.5MiB");
        eq(g.mb(524288), "0.5", "mb 0.5MiB");
        ok(g.rangeMatches(null, 0), "range have0 null");
        ok(g.rangeMatches("bytes 5-9/10", 0), "range have0");
        ok(g.rangeMatches("bytes 100-199/1000", 100), "range match");
        ok(g.rangeMatches("bytes 100-199/*", 100), "range match star");
        ok(!g.rangeMatches("bytes 100-199/1000", 99), "range mismatch");
        ok(!g.rangeMatches(null, 100), "range null");
        ok(!g.rangeMatches("", 100), "range empty");
        ok(!g.rangeMatches("   ", 100), "range blank");
        ok(!g.rangeMatches("garbage", 100), "range garbage");
        eq(g.failureText(DownloadGuard.Failure.OVERSIZE, 0, 0, null),
           "الملف كبر أثناء التنزيل — بيبدأ من الأول", "failure OVERSIZE");
        eq(g.failureText(DownloadGuard.Failure.RANGE_MISMATCH, 0, 0, null),
           "السيرفر مكملش من نفس المكان — التنزيل بيبدأ من الأول", "failure RANGE");
        eq(g.failureText(DownloadGuard.Failure.NETWORK, 1048576, 2097152, null),
           "الشبكة قطعت عند 1.0 من 2.0 ميجا", "failure NETWORK");
        eq(g.failureText(DownloadGuard.Failure.NETWORK, 1048576, 2097152, "timeout"),
           "الشبكة قطعت عند 1.0 من 2.0 ميجا · timeout", "failure NETWORK extra");
        eq(g.failureText(DownloadGuard.Failure.SIZE, 1048576, 2097152, null),
           "الحجم مش مطابق: 1.0 بدل 2.0 ميجا", "failure SIZE");
        eq(g.failureText(DownloadGuard.Failure.SHA, 0, 0, "abc"),
           "البصمة مش مطابقة · abc", "failure SHA");
        eq(g.failureText(DownloadGuard.Failure.SHA, 0, 0, null),
           "البصمة مش مطابقة · null", "failure SHA null extra");
        eq(g.failureText(DownloadGuard.Failure.STORE, 3145728, 0, null),
           "مش قادر أحفظ الملف · 3.0 ميجا", "failure STORE");
        eq(DownloadGuard.failureText$default(g, DownloadGuard.Failure.SHA, 0, 0, "x", 8, null),
           "البصمة مش مطابقة · null", "failureText$default mask8");
        eq(DownloadGuard.failureText$default(g, DownloadGuard.Failure.SHA, 0, 0, "x", 0, null),
           "البصمة مش مطابقة · x", "failureText$default mask0");

        // InstallSession الذهبية
        InstallSession s = InstallSession.INSTANCE;
        eq(s.describe(-1), "محتاج موافقة من المستخدم", "describe -1");
        eq(s.describe(0), "تم التثبيت", "describe 0");
        eq(s.describe(1), "فشل التثبيت", "describe 1");
        eq(s.describe(2), "أندرويد أو مشرف الجهاز منع التثبيت", "describe 2");
        eq(s.describe(3), "التثبيت اتلغى", "describe 3");
        eq(s.describe(4), "ملف التحديث تالف", "describe 4");
        eq(s.describe(5), "توقيع مختلف عن النسخة المثبتة", "describe 5");
        eq(s.describe(6), "مساحة غير كافية", "describe 6");
        eq(s.describe(7), "التحديث مش متوافق مع الجهاز", "describe 7");
        eq(s.describe(99), "حالة غير معروفة", "describe 99");
        ok(s.needsUserAction(-1) && !s.needsUserAction(0), "needsUserAction");
        eq(s.logLine(0, null), "update-install-status=0 msg=- reason=تم التثبيت", "logLine null");
        eq(s.logLine(1, "boom"), "update-install-status=1 msg=boom reason=فشل التثبيت", "logLine msg");
        ok(s.requiredBytes(0) == 209715200L, "requiredBytes 0");
        ok(s.requiredBytes(1000) == 209716200L, "requiredBytes 1000");
        ok(s.hasRoomFor(209715200L, 0), "hasRoomFor exact");
        ok(!s.hasRoomFor(209715199L, 0), "hasRoomFor short");
        eq(s.sizeText(0), "0.0 ميجا", "sizeText 0");
        eq(s.sizeText(1048576), "1.0 ميجا", "sizeText 1MiB");
        eq(s.sizeText(10485760), "10.0 ميجا", "sizeText 10MiB");
        Pair p = s.cardFor(-1);
        ok(p.component1() == UpdateCardState.INSTALLING, "cardFor -1 state");
        eq(p.component2(), "خطوتين: اضغط «تثبيت» في شاشة أندرويد، وبعدها «تثبيت» في فحص Play Protect", "cardFor -1 text");
        ok(s.cardFor(0).component1() == UpdateCardState.HIDDEN, "cardFor 0");
        eq(s.cardFor(0).component2(), "تم تثبيت التحديث", "cardFor 0 text");
        ok(s.cardFor(4).component1() == UpdateCardState.INSTALL_FAILED, "cardFor 4");
        ok(s.cardFor(5).component1() == UpdateCardState.INSTALL_FAILED, "cardFor 5");
        ok(s.cardFor(6).component1() == UpdateCardState.NO_SPACE, "cardFor 6");
        eq(s.cardFor(6).component2(), "مساحة غير كافية للتثبيت", "cardFor 6 text");
        ok(s.cardFor(7).component1() == UpdateCardState.INSTALL_FAILED, "cardFor 7");
        ok(s.cardFor(1).component1() == UpdateCardState.INSTALL_FAILED, "cardFor 1");
        eq(s.cardFor(1).component2(), "فشل التثبيت: فشل التثبيت", "cardFor 1 text");
        eq(s.cardFor(3).component2(), "فشل التثبيت: التثبيت اتلغى", "cardFor 3 text");
        // finishActive بيصفر الحالة الاستاتيكية
        InstallSessionSource.active = true;
        InstallSessionSource.activeSession = 42;
        s.finishActive();
        ok(!InstallSessionSource.active && InstallSessionSource.activeSession == -1
           && InstallSessionSource.activeReceiver == null, "finishActive");
        // start بملف مش موجود بيرجع false بلا لمس الحالة
        ok(!s.start(null, new File("/nonexistent-18449.apk"), null), "start no file");

        // UpdateCardText الذهبية (بالماسكات وprimary الافتراضي)
        UpdateCardText t = UpdateCardText.INSTANCE;
        ok(t.of(UpdateCardState.HIDDEN, null, null, null) == null, "of HIDDEN null");
        UpdateCardContent c = t.of(UpdateCardState.AVAILABLE, "d", Float.valueOf(0.5f), "9");
        eq(c.getTitle(), "يوجد تحديث جديد للتطبيق", "AVAILABLE title");
        ok(c.getDetail() == null && !c.getDetailIsError(), "AVAILABLE detail masked");
        eq(c.getButton(), "تحديث", "AVAILABLE button");
        ok(c.getPrimary(), "AVAILABLE primary default true");
        ok(c.getProgress() == null, "AVAILABLE progress masked");
        c = t.of(UpdateCardState.DOWNLOADING, null, null, null);
        eq(c.getTitle(), "جاري تنزيل التحديث", "DOWNLOADING title");
        eq(c.getDetail(), "0%", "DOWNLOADING detail default");
        eq(c.getButton(), "إلغاء", "DOWNLOADING button");
        ok(!c.getPrimary(), "DOWNLOADING primary false");
        ok(c.getProgress() != null && c.getProgress().floatValue() == 0.0f, "DOWNLOADING progress 0");
        c = t.of(UpdateCardState.DOWNLOADING, "50%", Float.valueOf(0.5f), null);
        eq(c.getDetail(), "50%", "DOWNLOADING detail");
        ok(c.getProgress().floatValue() == 0.5f, "DOWNLOADING progress");
        c = t.of(UpdateCardState.READY, null, null, null);
        eq(c.getTitle(), "التحديث اتنزّل", "READY title");
        eq(c.getDetail(), "بيثبّت…", "READY detail");
        eq(c.getButton(), "تثبيت", "READY button");
        ok(c.getPrimary(), "READY primary true");
        c = t.of(UpdateCardState.INSTALLING, null, null, null);
        eq(c.getTitle(), "جاري التثبيت", "INSTALLING title");
        ok(c.getButton() == null && c.getPrimary(), "INSTALLING button masked primary");
        c = t.of(UpdateCardState.DOWNLOAD_FAILED, null, null, null);
        eq(c.getDetail(), "الشبكة قطعت أثناء التنزيل", "DOWNLOAD_FAILED detail default");
        ok(c.getDetailIsError() && c.getPrimary(), "DOWNLOAD_FAILED error primary");
        eq(c.getButton(), "حاول تاني", "DOWNLOAD_FAILED button");
        c = t.of(UpdateCardState.DOWNLOAD_FAILED, "سبب", null, null);
        eq(c.getDetail(), "سبب", "DOWNLOAD_FAILED detail");
        c = t.of(UpdateCardState.INSTALL_FAILED, null, null, null);
        eq(c.getTitle(), "أندرويد رفض التثبيت", "INSTALL_FAILED title");
        eq(c.getDetail(), "توقيع مختلف أو رفض", "INSTALL_FAILED detail default");
        eq(c.getButton(), "تثبيت يدوي", "INSTALL_FAILED button");
        c = t.of(UpdateCardState.OFFLINE, null, null, null);
        eq(c.getTitle(), "مفيش إنترنت", "OFFLINE title");
        ok(c.getPrimary(), "OFFLINE primary true");
        c = t.of(UpdateCardState.NO_SPACE, null, null, null);
        eq(c.getDetail(), "المساحة مش كفاية", "NO_SPACE detail default");
        ok(c.getDetailIsError() && !c.getPrimary(), "NO_SPACE error not primary");
        eq(c.getButton(), "تمام", "NO_SPACE button");
        c = t.of(UpdateCardState.PERMISSION_DENIED, null, null, null);
        eq(c.getButton(), "السماح", "PERMISSION_DENIED button");
        ok(c.getPrimary(), "PERMISSION_DENIED primary true");
        c = t.of(UpdateCardState.METERED, null, null, null);
        eq(c.getDetail(), "التحديث على بيانات الموبايل", "METERED detail default");
        eq(c.getButton(), "تنزيل برضه", "METERED button");
        c = t.of(UpdateCardState.UNSUPPORTED, null, null, null);
        eq(c.getDetail(), "محتاج أندرويد 7 أو أحدث", "UNSUPPORTED detail default");
        ok(!c.getPrimary(), "UNSUPPORTED not primary");
        c = UpdateCardText.of$default(t, UpdateCardState.DOWNLOADING, "x",
            Float.valueOf(0.25f), "9", 2 | 4 | 8, null);
        eq(c.getDetail(), "0%", "of$default masks detail");
        ok(c.getProgress().floatValue() == 0.0f, "of$default masks progress");
        c = UpdateCardText.of$default(t, UpdateCardState.DOWNLOADING, "x",
            Float.valueOf(0.25f), "9", 0, null);
        eq(c.getDetail(), "x", "of$default mask0 detail");

        System.out.println("Units18449Test OK " + n + " checks");
    }
}
