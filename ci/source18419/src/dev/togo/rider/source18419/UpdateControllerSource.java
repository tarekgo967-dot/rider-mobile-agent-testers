package dev.togo.rider.source18419;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.FileProvider;
import dev.togo.rider.offlinemap.BuildConfig;
import dev.togo.rider.offlinemap.InstallSession;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.R;
import dev.togo.rider.offlinemap.UpdateCardContent;
import dev.togo.rider.offlinemap.UpdateCardState;
import dev.togo.rider.offlinemap.UpdateCardText;
import dev.togo.rider.offlinemap.UpdateCardView;
import dev.togo.rider.offlinemap.UpdateController;
import dev.togo.rider.offlinemap.UpdateJob;
import dev.togo.rider.offlinemap.UpdateLog;
import dev.togo.rider.offlinemap.UpdatePatch;
import dev.togo.rider.offlinemap.UpdateRelease;
import dev.togo.rider.offlinemap.UpdateService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18443: نقل وحدة UpdateController كاملة من smali إلى سورس Java مترجم،
 * تكافؤ سطر بسطر: نفس الثوابت وCHANNEL من BuildConfig ونفس اللوجات
 * وحراس async-guard111/110 ونفس parse لمفاتيح JSON حرفيًا
 * (package/versionCode/version/apk/sha256/size/partsBase/parts/patches)
 * ونفس فروع renderCurrent/onAction/onReady/install/notifyReady.
 * UpdateController في smali غلاف يرث UpdateControllerSource وبيحتفظ
 * بـCompanion وclinit والكونستركتور بنفس التوقيع؛ WhenMappings واللامبدات
 * الداخلية القديمة اتحذفت لأن مرجعها الوحيد كان الجسم القديم.
 * access$ بنفس التوقيع (الباراميتر UpdateController).
 */
public class UpdateControllerSource {
    public static final String CHANNEL_ID = "rider_update";
    public static final String EXTRA_INSTALL_READY = "install_ready";
    public static final int NOTIFICATION_ID = 4711;
    public static final String TAG = "RiderUpdate";
    private static final String CHANNEL = BuildConfig.UPDATE_CHANNEL;
    private final Activity activity;
    private final UpdateCardView card;
    private final Function0 cardListener;
    private final OkHttpClient client;
    private Function0 isForeground;
    private volatile String lastInstallFailure;
    private Function1 onResult;
    private final ExecutorService worker;

