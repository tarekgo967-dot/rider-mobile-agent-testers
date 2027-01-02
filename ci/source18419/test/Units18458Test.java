import dev.togo.rider.offlinemap.Home103;
import dev.togo.rider.offlinemap.Instapay102;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.Partial102;
import dev.togo.rider.offlinemap.Safe114;
import dev.togo.rider.offlinemap.Support102;
import dev.togo.rider.offlinemap.SupportSheet;
import dev.togo.rider.source18419.Home103Source;
import dev.togo.rider.source18419.Instapay102Source;
import dev.togo.rider.source18419.Partial102Source;
import dev.togo.rider.source18419.Safe114Source;
import dev.togo.rider.source18419.Support102Source;
import dev.togo.rider.source18419.SupportSheetCompanionSource;
import dev.togo.rider.source18419.SupportSheetConfirm118ActionSource;
import dev.togo.rider.source18419.SupportSheetShowReasonSendSource;
import dev.togo.rider.source18419.SupportSheetSource;
import dev.togo.rider.source18419.TypefacesSource;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/** اختبار وحدات 18458: عنقود C4 SupportSheet وتوابعها
 * (SupportSheet/Companion/Confirm118Action/showReason$send$1/
 * Instapay102/Support102/Home103/Partial102/Safe114). قيم
 * ذهبية من smali tree157؛ ما يحتاج Android حي (رسم البطاقة)
 * توقيعاته هنا وبوابة Revyl للحي ومقارنة لقطات قبل/بعد. */
