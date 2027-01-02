import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.AuthDoor;
import dev.togo.rider.offlinemap.BreakFlag;
import dev.togo.rider.offlinemap.CrashLog;
import dev.togo.rider.offlinemap.DeliveryGate;
import dev.togo.rider.offlinemap.NextShift;
import dev.togo.rider.offlinemap.PendingDelivery;
import dev.togo.rider.offlinemap.RiderName;
import dev.togo.rider.offlinemap.SessionGate;
import dev.togo.rider.offlinemap.SessionRecovery;
import dev.togo.rider.offlinemap.Signing;
import dev.togo.rider.offlinemap.TogoApp;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.WaLink;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.offlinemap.WriteKey;
import dev.togo.rider.source18419.AssignmentsSource;
import dev.togo.rider.source18419.AuthClientCompanionSource;
import dev.togo.rider.source18419.AuthDoorSource;
import dev.togo.rider.source18419.BreakFlagSource;
import dev.togo.rider.source18419.CrashLogSource;
import dev.togo.rider.source18419.DeliveryGateSource;
import dev.togo.rider.source18419.NextShiftCompanionSource;
import dev.togo.rider.source18419.PendingDeliverySource;
import dev.togo.rider.source18419.RiderNameSource;
import dev.togo.rider.source18419.SessionGateSource;
import dev.togo.rider.source18419.SessionRecoverySource;
import dev.togo.rider.source18419.SigningSource;
import dev.togo.rider.source18419.TogoAppSource;
import dev.togo.rider.source18419.TypefacesSource;
import dev.togo.rider.source18419.WaLinkSource;
import dev.togo.rider.source18419.WalletPageCompanionSource;
import dev.togo.rider.source18419.WriteKeySource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Method;

/** اختبار وحدات 18454: بقايا WalletPage/NextShift/AuthClient و
 * BreakFlag/Signing/WriteKey/SessionRecovery/CrashLog/
 * DeliveryGate/RiderName/AuthDoor/SessionGate/WaLink/TogoApp/
 * Assignments/Typefaces/PendingDelivery. قيم ذهبية من smali؛
 * ما يحتاج Android حي (Log/SharedPreferences) توقيعاته هنا
 * وبوابة Revyl للحي. لا أسرار: digest على بايتات تجربة فقط. */
