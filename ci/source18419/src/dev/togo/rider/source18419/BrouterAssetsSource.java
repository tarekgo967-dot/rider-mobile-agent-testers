package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.routing.BrouterAssets;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/**
 * 18445: نقل وحدة BrouterAssets كاملة من smali إلى سورس Java مترجم،
 * تكافؤ حرفي: ASSETS_VERSION=1 وPROFILE_FILES وSEGMENT_DIR/
 * PROFILE_DIR/MARKER_NAME وفروع plan/ensure/isReady/isComplete/copy/
 * writeMarker وensure$default بماسكه (4 ← لامبدة فاضية).
 * BrouterAssets في smali غلاف يرث BrouterAssetsSource وبيحتفظ
 * بـINSTANCE وclinit والكونستركتور الخاص؛ Plan (غلاف سورس من قبل)
 * فضل في smali وAssetSource واجهة غلاف ترث AssetSourceSource.
 * اللامبدات الداخلية القديمة (ensure$1 وExternalSyntheticLambda0)
 * اتحذفت لأن مرجعها الوحيد كان الجسم القديم.
 * ملحوظة copy: jadx لخبط الـuse المتداخلة (closeFinally مرتين على
 * متغير الإخراج) فاتعاد بناؤها من smali فرعًا فرعًا: إدخال بره
 * وإخراج جوه وcloseFinally بنفس الترتيب والسبب.
 */
/* loaded from: classes.dex */
public class BrouterAssetsSource {
    public static final int ASSETS_VERSION = 1;
    private static final String MARKER_NAME = "assets.version";
    private static final String PROFILE_DIR = "brouter/profiles2";
    private static final String SEGMENT_DIR = "brouter/segments4";
    private static final List<String> PROFILE_FILES = CollectionsKt.listOf((Object[]) new String[]{"car-eco.brf", "lookups.dat"});

    protected BrouterAssetsSource() {
    }

    public final BrouterAssets$Plan plan(BrouterAssets.AssetSource source, File workDir) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(workDir, "workDir");
        List<String> list = source.list(SEGMENT_DIR);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringsKt.endsWith$default((String) obj, ".rd5", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        List<String> sorted = CollectionsKt.sorted(arrayList);
        if (!(!sorted.isEmpty())) {
            throw new IllegalArgumentException("no routing tiles in the APK under brouter/segments4".toString());
        }
        ArrayList arrayList2 = new ArrayList(sorted.size() + PROFILE_FILES.size());
        for (String str : sorted) {
            arrayList2.add(TuplesKt.to("brouter/segments4/" + str, new File(workDir, "segments4/" + str)));
        }
        for (String str2 : PROFILE_FILES) {
            arrayList2.add(TuplesKt.to("brouter/profiles2/" + str2, new File(workDir, "profiles2/" + str2)));
        }
        return new BrouterAssets$Plan(arrayList2, "1:" + sorted.size());
    }

        public static /* synthetic */ File ensure$default(BrouterAssets brouterAssets, BrouterAssets.AssetSource assetSource, File file, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() {
                @Override
                public Object invoke(Object num) {
                    return Unit.INSTANCE;
                }
            };
        }
        return brouterAssets.ensure(assetSource, file, function1);
    }

    public final File ensure(BrouterAssets.AssetSource source, File workDir, Function1 onProgress) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(workDir, "workDir");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        BrouterAssets$Plan plan = plan(source, workDir);
        File file = new File(workDir, MARKER_NAME);
        if (isComplete(plan, file)) {
            onProgress.invoke(100);
            return workDir;
        }
        workDir.mkdirs();
        new File(workDir, "segments4").mkdirs();
        new File(workDir, "profiles2").mkdirs();
        file.delete();
        int size = plan.getFiles().size();
        int i = 0;
        for (Object obj : plan.getFiles()) {
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            File file2 = (File) pair.component2();
            if (!file2.isFile() || file2.length() == 0) {
                copy(source, str, file2);
            }
            i++;
            onProgress.invoke(Integer.valueOf((i * 100) / size));
        }
        writeMarker(file, plan.getMarker());
        onProgress.invoke(100);
        return workDir;
    }

    public final boolean isReady(File workDir) {
        Intrinsics.checkNotNullParameter(workDir, "workDir");
        File file = new File(workDir, MARKER_NAME);
        if (!file.isFile()) {
            return false;
        }
        String obj = StringsKt.trim((CharSequence) FilesKt.readText$default(file, null, 1, null)).toString();
        File[] listFiles = new File(workDir, "segments4").listFiles(new FileFilter() { // from class: dev.togo.rider.offlinemap.routing.BrouterAssets$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                boolean isReady$lambda$2;
                isReady$lambda$2 = isReady$lambda$2(file2);
                return isReady$lambda$2;
            }
        });
        int length = listFiles != null ? listFiles.length : 0;
        if (length == 0) {
            return false;
        }
        return StringsKt.endsWith$default(obj, ":" + length, false, 2, (Object) null);
    }

        public static final boolean isReady$lambda$2(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".rd5", false, 2, (Object) null);
    }

    private final boolean isComplete(BrouterAssets$Plan plan, File marker) {
        if (!marker.isFile() || !Intrinsics.areEqual(StringsKt.trim((CharSequence) FilesKt.readText$default(marker, null, 1, null)).toString(), plan.getMarker())) {
            return false;
        }
        List files = plan.getFiles();
        if (!(files instanceof Collection) || !files.isEmpty()) {
            Iterator it = files.iterator();
            while (it.hasNext()) {
                File file = (File) ((Pair) it.next()).component2();
                if (!file.isFile() || file.length() <= 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void copy(BrouterAssets.AssetSource source, String assetName, File target) {
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(target.getParentFile(), target.getName() + ".part");
        if (file.exists()) {
            file.delete();
        }
        long j = 0;
        InputStream inputStream = source.open(assetName);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                    j += read;
                }
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw BrouterAssetsSource.<RuntimeException>sneaky(th2);
                }
            }
            CloseableKt.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw BrouterAssetsSource.<RuntimeException>sneaky(th2);
            }
        }
        CloseableKt.closeFinally(inputStream, null);
        if (j == 0) {
            file.delete();
            throw new IllegalStateException("empty router asset: " + assetName);
        }
        if (target.exists()) {
            target.delete();
        }
        if (file.renameTo(target)) {
            return;
        }
        file.delete();
        throw new IllegalStateException("cannot place router asset: " + assetName);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneaky(Throwable t) throws T {
        throw (T) t;
    }

    private final void writeMarker(File marker, String value) {
        File file = new File(marker.getParentFile(), marker.getName() + ".part");
        FilesKt.writeText$default(file, value, null, 2, null);
        if (marker.exists()) {
            marker.delete();
        }
        if (file.renameTo(marker)) {
            return;
        }
        file.delete();
        throw new IllegalStateException("cannot write router marker");
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.routing.BrouterAssets بنفس الترتيب
    public static dev.togo.rider.offlinemap.routing.BrouterAssets clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.routing.BrouterAssets();
    }
}
