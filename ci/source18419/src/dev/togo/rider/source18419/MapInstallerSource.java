package dev.togo.rider.source18419;

import android.content.Context;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapDownload;
import dev.togo.rider.offlinemap.MapInstaller;
import dev.togo.rider.offlinemap.MapPayload;
import dev.togo.rider.offlinemap.UpdateController;
import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * 18453: نقل MapInstaller كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree152). تكافؤ حرفي: نفس
 * المجلدات والملفات والمهلات واللوجات والمحاولتين وحراسة
 * async-guard112 في refresh وrefresh$orig112 وrefresh$default
 * بنفس التوقيعات؛ اللامبدات المجهولة بنفس السلوك. صادر غير
 * منقول بتوقيعات حرفية: MapDownload وMapPayload وUpdateController
 * وMainActivity.TAG.
 */
public class MapInstallerSource {
    // Companion الخاصة (package-private) وحقلها وclinit في الغلاف
    // smali بنفس التوقيع، لأن السورس في باكدج أخرى لا يصلها.
    public static final long MEGABYTE = 1048576L;
    private final Context app;
    private final File archive;
    private final OkHttpClient client;
    private final File dir;
    private final File marker;
    private final File partsDir;

    public MapInstallerSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.app = applicationContext;
        File file = new File(applicationContext.getFilesDir(), "map");
        this.dir = file;
        this.partsDir = new File(file, "parts");
        this.marker = new File(file, "egypt.pmtiles.ok");
        this.client = new OkHttpClient.Builder()
                .connectTimeout(10L, TimeUnit.SECONDS)
                .readTimeout(20L, TimeUnit.SECONDS)
                .writeTimeout(20L, TimeUnit.SECONDS)
                .callTimeout(20L, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true).build();
        this.archive = new File(file, "egypt.pmtiles");
    }

    public final File getArchive() {
        return this.archive;
    }

    public final boolean ready() {
        return MapPayload.INSTANCE.valid(this.archive);
    }

    public final String installedVersion() {
        return MapPayload.INSTANCE.installedVersion(this.marker);
    }

    public final String manifestUrl() {
        return StringsKt.substringBeforeLast$default(
                UpdateController.Companion.getCHANNEL(), '/',
                (String) null, 2, (Object) null) + "/map.json";
    }

    public final MapPayload.Manifest fetchManifest() {
        String manifestUrl = manifestUrl();
        int i = 0;
        while (i < 2) {
            i++;
            Log.i("RiderMap", "map-manifest start url=" + manifestUrl
                    + " attempt=" + i);
            MapPayload.Manifest fetchManifestOnce =
                    fetchManifestOnce(manifestUrl);
            if (fetchManifestOnce != null) {
                return fetchManifestOnce;
            }
            Log.w("RiderMap", "map-manifest retry attempt=" + i);
        }
        return null;
    }

    private final MapPayload.Manifest fetchManifestOnce(String url) {
        try {
            Response execute = this.client.newCall(
                    new Request.Builder().url(url).build()).execute();
            try {
                Log.i("RiderMap", "map-manifest code=" + execute.code()
                        + " url=" + url);
                if (!execute.isSuccessful()) {
                    return null;
                }
                ResponseBody body = execute.body();
                String string = body != null ? body.string() : null;
                if (string == null) {
                    string = "";
                }
                MapPayload.Manifest parse =
                        MapPayload.INSTANCE.parse(string);
                int i = 0;
                boolean z = parse != null;
                String str = (parse == null || parse.getVersion() == null)
                        ? "-" : parse.getVersion();
                List parts;
                if (parse != null && (parts = parse.getParts()) != null) {
                    i = parts.size();
                }
                Log.i("RiderMap", "map-manifest parsed=" + z + " version="
                        + str + " parts=" + i + " bytes="
                        + (parse != null ? parse.getSize() : 0L));
                return parse;
            } finally {
                CloseableKt.closeFinally(execute, null);
            }
        } catch (Exception e) {
            Log.w("RiderMap", "map-manifest-failed "
                    + e.getClass().getSimpleName() + ": " + e.getMessage());
            return null;
        }
    }

    public final boolean ensure(final Function2 onProgress) {
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        if (ready()) {
            Log.i("RiderMap", MapPayload.INSTANCE.sourceLine(true,
                    this.archive.length(), installedVersion()));
            onProgress.invoke(Integer.valueOf(100),
                    Long.valueOf(this.archive.length() / MEGABYTE));
            return true;
        }
        final MapPayload.Manifest fetchManifest = fetchManifest();
        if (fetchManifest == null) {
            Log.w("RiderMap", "map-ensure-failed reason=no-manifest");
            return false;
        }
        MapDownload.Result download = MapDownload.INSTANCE.download(
                fetchManifest.getPartsBase(), fetchManifest.getParts(),
                fetchManifest.getSize(), fetchManifest.getSha256(),
                this.partsDir, this.archive, this.client,
                new Function3() {
                    @Override public Object invoke(Object a, Object b,
                            Object c) {
                        onProgress.invoke((Integer) c, Long.valueOf(
                                fetchManifest.getSize() / MEGABYTE));
                        return Unit.INSTANCE;
                    }
                }, new Function1() {
                    @Override public Object invoke(Object it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Log.i("RiderMap", (String) it);
                        return Unit.INSTANCE;
                    }
                });
        if (!download.getOk()) {
            boolean ready = ready();
            Log.w("RiderMap", "map-ensure-failed reason="
                    + download.getReason() + " parts="
                    + download.getFetchedParts() + "/"
                    + fetchManifest.getParts().size()
                    + " disk-ready=" + ready);
            if (!ready) {
                return false;
            }
            Log.i("RiderMap", "map-ensure-shared state=ready-after-failed-run bytes="
                    + this.archive.length());
            onProgress.invoke(Integer.valueOf(100),
                    Long.valueOf(this.archive.length() / MEGABYTE));
            return true;
        }
        writeMarker(fetchManifest);
        Log.i("RiderMap", "map-ensure-ok bytes=" + download.getBytes()
                + " sha=" + StringsKt.take(download.getSha256(), 12)
                + " fetched=" + download.getFetchedParts()
                + " kept=" + download.getKeptParts()
                + " rounds=" + download.getRounds()
                + " version=" + fetchManifest.getVersion());
        onProgress.invoke(Integer.valueOf(100),
                Long.valueOf(fetchManifest.getSize() / MEGABYTE));
        return true;
    }

    public final void refresh(Function1 onDone) {
        try {
            refresh$orig112(onDone);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 mapRefresh", th);
        }
    }

    public static void refresh$default(MapInstaller self,
            Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() {
                @Override public Object invoke(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Unit.INSTANCE;
                }
            };
        }
        self.refresh(function1);
    }

    public final void refresh$orig112(Function1 onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (ready()) {
            String installedVersion = installedVersion();
            MapPayload.Manifest fetchManifest = fetchManifest();
            if (fetchManifest == null) {
                return;
            }
            if (!MapPayload.INSTANCE.needsRefresh(true, installedVersion,
                    fetchManifest)) {
                Log.i("RiderMap", "map-refresh-skip installed="
                        + installedVersion + " remote="
                        + fetchManifest.getVersion());
                return;
            }
            Log.i("RiderMap", "map-refresh-start installed="
                    + installedVersion + " remote="
                    + fetchManifest.getVersion() + " bytes="
                    + fetchManifest.getSize());
            MapDownload.Result download = MapDownload.download$default(
                    MapDownload.INSTANCE, fetchManifest.getPartsBase(),
                    fetchManifest.getParts(), fetchManifest.getSize(),
                    fetchManifest.getSha256(), this.partsDir, this.archive,
                    this.client, null, new Function1() {
                        @Override public Object invoke(Object it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            Log.i("RiderMap", (String) it);
                            return Unit.INSTANCE;
                        }
                    }, 128, null);
            if (download.getOk()) {
                writeMarker(fetchManifest);
                Log.i("RiderMap", "map-refresh-ok version="
                        + fetchManifest.getVersion() + " bytes="
                        + download.getBytes()
                        + " note=applies-on-next-launch");
                onDone.invoke(fetchManifest.getVersion());
                return;
            }
            Log.w("RiderMap", "map-refresh-failed reason="
                    + download.getReason() + " kept=" + installedVersion);
            onDone.invoke("");
        }
    }

    private final void writeMarker(MapPayload.Manifest manifest) {
        try {
            File file = new File(this.dir, "egypt.pmtiles.ok.part");
            FilesKt.writeText$default(file,
                    MapPayload.INSTANCE.markerText(manifest), null, 2, null);
            if (this.marker.exists()) {
                this.marker.delete();
            }
            if (file.renameTo(this.marker)) {
                return;
            }
            file.delete();
            Log.w("RiderMap", "map-marker-failed");
        } catch (Exception e) {
            Log.w("RiderMap", "map-marker-failed "
                    + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // 18483: إنشاء Companion منقول من clinit dev.togo.rider.offlinemap.MapInstaller بنفس الترتيب
    public static dev.togo.rider.offlinemap.MapInstaller.Companion clinit18483Companion() {
        return new dev.togo.rider.offlinemap.MapInstaller.Companion((kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
