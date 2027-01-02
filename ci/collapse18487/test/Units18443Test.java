import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import dev.togo.rider.offlinemap.*;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.util.List;

/** اختبار وحدات 18443: عنقود التحديث كامل (UpdateJob/UpdateController/
 * UpdateCardView/CanvasView). الكلاسات اللي تهيئتها الstatic بتعتمد على
 * أندرويد (Handler) بتتفحص بالانعكاس وUnsafe من غير تشغيل clinit. */
public class Units18443Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
            name + " expected=" + b + " actual=" + a);
    }
    static sun.misc.Unsafe unsafe() throws Exception {
        Field f = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return (sun.misc.Unsafe) f.get(null);
    }
    static Object alloc(Class<?> c) throws Exception {
        return unsafe().allocateInstance(c);
    }
    static Method priv(Class<?> c, String name, Class<?>... params)
            throws Exception {
        Method m = c.getDeclaredMethod(name, params);
        m.setAccessible(true);
        return m;
    }
    static float tokenFloat(Class<?> c, String name) throws Exception {
        Field f = c.getField(name); f.setAccessible(true);
        return f.getFloat(null);
    }
    static long tokenLong(Class<?> c, String name) throws Exception {
        Field f = c.getField(name); f.setAccessible(true);
        return f.getLong(null);
    }
    public static class FakeActivity extends Activity {
        public String getPackageName() { return "dev.togo.rider.offlinemap"; }
    }
    public static class FakePaint extends Paint {
        public float measureText(String text) { return text.length() * 10.0f; }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("SECTION // ثوابت");
        // ثوابت UpdateController
        eq(dev.togo.rider.offlinemap.UpdateController.CHANNEL_ID, "rider_update", "CHANNEL_ID");
        eq(dev.togo.rider.offlinemap.UpdateController.EXTRA_INSTALL_READY, "install_ready",
            "EXTRA_INSTALL_READY");
        eq(Integer.valueOf(dev.togo.rider.offlinemap.UpdateController.NOTIFICATION_ID),
            Integer.valueOf(4711), "NOTIFICATION_ID");
        eq(dev.togo.rider.offlinemap.UpdateController.TAG, "RiderUpdate", "TAG");

        System.out.println("SECTION // توقيعات");
        // توقيعات synthetic/access$ حرفيًا
        ok(dev.togo.rider.offlinemap.UpdateJob.class.getMethod("publish$default", UpdateJob.class,
            UpdateCardState.class, String.class, int.class, Object.class) != null,
            "publish$default signature");
        ok(dev.togo.rider.offlinemap.UpdateJob.class.getMethod("start$lambda$6",
            UpdatePatch.Plan.class, UpdateRelease.class, Context.class,
            File.class, File.class) != null, "start$lambda$6 signature");
        ok(dev.togo.rider.offlinemap.UpdateJob.class.getMethod("notifyChanged$lambda$3") != null,
            "notifyChanged$lambda$3 signature");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("access$getActivity$p",
            UpdateController.class) != null, "access$getActivity$p");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("access$getCHANNEL$cp") != null,
            "access$getCHANNEL$cp");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("access$getCard$p",
            UpdateController.class) != null, "access$getCard$p");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("access$onAction",
            UpdateController.class) != null, "access$onAction");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("access$renderCurrent",
            UpdateController.class) != null, "access$renderCurrent");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("check$lambda$6",
            UpdateController.class) != null, "check$lambda$6");
        ok(dev.togo.rider.offlinemap.UpdateController.class.getMethod("worker$lambda$1",
            Runnable.class) != null, "worker$lambda$1");
        ok(dev.togo.rider.offlinemap.UpdateCardView.class.getMethod("_init_$lambda$0",
            UpdateCardView.class, View.class, MotionEvent.class) != null,
            "_init_$lambda$0");
        ok(dev.togo.rider.offlinemap.UpdateCardView.class.getMethod("access$placeButton",
            UpdateCardView.class, RectF.class) != null, "access$placeButton");
        ok(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class.getMethod("press$lambda$6$lambda$5",
            UpdateCardView.CanvasView.class,
            android.animation.ValueAnimator.class) != null,
            "press$lambda$6$lambda$5");

        System.out.println("SECTION // تسلسل");
        // تسلسل الوراثة: الغلافات ترث السورس
        ok(dev.togo.rider.offlinemap.UpdateJob.class.isAssignableFrom(UpdateJob.class),
            "UpdateJob extends source");
        ok(dev.togo.rider.offlinemap.UpdateController.class.isAssignableFrom(UpdateController.class),
            "UpdateController extends source");
        ok(dev.togo.rider.offlinemap.UpdateCardView.class.isAssignableFrom(UpdateCardView.class),
            "UpdateCardView extends source");
        ok(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class.isAssignableFrom(
            UpdateCardView.CanvasView.class), "CanvasView extends source");

        System.out.println("SECTION // UpdateJob: detailFor");
        // UpdateJob: detailFor فروع الباقي (mb من stub بترجع null في CI)
        dev.togo.rider.offlinemap.UpdateJob job = (dev.togo.rider.offlinemap.UpdateJob) alloc(UpdateJob.class);
        ok(job.detailFor(50, 100, 0).endsWith("ميجا، 50%"), "detailFor pct");
        ok(job.detailFor(0, 0, 0).endsWith("ميجا، 0%"), "detailFor zero total");
        ok(job.detailFor(0, 100, 10).endsWith("، باقي 10 ثانية"),
            "detailFor seconds");
        ok(job.detailFor(0, 3600, 60).endsWith("، باقي 1:00 دقيقة"),
            "detailFor minutes");
        ok(job.detailFor(0, 7200, 1).endsWith("، باقي 2:00 ساعة"),
            "detailFor hours");
        ok(job.detailFor(100, 100, 10).endsWith("ميجا، 100%"),
            "detailFor complete no remain");

        System.out.println("SECTION // UpdateJob: reason");
        // UpdateJob: reason
        Method reason = priv(dev.togo.rider.offlinemap.UpdateJob.class, "reason", Exception.class);
        eq(reason.invoke(job, new InterruptedException()), "اتلغى", "reason int");
        eq(reason.invoke(job, new UnknownHostException()), "مفيش اتصال",
            "reason dns");
        eq(reason.invoke(job, new IOException()), "الشبكة قطعت أثناء التنزيل",
            "reason io");
        eq(reason.invoke(job, new RuntimeException()), "حصل خطأ أثناء التنزيل",
            "reason other");

        System.out.println("SECTION // UpdateJob: sha256");
        // UpdateJob: sha256 لملف معروف
        File tmp = File.createTempFile("units18443", ".bin");
        Files.write(tmp.toPath(), "abc".getBytes("UTF-8"));
        Method sha = priv(dev.togo.rider.offlinemap.UpdateJob.class, "sha256", File.class);
        eq(sha.invoke(job, tmp),
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
            "sha256 abc");
        tmp.delete();

        System.out.println("SECTION // UpdateController: parse");
        // UpdateController: parse
        dev.togo.rider.offlinemap.UpdateController ctl =
            (dev.togo.rider.offlinemap.UpdateController) alloc(UpdateController.class);
        Field activityField =
            dev.togo.rider.offlinemap.UpdateController.class.getDeclaredField("activity");
        activityField.setAccessible(true);
        activityField.set(ctl, alloc(FakeActivity.class));
        Method parse = priv(dev.togo.rider.offlinemap.UpdateController.class, "parse", String.class);
        String body = "{\"package\":\"dev.togo.rider.offlinemap\","
            + "\"versionCode\":18443,\"version\":\"1.0\",\"apk\":\"https://x/a.apk\","
            + "\"sha256\":\"abc\",\"size\":123,\"partsBase\":\"https://x/parts\","
            + "\"parts\":[{\"name\":\"p1\",\"size\":10,\"sha256\":\"s1\"},"
            + "{\"name\":\"\",\"size\":1,\"sha256\":\"s\"},null],"
            + "\"patches\":[{\"from\":18442,\"url\":\"https://x/p\",\"sha256\":\"ps\",\"size\":5},"
            + "{\"from\":0,\"url\":\"https://x/q\",\"sha256\":\"\",\"size\":1},"
            + "{\"from\":9,\"url\":\"\",\"sha256\":\"\",\"size\":1}]}";
        UpdateRelease rel = (UpdateRelease) parse.invoke(ctl, body);
        ok(rel != null, "parse ok");
        eq(Integer.valueOf(rel.getVersionCode()), Integer.valueOf(18443),
            "parse versionCode");
        eq(rel.getVersion(), "1.0", "parse version");
        eq(rel.getApkUrl(), "https://x/a.apk", "parse apk");
        eq(rel.getSha256(), "abc", "parse sha256");
        eq(Long.valueOf(rel.getSize()), Long.valueOf(123L), "parse size");
        eq(rel.getPartsBase(), "https://x/parts", "parse partsBase");
        eq(Integer.valueOf(rel.getParts().size()), Integer.valueOf(1),
            "parse parts filtered");
        eq(Integer.valueOf(rel.getPatches().size()), Integer.valueOf(1),
            "parse patches filtered");
        eq(Integer.valueOf(((UpdatePatch.Plan) rel.getPatches().get(0)).getFrom()),
            Integer.valueOf(18442), "parse patch from");
        ok(parse.invoke(ctl, "{\"package\":\"other\"}") == null,
            "parse wrong package");
        ok(parse.invoke(ctl, "not json") == null, "parse bad json");
        String blankBase = "{\"package\":\"dev.togo.rider.offlinemap\","
            + "\"versionCode\":1,\"version\":\"v\",\"apk\":\"a\",\"sha256\":\"\","
            + "\"partsBase\":\"  \"}";
        UpdateRelease rel2 = (UpdateRelease) parse.invoke(ctl, blankBase);
        ok(rel2 != null && rel2.getPartsBase() == null, "parse blank partsBase");
        eq(Integer.valueOf(rel2.getParts().size()), Integer.valueOf(0),
            "parse no parts empty");
        eq(Integer.valueOf(rel2.getPatches().size()), Integer.valueOf(0),
            "parse no patches empty");

        System.out.println("SECTION // CanvasView:");
        // CanvasView: blend/ellipsize/clamp/wrap/fitDetail بPaint وهمية
        dev.togo.rider.offlinemap.UpdateCardView.CanvasView canvas =
            (dev.togo.rider.offlinemap.UpdateCardView.CanvasView) alloc(UpdateCardView.CanvasView.class);
        ok(priv(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class, "blend",
            int.class, int.class, float.class) != null, "blend exists");
        Paint paint = (Paint) alloc(FakePaint.class);
        Method ellipsize = priv(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class, "ellipsize",
            String.class, Paint.class, float.class);
        eq(ellipsize.invoke(canvas, "abc", paint, 100.0f), "abc",
            "ellipsize fits");
        eq(ellipsize.invoke(canvas, "abcdef", paint, 35.0f), "ab…",
            "ellipsize cuts");
        Method clamp = priv(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class, "clamp",
            String.class, Paint.class, float.class);
        eq(clamp.invoke(canvas, "abc", paint, 0.0f), "", "clamp zero width");
        eq(clamp.invoke(canvas, "abc", paint, 100.0f), "abc", "clamp fits");
        Method wrap = priv(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class, "wrap",
            String.class, Paint.class, float.class);
        List wrapped = (List) wrap.invoke(canvas, "aa bb cc", paint, 55.0f);
        eq(Integer.valueOf(wrapped.size()), Integer.valueOf(2), "wrap lines");
        eq(wrapped.get(0), "aa bb", "wrap first");
        eq(wrapped.get(1), "cc", "wrap second");
        Method fitDetail = priv(dev.togo.rider.offlinemap.UpdateCardView.CanvasView.class, "fitDetail",
            String.class, Paint.class, float.class);
        eq(fitDetail.invoke(canvas, "2048 ميجا", paint, 85.0f), "2.0 جيجا",
            "fitDetail giga");
        eq(fitDetail.invoke(canvas, "قصير", paint, 100.0f), "قصير",
            "fitDetail fits");

        System.out.println("SECTION // Tokens");
        // Tokens حرفيًا
        Class<?> tokens = Class.forName(
            "dev.togo.rider.offlinemap.UpdateCardView$CanvasView$Tokens");
        eq(Float.valueOf(tokenFloat(tokens, "CARD_WIDTH_RATIO")),
            Float.valueOf(0.623f), "Tokens ratio");
        eq(Float.valueOf(tokenFloat(tokens, "CARD_MAX_WIDTH")),
            Float.valueOf(280.0f), "Tokens max width");
        eq(Float.valueOf(tokenFloat(tokens, "CARD_HEIGHT")),
            Float.valueOf(71.0f), "Tokens card height");
        eq(Long.valueOf(tokenLong(tokens, "PRESS_MS")),
            Long.valueOf(100L), "Tokens press ms");

        System.out.println("Units18443Test OK " + n);
    }
}