public class Units18454Test {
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
        ok(Class.forName("dev.togo.rider.offlinemap.WalletPage.Companion")
                .getSuperclass() == WalletPageCompanionSource.class,
           "WalletPage Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.NextShift.Companion")
                .getSuperclass() == NextShiftCompanionSource.class,
           "NextShift Companion wrapper");
        ok(BreakFlag.class.getSuperclass() == BreakFlagSource.class,
           "BreakFlag wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.AuthClient.Companion")
                .getSuperclass() == AuthClientCompanionSource.class,
           "AuthClient Companion wrapper");
        ok(Signing.class.getSuperclass() == SigningSource.class,
           "Signing wrapper");
        ok(WriteKey.class.getSuperclass() == WriteKeySource.class,
           "WriteKey wrapper");
        ok(SessionRecovery.class.getSuperclass()
                == SessionRecoverySource.class, "SessionRecovery wrapper");
        ok(CrashLog.class.getSuperclass() == CrashLogSource.class,
           "CrashLog wrapper");
        ok(CrashLogSource.class.getInterfaces().length == 1
                && CrashLogSource.class.getInterfaces()[0]
                        == Thread.UncaughtExceptionHandler.class,
           "CrashLog handler interface");
        ok(DeliveryGate.class.getSuperclass() == DeliveryGateSource.class,
           "DeliveryGate wrapper");
        ok(RiderName.class.getSuperclass() == RiderNameSource.class,
           "RiderName wrapper");
        ok(AuthDoor.class.getSuperclass() == AuthDoorSource.class,
           "AuthDoor wrapper");
        ok(SessionGate.class.getSuperclass() == SessionGateSource.class,
           "SessionGate wrapper");
        ok(WaLink.class.getSuperclass() == WaLinkSource.class,
           "WaLink wrapper");
        ok(TogoApp.class.getSuperclass() == TogoAppSource.class,
           "TogoApp wrapper");
        ok(TogoAppSource.class.getSuperclass()
                == android.app.Application.class, "TogoApp Application");
        ok(Assignments.class.getSuperclass() == AssignmentsSource.class,
           "Assignments wrapper");
        ok(Typefaces.class.getSuperclass() == TypefacesSource.class,
           "Typefaces wrapper");
        ok(PendingDelivery.class.getSuperclass()
                == PendingDeliverySource.class, "PendingDelivery wrapper");
        ok(BreakFlag.INSTANCE.getClass() == BreakFlag.class
                && Signing.INSTANCE.getClass() == Signing.class
                && WriteKey.INSTANCE.getClass() == WriteKey.class
                && SessionRecovery.INSTANCE.getClass()
                        == SessionRecovery.class
                && DeliveryGate.INSTANCE.getClass() == DeliveryGate.class
                && RiderName.INSTANCE.getClass() == RiderName.class
                && AuthDoor.INSTANCE.getClass() == AuthDoor.class
                && SessionGate.INSTANCE.getClass() == SessionGate.class
                && WaLink.INSTANCE.getClass() == WaLink.class
                && Assignments.INSTANCE.getClass() == Assignments.class
                && Typefaces.INSTANCE.getClass() == Typefaces.class
                && PendingDelivery.INSTANCE.getClass()
                        == PendingDelivery.class,
           "INSTANCE singletons");

        // WalletPage Period + parse null
        ok(WalletPage.Period.values().length == 5
                && WalletPage.Period.TODAY.ordinal() == 0
                && WalletPage.Period.YESTERDAY.ordinal() == 1
                && WalletPage.Period.WEEK.ordinal() == 2
                && WalletPage.Period.MONTH.ordinal() == 3
                && WalletPage.Period.DAY.ordinal() == 4, "Period order");
        eq(WalletPage.Period.TODAY.getKey(), "today", "Period today key");
        eq(WalletPage.Period.TODAY.getLabel(), "اليوم", "Period today label");
        eq(WalletPage.Period.YESTERDAY.getKey(), "yesterday",
           "Period yesterday key");
        eq(WalletPage.Period.WEEK.getKey(), "week", "Period week key");
        eq(WalletPage.Period.WEEK.getLabel(), "هذا الأسبوع",
           "Period week label");
        eq(WalletPage.Period.MONTH.getKey(), "month", "Period month key");
        eq(WalletPage.Period.DAY.getKey(), "day", "Period day key");
        eq(WalletPage.Period.DAY.getLabel(), "يوم محدد", "Period day label");
        ok(WalletPage.Period.getEntries().size() == 5, "Period entries");
        ok(WalletPage.Companion.parse(null, null) == null,
           "Wallet parse null summary");
        ok(WalletPage.Companion.getClass().getMethod("parse",
                org.json.JSONObject.class, org.json.JSONObject.class)
                .getReturnType() == WalletPage.Summary.class,
           "Wallet parse signature");

        // NextShift Companion نصوص ذهبية
        eq(NextShift.Companion.ordersText(0),
           "لا توجد طلبات مسندة إليك حتى الآن", "ordersText 0");
        eq(NextShift.Companion.ordersText(1), "طلب واحد مسند إليك",
           "ordersText 1");
        eq(NextShift.Companion.ordersText(2), "طلبان مسندان إليك",
           "ordersText 2");
        eq(NextShift.Companion.ordersText(5), "5 طلبات مسندة إليك",
           "ordersText 5");
        eq(NextShift.Companion.ordersText(11), "11 طلبًا مسندًا إليك",
           "ordersText 11");
        eq(NextShift.Companion.lateText(60000L), "أنت متأخر دقيقة",
           "lateText 1m");
        eq(NextShift.Companion.lateText(120000L), "أنت متأخر دقيقتين",
           "lateText 2m");
        eq(NextShift.Companion.lateText(300000L), "أنت متأخر 5 دقائق",
           "lateText 5m");
        eq(NextShift.Companion.lateText(3600000L), "أنت متأخر ساعة",
           "lateText 1h");
        eq(NextShift.Companion.lateText(7200000L), "أنت متأخر ساعتين",
           "lateText 2h");
        eq(NextShift.Companion.lateText(3900000L),
           "أنت متأخر ساعة و5 دقائق", "lateText 1h5m");
        ok(NextShift.Companion.of(false, Boolean.FALSE, null, false, false,
                1000L, 0L, 1000L, 1000L, 3, 1000L) == null,
           "NextShift of unknown");
        ok(NextShift.Companion.of(true, Boolean.TRUE, null, false, false,
                1000L, 0L, 1000L, 1000L, 3, 1000L) == null,
           "NextShift of canOperate");
        long start = 1767304800000L; // 2026-01-01 12:00 Cairo approx
        NextShift late = NextShift.Companion.of(true, Boolean.FALSE, null,
                false, false, start, start + 3600000L, start + 600000L,
                start + 600000L, 2, start + 600000L);
        ok(late != null && late.getLate(), "NextShift of late");
        eq(late.getOrdersLine(), "طلبان مسندان إليك", "NextShift orders");
        eq(late.getLateLine(), "أنت متأخر 10 دقائق", "NextShift lateLine");

        // AuthClient Companion
        eq(AuthClient.Companion.arabic("INVALID_EMAIL_OR_PASSWORD", 400),
           "رقم الهاتف أو كلمة المرور غير صحيح", "arabic invalid");
        eq(AuthClient.Companion.arabic("x", 401),
           "رقم الهاتف أو كلمة المرور غير صحيح", "arabic 401");
        eq(AuthClient.Companion.arabic("x", 429),
           "محاولات كثيرة. انتظر قليلًا ثم أعد المحاولة.", "arabic 429");
        eq(AuthClient.Companion.arabic("x", 403),
           "لا يمكن الدخول بهذا الحساب. تواصل مع الإدارة.", "arabic 403");
        eq(AuthClient.Companion.arabic("x", 500),
           "مشكلة في السيرفر، حاول تاني", "arabic 500");
        eq(AuthClient.Companion.arabic("x", 400),
           "تعذّر تسجيل الدخول. تحقق من الاتصال ثم أعد المحاولة.",
           "arabic other");
        eq(AuthClient.Companion.normPhone("0100 000 0000"), "01000000000",
           "normPhone local");
        eq(AuthClient.Companion.normPhone("+20 100 000 0000"), "01000000000",
           "normPhone +20");
        eq(AuthClient.Companion.normPhone("00201000000000"), "01000000000",
           "normPhone 0020");
        eq(AuthClient.Companion.normPhone("1000000000"), "01000000000",
           "normPhone 10 digits");
        eq(AuthClient.Companion.phoneEmail("01000000000"),
           "01000000000@togo-app.com", "phoneEmail");
        eq(AuthClient.Companion.legacySuffix("abc"), "abc@togo",
           "legacySuffix");

        // Signing digest ذهبي على بايتات تجربة (لا مفاتيح)
        Method digest = SigningSource.class.getDeclaredMethod("digest",
                byte[].class);
        digest.setAccessible(true);
        eq(digest.invoke(Signing.INSTANCE, new Object[]{new byte[0]}),
           "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855",
           "Signing digest empty");
        eq(digest.invoke(Signing.INSTANCE,
                new Object[]{"abc".getBytes("UTF-8")}),
           "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
           "Signing digest abc");
        ok(Signing.class.getMethod("installed", android.content.Context.class)
                .getReturnType() == String.class, "Signing installed sig");
        ok(Signing.class.getMethod("archive", android.content.Context.class,
                java.io.File.class).getReturnType() == String.class,
           "Signing archive sig");
        ok(WriteKey.class.getMethod("keyFor", android.content.Context.class,
                String.class, String.class, String.class).getReturnType()
                == String.class, "WriteKey keyFor sig");
        ok(WriteKey.class.getMethod("clear", android.content.Context.class,
                String.class, String.class) != null, "WriteKey clear sig");

        // SessionRecovery Decision + توقيعات
        ok(SessionRecovery.Decision.values().length == 2
                && SessionRecovery.Decision.RETRY.ordinal() == 0
                && SessionRecovery.Decision.SIGN_IN.ordinal() == 1,
           "Decision order");
        ok(SessionRecovery.Decision.getEntries().size() == 2,
           "Decision entries");
        ok(SessionRecovery.class.getMethod("decide", String.class,
                kotlin.jvm.functions.Function0.class).getReturnType()
                == SessionRecovery.Outcome.class, "decide sig");
        ok(CrashLog.class.getMethod("install", android.content.Context.class)
                != null, "CrashLog install sig");
        ok(CrashLog.class.getMethod("stage", android.content.Context.class,
                String.class) != null, "CrashLog stage sig");

        // DeliveryGate منطق ذهبي
        ok(DeliveryGate.LIMIT_METERS == 250.0d
                && DeliveryGate.MAX_FIX_ACCURACY_METERS == 50.0d
                && DeliveryGate.MAX_FIX_AGE_MS == 5000L
                && "approximate_address".equals(DeliveryGate.APPROXIMATE),
           "DeliveryGate constants");
        ok(DeliveryGate.INSTANCE.isApproximate("approximate_address"),
           "isApproximate true");
        ok(!DeliveryGate.INSTANCE.isApproximate("gps"), "isApproximate false");
        ok(!DeliveryGate.INSTANCE.isApproximate(null), "isApproximate null");
        eq(DeliveryGate.INSTANCE.fixRejection(null, null), "no-fix",
           "fixRejection no-fix");
        eq(DeliveryGate.INSTANCE.fixRejection(5001L, 10.0d), "stale",
           "fixRejection stale");
        eq(DeliveryGate.INSTANCE.fixRejection(-1L, 10.0d), "stale",
           "fixRejection negative");
        eq(DeliveryGate.INSTANCE.fixRejection(100L, null), "coarse",
           "fixRejection coarse null");
        eq(DeliveryGate.INSTANCE.fixRejection(100L, Double.NaN), "coarse",
           "fixRejection coarse NaN");
        eq(DeliveryGate.INSTANCE.fixRejection(100L, 51.0d), "coarse",
           "fixRejection coarse 51");
        ok(DeliveryGate.INSTANCE.fixRejection(5000L, 50.0d) == null,
           "fixRejection ok edge");
        ok(Math.abs(DeliveryGate.INSTANCE.meters(0, 0, 0, 0)) < 0.001,
           "meters zero");
        ok(Math.abs(DeliveryGate.INSTANCE.meters(0, 0, 0, 1) - 111194.9266)
                < 0.01, "meters one degree lng");
        ok(DeliveryGate.INSTANCE.metersToCustomer(null, 1.0d, "gps", 1.0d,
                1.0d) == null, "metersToCustomer null order");
        ok(DeliveryGate.INSTANCE.metersToCustomer(1.0d, 1.0d,
                "approximate_address", 1.0d, 1.0d) == null,
           "metersToCustomer approximate");
        ok(DeliveryGate.INSTANCE.allows(null, null, "gps", null, null),
           "allows null meters");

        // RiderName منطق ذهبي
        eq(RiderName.FALLBACK, "ToGo", "RiderName fallback const");
        ok(RiderName.INSTANCE.clean(null) == null, "clean null");
        ok(RiderName.INSTANCE.clean("  ") == null, "clean blank");
        ok(RiderName.INSTANCE.clean("null") == null, "clean null word");
        ok(RiderName.INSTANCE.clean("N/A") == null, "clean n/a");
        eq(RiderName.INSTANCE.clean("  أحمد  "), "أحمد", "clean trim");
        eq(RiderName.INSTANCE.resolve(null, "سارة", "0100", "ToGo"), "سارة",
           "resolve state");
        eq(RiderName.INSTANCE.resolve("null", null, "0100", "ToGo"), "0100",
           "resolve phone");
        eq(RiderName.INSTANCE.resolve(null, null, null, "احتياطي"), "احتياطي",
           "resolve fallback");
        eq(RiderName.INSTANCE.resolve(null, null, null, "null"), "ToGo",
           "resolve ToGo");
        eq(RiderName.resolve$default(RiderName.INSTANCE, null, null, null,
                "x", 8, null), "ToGo", "resolve$default mask");
        eq(RiderName.INSTANCE.initial("  أحمد"), "أ", "initial arabic");
        eq(RiderName.INSTANCE.initial("ahmed"), "A", "initial upper");
        eq(RiderName.INSTANCE.initial(null), "", "initial null");
        eq(RiderName.INSTANCE.initial("---"), "", "initial dashes");

        // AuthDoor منطق ذهبي
        eq(AuthDoor.STRIP_ACTION, "تسجيل الدخول", "AuthDoor action");
        ok(AuthDoor.Step.values().length == 3
                && AuthDoor.Step.IGNORE.ordinal() == 0
                && AuthDoor.Step.OPEN_DOOR.ordinal() == 1
                && AuthDoor.Step.STAY_WITH_STRIP.ordinal() == 2,
           "Step order");
        ok(AuthDoor.Step.getEntries().size() == 3, "Step entries");
        ok(AuthDoor.INSTANCE.onExpired("OTHER", false)
                == AuthDoor.Step.IGNORE, "onExpired other");
        ok(AuthDoor.INSTANCE.onExpired("SIGNED_OUT", true)
                == AuthDoor.Step.IGNORE, "onExpired shown");
        ok(AuthDoor.INSTANCE.onExpired("SIGNED_OUT", false)
                == AuthDoor.Step.OPEN_DOOR, "onExpired signed out");
        ok(AuthDoor.INSTANCE.onExpired("AUTH_REQUIRED", false)
                == AuthDoor.Step.STAY_WITH_STRIP, "onExpired auth required");

        // SessionGate/WaLink
        ok(SessionGate.class.getMethod("ensureFresh",
                android.content.Context.class).getReturnType() == String.class,
           "ensureFresh sig");
        ok(SessionGate.class.getMethod("freshJwt",
                android.content.Context.class, String.class).getReturnType()
                == String.class, "freshJwt sig");
        eq(WaLink.INSTANCE.waNum(null), null, "waNum null");
        eq(WaLink.INSTANCE.waNum(""), null, "waNum empty");
        eq(WaLink.INSTANCE.waNum("0100 000-0000"), "201000000000",
           "waNum local");
        eq(WaLink.INSTANCE.waNum("+20 100 000 0000"), "201000000000",
           "waNum plus");
        eq(WaLink.INSTANCE.waNum("00201000000000"), "201000000000",
           "waNum 00");
        eq(WaLink.INSTANCE.waNum("201000000000"), "201000000000",
           "waNum intl");
        ok(WaLink.INSTANCE.message(null).contains("مندوب التوصيل"),
           "message fallback name");
        ok(WaLink.INSTANCE.message(" أحمد ").contains("مع حضرتك أحمد من ToGo"),
           "message name");
        ok(WaLink.INSTANCE.waUrl("", "أحمد") == null, "waUrl null num");
        ok(WaLink.INSTANCE.waUrl("01000000000", "أحمد")
                .startsWith("https://wa.me/201000000000?text="),
           "waUrl prefix");

        // TogoApp/Assignments/Typefaces/PendingDelivery/BreakFlag توقيعات
        ok(TogoApp.class.getConstructor() != null, "TogoApp ctor");
        ok(TogoApp.class.getMethod("onCreate") != null, "TogoApp onCreate");
        Assignments.pendingAddress498 = "addr";
        eq(Assignments.pendingAddress498, "addr", "Assignments pending field");
        Assignments.pendingAddress498 = null;
        eq(Assignments.shortRef("ABC", "fb"), "ABC", "shortRef plain");
        eq(Assignments.shortRef("-", "fb"), "fb", "shortRef dash fallback");
        ok(Assignments.class.getMethod("parseDetailed",
                org.json.JSONArray.class).getReturnType()
                == Assignments.Result.class, "parseDetailed signature");
        ok(Typefaces.class.getMethod("init", android.content.Context.class)
                != null, "Typefaces init sig");
        ok(Typefaces.class.getMethod("bold").getReturnType()
                == android.graphics.Typeface.class, "Typefaces bold sig");
        ok(PendingDelivery.class.getMethod("load",
                android.content.Context.class).getReturnType()
                == PendingDelivery.Record.class, "PendingDelivery load sig");
        ok(PendingDelivery.class.getMethod("save",
                android.content.Context.class, String.class, long.class,
                long.class) != null, "PendingDelivery save sig");
        ok(BreakFlag.class.getMethod("status", android.content.Context.class)
                .getReturnType() == BreakFlag.State.class, "BreakFlag status");
        ok(BreakFlag.class.getMethod("manualEnd",
                android.content.Context.class).getReturnType()
                == BreakFlag.ManualEnd.class, "BreakFlag manualEnd");

        System.out.println("Units18454Test OK " + n + " checks");
    }
}