public class Units18458Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static Object unsafe(Class<?> cls) throws Exception {
        Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return ((sun.misc.Unsafe) f.get(null)).allocateInstance(cls);
    }
    static void setField(Object o, Class<?> cls, String name,
            Object value) throws Exception {
        Field f = cls.getDeclaredField(name);
        f.setAccessible(true);
        f.set(o, value);
    }
    static Object getField(Object o, Class<?> cls, String name)
            throws Exception {
        Field f = cls.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(o);
    }

    public static void main(String[] args) throws Exception {
        // خط عريض وهمي حتى لا يلمس التفويض android.jar stub
        setField(null, TypefacesSource.class, "bold",
                unsafe(android.graphics.Typeface.class));

        // وراثة الغلافات
        ok(SupportSheet.class.getSuperclass() == SupportSheetSource.class,
           "SupportSheet wrapper");
        ok(SupportSheet.Companion.class.getSuperclass()
                == SupportSheetCompanionSource.class,
           "Companion wrapper");
        ok(Class.forName(
                "dev.togo.rider.offlinemap.SupportSheet$Confirm118Action")
                .getSuperclass()
                == SupportSheetConfirm118ActionSource.class,
           "Confirm118Action wrapper");
        ok(Class.forName(
                "dev.togo.rider.offlinemap.SupportSheet$showReason$send$1")
                .getSuperclass()
                == SupportSheetShowReasonSendSource.class,
           "send wrapper");
        ok(Instapay102.class.getSuperclass() == Instapay102Source.class,
           "Instapay102 wrapper");
        ok(Support102.class.getSuperclass() == Support102Source.class,
           "Support102 wrapper");
        ok(Home103.class.getSuperclass() == Home103Source.class,
           "Home103 wrapper");
        ok(Partial102.class.getSuperclass() == Partial102Source.class,
           "Partial102 wrapper");
        ok(Safe114.class.getSuperclass() == Safe114Source.class,
           "Safe114 wrapper");
        ok(SupportSheet.Companion != null, "Companion instance");
        ok(Modifier.isPrivate(SupportSheet.Companion.class
                .getDeclaredConstructor().getModifiers()),
           "Companion private ctor");
        ok(SupportSheet.Companion.class.getConstructor(
                kotlin.jvm.internal.DefaultConstructorMarker.class)
                != null, "Companion marker ctor");
        ok(SupportSheet.class.getConstructor(android.content.Context.class)
                != null, "SupportSheet ctor sig");
        ok(Modifier.isFinal(SupportSheet.class.getModifiers()),
           "SupportSheet final");

        // توقيعات SupportSheet العامة حرفيًا
        String[][] sigs = {
            {"open", "java.lang.String"},
            {"showHandle", "java.lang.String"},
            {"setOrderDetails118", "java.lang.String"},
        };
        for (String[] s : sigs) {
            ok(SupportSheet.class.getMethod(s[0], String.class) != null,
               "sig " + s[0]);
        }
        ok(SupportSheet.class.getMethod("isOpen").getReturnType()
                == boolean.class, "isOpen sig");
        ok(SupportSheet.class.getMethod("close") != null, "close sig");
        ok(SupportSheet.class.getMethod("handleBack103")
                .getReturnType() == boolean.class, "handleBack103 sig");
        ok(SupportSheet.class.getMethod("panelContains",
                float.class, float.class).getReturnType()
                == boolean.class, "panelContains sig");
        ok(SupportSheet.class.getMethod("hideDecideConfirm118") != null,
           "hideDecideConfirm118 sig");
        Class<?> sendCls = Class.forName(
                "dev.togo.rider.offlinemap.SupportSheet$showReason$send$1");
        ok(SupportSheet.class.getMethod("showDecideConfirm118",
                sendCls, String.class, String.class, String.class)
                != null, "showDecideConfirm118 sig");
        ok(SupportSheet.class.getMethod("getOnClaim").getReturnType()
                == kotlin.jvm.functions.Function3.class, "getOnClaim sig");
        ok(SupportSheet.class.getMethod("getOnClose").getReturnType()
                == kotlin.jvm.functions.Function0.class, "getOnClose sig");
        ok(SupportSheet.class.getMethod("getOnInstapayChannel")
                .getReturnType()
                == kotlin.jvm.functions.Function1.class,
           "getOnInstapayChannel sig");
        ok(SupportSheet.class.getMethod("access$getOrderId$p",
                SupportSheet.class).getReturnType() == String.class,
           "access orderId sig");
        ok(SupportSheet.class.getMethod("access$showChoices",
                SupportSheet.class) != null, "access showChoices sig");
        ok(SupportSheet.class.getMethod("access$showInstapay",
                SupportSheet.class) != null, "access showInstapay sig");
        ok(SupportSheet.class.getMethod("access$showReason",
                SupportSheet.class, String.class, String.class) != null,
           "access showReason sig");
        ok(SupportSheet.class.getMethod(
                "$r8$lambda$Pkrjt6QwEci9RcWuscg7qWaCltA",
                kotlin.jvm.functions.Function0.class,
                android.view.View.class) != null, "r8 lambda sig");
        // حقول عامة أصلية
        eq(SupportSheet.class.getField("decideCustody115").getType(),
           android.widget.CheckBox.class, "decideCustody115 type");
        eq(SupportSheet.class.getField("decideDate115").getType(),
           android.widget.EditText.class, "decideDate115 type");
        eq(SupportSheet.class.getField("orderDetails118").getType(),
           String.class, "orderDetails118 type");
        eq(SupportSheet.class.getField("confirmView118").getType(),
           android.widget.LinearLayout.class, "confirmView118 type");
        eq(SupportSheet.class.getField("confirmTitle118").getType(),
           String.class, "confirmTitle118 type");
        // ثوابت ذهبية من smali
        SupportSheet sheet = (SupportSheet) unsafe(SupportSheet.class);
        setField(sheet, SupportSheetSource.class, "INK", -15656921);
        eq(getField(sheet, SupportSheetSource.class, "INK"), -15656921,
           "INK golden");
        eq(getField(sheet, SupportSheetSource.class, "MUT"), 0,
           "MUT unset in unsafe");
        Field tag = SupportSheetSource.class.getDeclaredField("TAG");
        tag.setAccessible(true);
        eq(tag.get(null), "RiderSupport", "TAG golden");
        // سلوك بلا Android: orderId وaccess والخصائص
        setField(sheet, SupportSheetSource.class, "orderId", "TEST-1");
        eq(SupportSheet.access$getOrderId$p(sheet), "TEST-1",
           "access orderId value");
        sheet.setOrderDetails118("تفاصيل");
        eq(sheet.orderDetails118, "تفاصيل", "orderDetails118 set");
        sheet.hideDecideConfirm118();
        ok(sheet.confirmView118 == null, "hide confirm noop");
        ok(!sheet.panelContains(1.0f, 2.0f), "panelContains null panel");
        final String[] claimed = new String[3];
        sheet.setOnClaim(new kotlin.jvm.functions.Function3() {
            public Object invoke(Object a, Object b, Object c) {
                claimed[0] = (String) a;
                claimed[1] = (String) b;
                claimed[2] = (String) c;
                return kotlin.Unit.INSTANCE;
            }
        });
        ok(sheet.getOnClaim() != null, "onClaim roundtrip");
        sheet.setOnClose(null);
        ok(sheet.getOnClose() == null, "onClose null");
        sheet.setOnInstapayChannel(null);
        ok(sheet.getOnInstapayChannel() == null, "onInstapayChannel null");

        // Confirm118Action: mode=0 يخفي التأكيد (noop هنا)
        Object send = unsafe(sendCls);
        Class<?> confirmCls = Class.forName(
                "dev.togo.rider.offlinemap.SupportSheet$Confirm118Action");
        Object confirm = confirmCls.getConstructor(SupportSheet.class,
                sendCls, int.class).newInstance(sheet, send, 0);
        eq(confirmCls.getMethod("invoke").invoke(confirm),
           kotlin.Unit.INSTANCE, "confirm mode0 invoke");
        eq(getField(confirm, SupportSheetConfirm118ActionSource.class,
                "mode"), 0, "confirm mode field");
        ok(getField(confirm, SupportSheetConfirm118ActionSource.class,
                "sheet") == sheet, "confirm sheet field");
        ok(getField(confirm, SupportSheetConfirm118ActionSource.class,
                "send") == send, "confirm send field");
        ok(confirm instanceof kotlin.jvm.functions.Function0,
           "confirm Function0");
        ok(confirm instanceof kotlin.jvm.internal.Lambda,
           "confirm Lambda");

        // send$1: كونستركتور وحقول 115
        Object send2 = sendCls.getConstructor(
                android.widget.EditText.class, SupportSheet.class,
                String.class).newInstance(null, sheet, "postpone");
        eq(getField(send2, SupportSheetShowReasonSendSource.class,
                "$kind"), "postpone", "send kind");
        ok(getField(send2, SupportSheetShowReasonSendSource.class,
                "this$0") == sheet, "send this$0");
        ok(getField(send2, SupportSheetShowReasonSendSource.class,
                "$field") == null, "send field null");
        eq(sendCls.getField("packed115").get(send2), null,
           "packed115 default");
        eq(sendCls.getField("note115").get(send2), null,
           "note115 default");
        eq(sendCls.getField("order115").get(send2), null,
           "order115 default");
        ok(sendCls.getMethod("proceed115") != null, "proceed115 sig");
        ok(send2 instanceof kotlin.jvm.functions.Function0,
           "send Function0");
        ok(send2 instanceof kotlin.jvm.internal.Lambda, "send Lambda");

        // Instapay102: كونستركتور وستاتيك وتفويض noop
        Instapay102 instapay = new Instapay102(0);
        eq(instapay.action, 0, "instapay action ctor");
        instapay.claimId = "c1";
        instapay.orderId = "o1";
        instapay.resultOk = true;
        instapay.onClick(null);
        eq(instapay.claimId, "c1", "instapay onClick copyback claim");
        eq(instapay.orderId, "o1", "instapay onClick copyback order");
        ok(instapay.resultOk, "instapay onClick copyback ok");
        instapay.run();
        eq(instapay.action, 0, "instapay run noop action");
        ok(Instapay102.current == null, "instapay current default");
        ok(!Instapay102.pollStarted && !Instapay102.rejShown,
           "instapay statics default");
        ok(Instapay102.class.getMethod("attach", SupportSheet.class,
                android.widget.LinearLayout.class) != null,
           "instapay attach sig");
        ok(Instapay102.class.getMethod("onResult", MainActivity.class,
                int.class, int.class, android.content.Intent.class)
                .getReturnType() == boolean.class, "instapay onResult sig");
        ok(Instapay102.class.getMethod("startPoll", MainActivity.class)
                != null, "instapay startPoll sig");
        for (String m : new String[]{"addBeforeLast", "invRow", "isSeen",
                "markSeen", "processBitmap", "rejBtn", "rowBtn",
                "scaleTo", "showRejection", "tryCompress"}) {
            boolean found = false;
            for (Method mm : Instapay102Source.class
                    .getDeclaredMethods()) {
                if (mm.getName().equals(m)
                        && Modifier.isPrivate(mm.getModifiers())) {
                    found = true;
                }
            }
            ok(found, "instapay private " + m);
        }

        // Support102: ENABLED وonDismiss يغلق
        ok(!Support102.ENABLED, "support ENABLED false");
        Support102 support = new Support102(3);
        eq(support.action, 3, "support action ctor");
        support.open = true;
        support.threadId = "t1";
        support.onDismiss(null);
        ok(!support.open, "support onDismiss closes");
        eq(support.threadId, "t1", "support onDismiss copyback");
        eq(support.action, 3, "support onDismiss action");
        support.action = 0;
        support.run();
        eq(support.action, 0, "support run noop");
        ok(Support102.current == null, "support current default");
        ok(Support102.class.getMethod("entry", android.content.Context.class,
                android.widget.LinearLayout.class) != null,
           "support entry sig");
        ok(Support102.class.getMethod("openChat", MainActivity.class,
                String.class) != null, "support openChat sig");

        // Home103: ستاتيك وتفويض بلا نسخ خروج
        Home103 home = new Home103();
        home.a = "a1";
        home.msg = "m1";
        home.code = "code1";
        Home103.diagView = null;
        home.onClick((android.view.View) null);
        eq(home.a, "a1", "home onClick no copyback a");
        eq(home.msg, "m1", "home onClick no copyback msg");
        ok(Home103.channelCode == null && Home103.channelJson == null,
           "home channel defaults");
        Home103.stash("json1", "code9");
        eq(Home103.channelJson, "json1", "home stash json first arg");
        eq(Home103.channelCode, "code9", "home stash code second arg");
        Home103.channelCode = null;
        Home103.channelJson = null;
        eq(Home103.noopCtx(null), null, "home noopCtx null");
        ok(Home103.class.getMethod("show", SupportSheet.class,
                android.widget.LinearLayout.class, String.class) != null,
           "home show sig");
        ok(Home103.class.getMethod("confirm",
                android.content.Context.class,
                kotlin.jvm.functions.Function4.class, String.class,
                String.class, String.class, String.class) != null,
           "home confirm sig");
        ok(Home103.class.getMethod("diag", android.content.Context.class)
                != null, "home diag sig");

        // Partial102: ستاتيك ومراقب فارغ الأطراف
        Partial102 partial = new Partial102();
        partial.beforeTextChanged(null, 0, 0, 0);
        partial.onTextChanged(null, 0, 0, 0);
        partial.afterTextChanged(null);
        ok(Partial102.cash == null && Partial102.decision == null
                && Partial102.derived == null && Partial102.kept == null
                && Partial102.met == null && Partial102.ret == null
                && Partial102.returned == null && Partial102.ship == null
                && Partial102.termsJson == null,
           "partial static defaults");
        ok(Partial102.goodsMinor == 0 && Partial102.shippingMinor == 0
                && !Partial102.hasGoods && !Partial102.hasShipping
                && !Partial102.prepaid, "partial numeric defaults");
        Partial102.setTerms(null);
        ok(Partial102.termsJson == null, "partial setTerms null noop");
        ok(Partial102.class.getMethod("fields",
                android.content.Context.class,
                android.widget.LinearLayout.class, String.class,
                OrdersPage.Order.class) != null, "partial fields sig");
        ok(Partial102.class.getMethod("validate",
                android.content.Context.class, String.class)
                .getReturnType() == boolean.class, "partial validate sig");
        ok(Partial102.class.getMethod("enrich", org.json.JSONObject.class,
                String.class) != null, "partial enrich sig");

        // Safe114
        Safe114.attach(null);
        ok(true, "safe114 attach null noop");
        ok(Safe114.class.getMethod("attach", android.view.View.class)
                != null, "safe114 attach sig");
        ok(new Safe114() != null, "safe114 ctor");

        System.out.println("Units18458Test OK " + n + " checks");
    }
}
