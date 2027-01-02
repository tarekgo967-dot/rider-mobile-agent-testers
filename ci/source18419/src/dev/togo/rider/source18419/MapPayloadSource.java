package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.MapPayload;
import dev.togo.rider.offlinemap.PartPlan;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18442: نقل وحدة MapPayload (object) كاملة من smali إلى سورس Java
 * مترجم، تكافؤ سطر بسطر: نفس ثوابت أسماء الخريطة ونفس parse
 * بمفاتيح parts/name/size/sha256/version/partsBase ونفس valid
 * (PMTiles ونسخة 3 وحد 127) ونفس installedVersion/markerText/
 * needsDownload/needsRefresh/sourceLine بنفس النصوص.
 * MapPayload في smali غلاف يرث MapPayloadSource وبيحتفظ بـINSTANCE
 * وclinit والكونستركتور الخاص. محرك/بلاطات/ستايل الخريطة لم تُلمس.
 */
public class MapPayloadSource {
    public static final String ARCHIVE_NAME = "egypt.pmtiles";
    public static final String MANIFEST_NAME = "map.json";
    public static final String MARKER_NAME = "egypt.pmtiles.ok";

    protected MapPayloadSource() {
    }

    public final boolean needsDownload(boolean archiveValid) {
        return !archiveValid;
    }

    public final MapPayload$Manifest parse(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            JSONObject root = new JSONObject(json);
            JSONArray partsArray = root.optJSONArray("parts");
            ArrayList parts = new ArrayList();
            int count = partsArray != null ? partsArray.length() : 0;
            for (int i = 0; i < count; i++) {
                JSONObject partObject = partsArray != null
                    ? partsArray.optJSONObject(i) : null;
                if (partObject == null) continue;
                Intrinsics.checkNotNull(partObject);
                String name = partObject.optString("name", "");
                Intrinsics.checkNotNull(name);
                if (name.trim().isEmpty()) continue;
                long size = partObject.optLong("size", 0L);
                String sha256 = partObject.optString("sha256", "");
                Intrinsics.checkNotNullExpressionValue(sha256, "optString(...)");
                parts.add(new PartPlan$Part(name, size, sha256));
            }
            String version = root.optString("version", "");
            Intrinsics.checkNotNullExpressionValue(version, "optString(...)");
            long size = root.optLong("size", 0L);
            String sha256 = root.optString("sha256", "");
            Intrinsics.checkNotNullExpressionValue(sha256, "optString(...)");
            String partsBase = root.optString("partsBase", "");
            Intrinsics.checkNotNullExpressionValue(partsBase, "optString(...)");
            MapPayload$Manifest manifest = new MapPayload$Manifest(version,
                size, sha256, partsBase, parts);
            if (manifest.getVersion().trim().isEmpty()
                    || manifest.getSize() <= 0
                    || manifest.getSha256().trim().isEmpty()
                    || !manifest.getChunked()) {
                return null;
            }
            for (Object item : manifest.getParts()) {
                PartPlan$Part part = (PartPlan$Part) item;
                if (part.getSize() <= 0 || part.getSha256().trim().isEmpty()) {
                    return null;
                }
            }
            return manifest;
        } catch (Exception e) {
            return null;
        }
    }

    public final boolean valid(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.isFile() || file.length() < 127) return false;
        RandomAccessFile input = null;
        try {
            input = new RandomAccessFile(file, "r");
            byte[] header = new byte[8];
            input.readFully(header);
            String magic = new String(header, 0, 7, Charset.forName("UTF-8"));
            return Intrinsics.areEqual(magic, "PMTiles") && header[7] == 3;
        } catch (Exception e) {
            return false;
        } finally {
            if (input != null) {
                try { input.close(); } catch (Exception ignored) { }
            }
        }
    }

    public final String installedVersion(File marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (!marker.isFile()) return "";
        try {
            String text = new String(Files.readAllBytes(marker.toPath()),
                Charset.forName("UTF-8")).trim();
            String first = text.split(" ", -1)[0];
            return first == null ? "" : first;
        } catch (Exception e) {
            return "";
        }
    }

    public final String markerText(MapPayload$Manifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        return manifest.getVersion() + " " + manifest.getSize() + " "
            + manifest.getSha256();
    }

    public final boolean needsRefresh(boolean archiveValid,
            String installedVersion, MapPayload$Manifest remote) {
        Intrinsics.checkNotNullParameter(installedVersion, "installedVersion");
        return archiveValid && remote != null && installedVersion.length() > 0
            && !Intrinsics.areEqual(installedVersion, remote.getVersion());
    }

    public final String sourceLine(boolean fromFile, long bytes, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String from = fromFile ? "files" : "assets";
        String shown = version.trim().isEmpty() ? "-" : version;
        return "map-source from=" + from + " bytes=" + bytes
            + " version=" + shown;
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapPayload بنفس الترتيب
    public static dev.togo.rider.offlinemap.MapPayload clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.MapPayload();
    }
}
