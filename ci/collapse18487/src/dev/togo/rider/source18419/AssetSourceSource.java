package dev.togo.rider.source18419;

import java.io.InputStream;
import java.util.List;

/**
 * 18445: نقل واجهة BrouterAssets$AssetSource من smali إلى سورس Java
 * مترجم بنفس التوقيعين list/open؛ الواجهة في smali غلاف يرثها.
 */
public interface AssetSourceSource {
    List list(String directory);

    InputStream open(String name);
}
