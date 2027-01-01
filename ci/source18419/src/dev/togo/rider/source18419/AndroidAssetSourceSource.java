package dev.togo.rider.source18419;

import android.content.Context;
import dev.togo.rider.offlinemap.routing.BrouterAssets;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18445: نقل وحدة AndroidAssetSource كاملة من smali إلى سورس Java
 * مترجم، تكافؤ حرفي: نفس حقل context وفرع list (null ← قائمة فاضية)
 * وopen بفحصه. الغلاف في smali يرث AndroidAssetSourceSource
 * وبيحتفظ بالكونستركتور بنفس التوقيع.
 */
/* loaded from: classes.dex */
public class AndroidAssetSourceSource implements BrouterAssets.AssetSource {
    private final Context context;

    protected AndroidAssetSourceSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override
    public List list(String directory) {
        List list;
        Intrinsics.checkNotNullParameter(directory, "directory");
        String[] list2;
        try {
            list2 = this.context.getAssets().list(directory);
        } catch (IOException e) {
            throw AndroidAssetSourceSource.<RuntimeException>sneaky(e);
        }
        return (list2 == null || (list = ArraysKt.toList(list2)) == null) ? CollectionsKt.emptyList() : list;
    }

    @Override
    public InputStream open(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InputStream open;
        try {
            open = this.context.getAssets().open(name);
        } catch (IOException e) {
            throw AndroidAssetSourceSource.<RuntimeException>sneaky(e);
        }
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        return open;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneaky(Throwable t) throws T {
        throw (T) t;
    }
}