    public UpdateControllerSource(Activity activity, UpdateCardView card) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(card, "card");
        this.activity = activity;
        this.card = card;
        this.client = new OkHttpClient();
        this.worker = Executors.newSingleThreadExecutor(new ThreadFactory() {
            public Thread newThread(Runnable runnable) {
                return UpdateControllerSource.worker$lambda$1(runnable);
            }
        });
        this.lastInstallFailure = "";
        this.isForeground = new Function0() {
            public Object invoke() {
                return Boolean.FALSE;
            }
        };
        this.cardListener = new Function0() {
            public Object invoke() {
                UpdateControllerSource.this.renderCurrent();
                return Unit.INSTANCE;
            }
        };
    }

    public static final Activity access$getActivity$p(UpdateController self) {
        return ((UpdateControllerSource) self).activity;
    }

    public static final String access$getCHANNEL$cp() {
        return CHANNEL;
    }

    public static final UpdateCardView access$getCard$p(UpdateController self) {
        return ((UpdateControllerSource) self).card;
    }

    public static final void access$onAction(UpdateController self) {
        ((UpdateControllerSource) self).onAction();
    }

    public static final void access$renderCurrent(UpdateController self) {
        ((UpdateControllerSource) self).renderCurrent();
    }

    public static final Thread worker$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "rider-update-check");
        thread.setDaemon(true);
        return thread;
    }

    public final String getLastInstallFailure() {
        return this.lastInstallFailure;
    }

    public final Function0 isForeground() {
        return this.isForeground;
    }

    public final void setForeground(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.isForeground = function0;
    }

    public final Function1 getOnResult() {
        return this.onResult;
    }

    public final void setOnResult(Function1 function1) {
        this.onResult = function1;
    }

    public final void checkNow() {
        check();
    }

    public final void start() {
        try {
            start$orig111();
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 updStart", th);
        }
    }

    public final void start$orig111() {
        UpdateJob.INSTANCE.bind(this.activity);
        this.card.setOnAction(new Function0() {
            public Object invoke() {
                UpdateControllerSource.this.onAction();
                return Unit.INSTANCE;
            }
        });
        this.card.setOnFallback(new Function0() {
            public Object invoke() {
                Log.i(TAG, "update-card-fallback reason=no-action");
                UpdateService$Companion.begin(
                    UpdateControllerSource.this.activity);
                return Unit.INSTANCE;
            }
        });
        attach("start");
        if (UpdateJob.INSTANCE.getRelease() != null) {
            UpdateRelease release = UpdateJob.INSTANCE.getRelease();
            Log.i(TAG, "update-check-skip reason=already-known version="
                + (release != null ? release.getVersion() : null));
        } else {
            check();
        }
    }

    private final void attach(String reason) {
        this.card.bringToFront();
        UpdateJob.INSTANCE.addListener(this.cardListener);
        renderCurrent();
        Log.i(TAG, "update-card-attach reason=" + reason
            + " state=" + UpdateJob.INSTANCE.getState()
            + " running=" + UpdateJob.INSTANCE.isRunning()
            + " done=" + UpdateJob.INSTANCE.getDone()
            + " total=" + UpdateJob.INSTANCE.getTotal()
            + " visible=" + (this.card.getVisibility() == 0));
    }

    private final void check() {
        Log.i(TAG, "update-check-start url=" + CHANNEL);
        final UpdateController self = (UpdateController) this;
        this.worker.execute(new Runnable() {
            public void run() {
                UpdateControllerSource.check$lambda$6(self);
            }
        });
    }

    public static final void check$lambda$6(UpdateController self) {
        try {
            check$lambda$6$orig110(self);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard110 updateCheck", th);
        }
    }

    private static final void check$lambda$6$orig110(
            final UpdateController this$0w) {
        Intrinsics.checkNotNullParameter(this$0w, "this$0");
        final UpdateControllerSource this$0 = this$0w;
        long began = System.currentTimeMillis();
        try {
            Response response = this$0.client.newCall(
                new Request.Builder().url(CHANNEL).build()).execute();
            try {
                Log.i(TAG, "update-check-response code=" + response.code()
                    + " ms=" + (System.currentTimeMillis() - began));
                if (!response.isSuccessful()) {
                    throw new IllegalStateException("channel " + response.code());
                }
                ResponseBody body = response.body();
                String string = body != null ? body.string() : null;
                if (string == null) {
                    string = "";
                }
                CloseableKt.closeFinally(response, null);
                response = null;
                UpdateRelease parse = this$0.parse(string);
                if (parse == null) {
                    Log.i(TAG, "update-check-parse-failed bytes=" + string.length());
                    this$0.activity.runOnUiThread(new Runnable() {
                        public void run() {
                            UpdateControllerSource.check$lambda$6$lambda$3(this$0w);
                        }
                    });
                    return;
                }
                long installed = this$0.activity.getPackageManager()
                    .getPackageInfo(this$0.activity.getPackageName(), 0)
                    .getLongVersionCode();
                Log.i(TAG, "update-check-parsed remote=" + parse.getVersionCode()
                    + " installed=" + installed
                    + " size=" + parse.getSize()
                    + " apk=" + parse.getApkUrl());
                if (parse.getVersionCode() <= installed) {
                    Log.i(TAG, "update-check-none reason=up-to-date remote="
                        + parse.getVersionCode() + " installed=" + installed);
                    this$0.activity.runOnUiThread(new Runnable() {
                        public void run() {
                            UpdateControllerSource.check$lambda$6$lambda$4(this$0w);
                        }
                    });
                    return;
                }
                UpdateJob.INSTANCE.setRelease(parse);
                boolean canInstall = UpdateJob.INSTANCE.canInstall(this$0.activity);
                Log.i(TAG, "update-permission-check allowed=" + canInstall
                    + " sdk=" + Build.VERSION.SDK_INT);
                UpdateJob.publish$default(UpdateJob.INSTANCE,
                    canInstall ? UpdateCardState.AVAILABLE
                        : UpdateCardState.PERMISSION_DENIED, null, 2, null);
                Log.i(TAG, "update-card-shown state="
                    + (canInstall ? "AVAILABLE" : "PERMISSION_DENIED")
                    + " version=" + parse.getVersion());
            } finally {
                if (response != null) {
                    CloseableKt.closeFinally(response, null);
                }
            }
        } catch (Exception e) {
            Log.i(TAG, "update-check-failed step=channel text="
                + e.getClass().getSimpleName() + ": " + e.getMessage());
            this$0.activity.runOnUiThread(new Runnable() {
                public void run() {
                    UpdateControllerSource.check$lambda$6$lambda$5(this$0w);
                }
            });
        }
    }

    public static final void check$lambda$6$lambda$3(UpdateController this$0w) {
        Intrinsics.checkNotNullParameter(this$0w, "this$0");
        UpdateControllerSource this$0 = this$0w;
        Function1 function1 = this$0.onResult;
        if (function1 != null) {
            function1.invoke("تعذّر فحص التحديث الآن");
        }
    }

    public static final void check$lambda$6$lambda$4(UpdateController this$0w) {
        Intrinsics.checkNotNullParameter(this$0w, "this$0");
        UpdateControllerSource this$0 = this$0w;
        Function1 function1 = this$0.onResult;
        if (function1 != null) {
            function1.invoke("أنت على أحدث إصدار");
        }
    }

    public static final void check$lambda$6$lambda$5(UpdateController this$0w) {
        Intrinsics.checkNotNullParameter(this$0w, "this$0");
        UpdateControllerSource this$0 = this$0w;
        Function1 function1 = this$0.onResult;
        if (function1 != null) {
            function1.invoke("تعذّر فحص التحديث الآن");
        }
    }

    private final UpdateRelease parse(String body) {
        try {
            JSONObject json = new JSONObject(body);
            if (!Intrinsics.areEqual(json.optString("package"),
                    this.activity.getPackageName())) {
                return null;
            }
            int versionCode = json.getInt("versionCode");
            String version = json.getString("version");
            Intrinsics.checkNotNullExpressionValue(version, "getString(...)");
            String apk = json.getString("apk");
            Intrinsics.checkNotNullExpressionValue(apk, "getString(...)");
            String sha256 = json.getString("sha256");
            Intrinsics.checkNotNullExpressionValue(sha256, "getString(...)");
            long size = json.optLong("size", 0L);
            String partsBase = json.optString("partsBase", "");
            Intrinsics.checkNotNull(partsBase);
            if (StringsKt.isBlank(partsBase)) {
                partsBase = null;
            }
            List parts;
            JSONArray partsArray = json.optJSONArray("parts");
            if (partsArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < partsArray.length(); i++) {
                    JSONObject partJson = partsArray.optJSONObject(i);
                    PartPlan$Part part = null;
                    if (partJson != null) {
                        Intrinsics.checkNotNull(partJson);
                        String name = partJson.optString("name", "");
                        Intrinsics.checkNotNull(name);
                        if (!StringsKt.isBlank(name)) {
                            String partSha = partJson.optString("sha256", "");
                            Intrinsics.checkNotNullExpressionValue(partSha,
                                "optString(...)");
                            part = new PartPlan$Part(name,
                                partJson.optLong("size", 0L), partSha);
                        }
                    }
                    if (part != null) {
                        arrayList.add(part);
                    }
                }
                parts = arrayList;
            } else {
                parts = Collections.emptyList();
            }
            List patches;
            JSONArray patchesArray = json.optJSONArray("patches");
            if (patchesArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < patchesArray.length(); i++) {
                    JSONObject patchJson = patchesArray.optJSONObject(i);
                    UpdatePatch$Plan plan = null;
                    if (patchJson != null) {
                        Intrinsics.checkNotNull(patchJson);
                        String url = patchJson.optString("url", "");
                        int from = patchJson.optInt("from", 0);
                        Intrinsics.checkNotNull(url);
                        if (!StringsKt.isBlank(url) && from > 0) {
                            String patchSha = patchJson.optString("sha256", "");
                            Intrinsics.checkNotNullExpressionValue(patchSha,
                                "optString(...)");
                            plan = new UpdatePatch$Plan(from, url, patchSha,
                                patchJson.optLong("size", 0L));
                        }
                    }
                    if (plan != null) {
                        arrayList.add(plan);
                    }
                }
                patches = arrayList;
            } else {
                patches = Collections.emptyList();
            }
            return new UpdateRelease(versionCode, version, apk, sha256, size,
                partsBase, parts, patches);
        } catch (Exception e) {
            return null;
        }
    }

    private final void renderCurrent() {
        try {
            renderCurrent$orig111();
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 updRender", th);
        }
    }

    private final void renderCurrent$orig111() {
        UpdateCardState state = UpdateJob.INSTANCE.getState();
        float done = UpdateJob.INSTANCE.getTotal() > 0
            ? (float) UpdateJob.INSTANCE.getDone()
                / (float) UpdateJob.INSTANCE.getTotal()
            : 0.0f;
        UpdateCardContent content;
        switch (state) {
            case HIDDEN:
                content = null;
                break;
            case DOWNLOADING:
                content = UpdateCardText.of$default(UpdateCardText.INSTANCE, state,
                    UpdateJob.INSTANCE.getDetail(), Float.valueOf(done), null, 8, null);
                break;
            default:
                content = UpdateCardText.of$default(UpdateCardText.INSTANCE, state,
                    UpdateJob.INSTANCE.getDetail(), null, null, 12, null);
                break;
        }
        this.card.render(content);
        if (state != UpdateCardState.READY
                || UpdateJob.INSTANCE.getInstallOpened()) {
            return;
        }
        UpdateJob.INSTANCE.setInstallOpened(true);
        onReady();
    }

    private final void onAction() {
        try {
            onAction$orig111();
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 updOnAction", th);
        }
    }

    private final void onAction$orig111() {
        Log.i(TAG, "update-action state=" + UpdateJob.INSTANCE.getState());
        switch (UpdateJob.INSTANCE.getState()) {
            case DOWNLOADING:
                UpdateJob.INSTANCE.cancel();
                break;
            case DOWNLOAD_FAILED:
            case METERED:
            case OFFLINE:
            case AVAILABLE:
                UpdateService$Companion.begin(this.activity);
                break;
            case NO_SPACE:
            case UNSUPPORTED:
                this.card.render(null);
                break;
            case INSTALL_FAILED:
                if (!UpdateJob.INSTANCE.updateFile("update.apk").isFile()) {
                    UpdateService$Companion.begin(this.activity);
                } else {
                    install();
                }
                break;
            case READY:
                install();
                break;
            case PERMISSION_DENIED:
                openPermissionScreen();
                break;
            default:
                break;
        }
    }

    public final void onResume() {
        try {
            onResume$orig111();
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 updOnResume", th);
        }
    }

    public final void onResume$orig111() {
        UpdateJob.INSTANCE.bind(this.activity);
        attach("onResume");
        UpdateRelease release = UpdateJob.INSTANCE.getRelease();
        if (release != null
                && UpdateJob.INSTANCE.getState()
                    == UpdateCardState.PERMISSION_DENIED) {
            boolean canInstall = UpdateJob.INSTANCE.canInstall(this.activity);
            Log.i(TAG, "update-permission-return allowed=" + canInstall
                + " running=" + UpdateJob.INSTANCE.isRunning());
            if (canInstall) {
                File verifiedApk =
                    UpdateJob.INSTANCE.verifiedApk(this.activity, release);
                if (verifiedApk != null) {
                    Log.i(TAG, "update-card-shown state=READY bytes="
                        + verifiedApk.length()
                        + " reason=already-downloaded sha=match");
                    UpdateJob.publish$default(UpdateJob.INSTANCE,
                        UpdateCardState.READY, null, 2, null);
                } else if (UpdateJob.INSTANCE.isRunning()) {
                    Log.i(TAG, "update-download-start reason=already-running");
                } else {
                    Log.i(TAG, "update-download-start reason=permission-granted");
                    UpdateService$Companion.begin(this.activity);
                }
            }
        }
    }

    private final void onReady() {
        try {
            onReady$orig111();
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 updOnReady", th);
        }
    }

    private final void onReady$orig111() {
        if (!UpdateJob.INSTANCE.updateFile("update.apk").isFile()) {
            Log.i(TAG, "update-install-auto skip reason=no-file");
            return;
        }
        if (!UpdateJob.INSTANCE.canInstall(this.activity)) {
            Log.i(TAG, "update-install-auto skip reason=permission-missing");
            UpdateJob.publish$default(UpdateJob.INSTANCE,
                UpdateCardState.PERMISSION_DENIED, null, 2, null);
            notifyReady(true);
        } else if (((Boolean) this.isForeground.invoke()).booleanValue()) {
            Log.i(TAG, "update-install-auto open reason=foreground");
            install();
        } else {
            Log.i(TAG, "update-install-auto skip reason=background");
            notifyReady(false);
        }
    }

    private final void notifyReady(boolean permissionMissing) {
        Object systemService = this.activity.getSystemService("notification");
        NotificationManager notificationManager =
            systemService instanceof NotificationManager
                ? (NotificationManager) systemService : null;
        if (notificationManager == null) {
            Log.i(TAG, "update-install-notification skip reason=no-manager");
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID, "تحديث التطبيق", 4);
            channel.setDescription("بيقول لما التحديث يبقى جاهز للتثبيت");
            notificationManager.createNotificationChannel(channel);
        }
        if (!NotificationManagerCompat.from(this.activity)
                .areNotificationsEnabled()) {
            Log.i(TAG, "update-install-notification skip reason=notifications-off");
            return;
        }
        Intent intent = new Intent(this.activity, MainActivity.class)
            .putExtra(EXTRA_INSTALL_READY, true).addFlags(603979776);
        Intrinsics.checkNotNullExpressionValue(intent, "addFlags(...)");
        PendingIntent pendingIntent =
            PendingIntent.getActivity(this.activity, 4711, intent, 201326592);
        String text = permissionMissing
            ? "التحديث اتنزّل. افتح التطبيق وسمح له بالتثبيت."
            : "التحديث اتنزّل واتأكد. اضغط عشان تفتح شاشة التثبيت.";
        Notification notification =
            new NotificationCompat.Builder(this.activity, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_bell)
                .setContentTitle("التحديث جاهز")
                .setContentText(text)
                .setPriority(1)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            notificationManager.notify(4711, notification);
            Log.i(TAG, "update-install-notification shown id=4711 permissionMissing="
                + permissionMissing);
        } catch (Exception e) {
            Log.i(TAG, "update-install-notification failed text="
                + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public final void installFromNotification() {
        try {
            installFromNotification$orig111();
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard111 updInstallNotif", th);
        }
    }

    public final void installFromNotification$orig111() {
        Log.i(TAG, "update-install-from-notification");
        if (UpdateJob.INSTANCE.getState() == UpdateCardState.READY) {
            install();
        } else {
            onReady();
        }
    }

    private final void install() {
        File updateFile = UpdateJob.INSTANCE.updateFile("update.apk");
        Log.i(TAG, "update-install-start file=" + updateFile.getAbsolutePath()
            + " exists=" + updateFile.isFile()
            + " bytes=" + updateFile.length());
        if (InstallSession.INSTANCE.start(this.activity, updateFile,
                new Function2() {
                    public Object invoke(Object num, Object str) {
                        int i = ((Integer) num).intValue();
                        Pair cardFor = InstallSession.INSTANCE.cardFor(i);
                        UpdateCardState component1 =
                            (UpdateCardState) cardFor.component1();
                        String component2 = (String) cardFor.component2();
                        Log.i(TAG, "update-install-card state=" + component1
                            + " detail=" + component2);
                        UpdateControllerSource.this.card.render(
                            UpdateCardText.of$default(UpdateCardText.INSTANCE,
                                component1, component2, null, null, 12, null));
                        UpdateJob.INSTANCE.publish(component1, component2);
                        return Unit.INSTANCE;
                    }
                })) {
            Log.i(TAG, "update-install-path=session");
            UpdateJob.publish$default(UpdateJob.INSTANCE,
                UpdateCardState.INSTALLING, null, 2, null);
            return;
        }
        Log.i(TAG, "update-install-path=intent reason=session-refused");
        if (!updateFile.isFile()) {
            Log.i(TAG, "update-install-refused reason=no-file path="
                + updateFile.getAbsolutePath());
            UpdateLog.INSTANCE.write(this.activity,
                "update-install-refused reason=no-file path="
                    + updateFile.getAbsolutePath());
            UpdateJob.INSTANCE.publish(UpdateCardState.INSTALL_FAILED,
                "ملف التحديث مش موجود. اضغط تحديث تاني.");
            return;
        }
        if (!UpdateJob.INSTANCE.canInstall(this.activity)) {
            Log.i(TAG, "update-install-refused reason=permission-denied sdk="
                + Build.VERSION.SDK_INT);
            UpdateJob.publish$default(UpdateJob.INSTANCE,
                UpdateCardState.PERMISSION_DENIED, null, 2, null);
            openPermissionScreen();
            return;
        }
        try {
            Activity activity = this.activity;
            Uri uriForFile = FileProvider.getUriForFile(activity,
                activity.getPackageName() + ".updates", updateFile);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile,
                "application/vnd.android.package-archive");
            intent.setClipData(ClipData.newRawUri("", uriForFile));
            intent.addFlags(1);
            Log.i(TAG, "update-install-intent uri=" + uriForFile
                + " bytes=" + updateFile.length()
                + " exists=" + updateFile.isFile()
                + " absolute=" + updateFile.getAbsolutePath());
            this.activity.startActivity(intent);
            UpdateJob.publish$default(UpdateJob.INSTANCE, UpdateCardState.READY,
                null, 2, null);
        } catch (Exception e) {
            String str = e.getClass().getSimpleName() + ": " + e.getMessage();
            this.lastInstallFailure = str;
            Log.i(TAG, "update-install-intent-failed text=" + str);
            UpdateJob.publish$default(UpdateJob.INSTANCE,
                UpdateCardState.INSTALL_FAILED, null, 2, null);
            this.card.render(UpdateCardText.of$default(UpdateCardText.INSTANCE,
                UpdateCardState.INSTALL_FAILED,
                "أندرويد مفتحش شاشة التثبيت · " + e.getClass().getSimpleName(),
                null, null, 12, null));
        }
    }

    private final void openPermissionScreen() {
        Log.i(TAG, "update-permission-settings-open");
        try {
            this.activity.startActivity(new Intent(
                "android.settings.MANAGE_UNKNOWN_APP_SOURCES",
                Uri.parse("package:" + this.activity.getPackageName())));
        } catch (Exception e) {
            Log.i(TAG, "update-permission-settings-failed text="
                + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    public final void stop() {
        Log.i(TAG, "update-stop");
        UpdateJob.INSTANCE.removeListener(this.cardListener);
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.UpdateController بنفس الترتيب
    public static dev.togo.rider.offlinemap.UpdateController$Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.UpdateController$Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
