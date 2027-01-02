package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MapPayload {

    public static final String ARCHIVE_NAME = "egypt.pmtiles";
    public static final String MANIFEST_NAME = "map.json";
    public static final String MARKER_NAME = "egypt.pmtiles.ok";

    public MapPayload() {
    }

    public final boolean needsDownload(boolean archiveValid) {
        return !archiveValid;
    }

    public final MapPayload.Manifest parse(String json) {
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
                parts.add(new PartPlan.Part(name, size, sha256));
            }
            String version = root.optString("version", "");
            Intrinsics.checkNotNullExpressionValue(version, "optString(...)");
            long size = root.optLong("size", 0L);
            String sha256 = root.optString("sha256", "");
            Intrinsics.checkNotNullExpressionValue(sha256, "optString(...)");
            String partsBase = root.optString("partsBase", "");
            Intrinsics.checkNotNullExpressionValue(partsBase, "optString(...)");
            MapPayload.Manifest manifest = new MapPayload.Manifest(version,
                size, sha256, partsBase, parts);
            if (manifest.getVersion().trim().isEmpty()
                    || manifest.getSize() <= 0
                    || manifest.getSha256().trim().isEmpty()
                    || !manifest.getChunked()) {
                return null;
            }
            for (Object item : manifest.getParts()) {
                PartPlan.Part part = (PartPlan.Part) item;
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

    public final String markerText(MapPayload.Manifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        return manifest.getVersion() + " " + manifest.getSize() + " "
            + manifest.getSha256();
    }

    public final boolean needsRefresh(boolean archiveValid,
            String installedVersion, MapPayload.Manifest remote) {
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
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MapPayload INSTANCE = new dev.togo.rider.offlinemap.MapPayload();
    public static final class Manifest {

        protected final String version;
        protected final long size;
        protected final String sha256;
        protected final String partsBase;
        protected final List parts;

        public Manifest(String version, long size, String sha256, String partsBase, List parts) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(partsBase, "partsBase");
            Intrinsics.checkNotNullParameter(parts, "parts");
            this.version = version;
            this.size = size;
            this.sha256 = sha256;
            this.partsBase = partsBase;
            this.parts = parts;
        }

        public final String getVersion() { return version; }
        public final String component1() { return version; }
        public final long getSize() { return size; }
        public final long component2() { return size; }
        public final String getSha256() { return sha256; }
        public final String component3() { return sha256; }
        public final String getPartsBase() { return partsBase; }
        public final String component4() { return partsBase; }
        public final List getParts() { return parts; }
        public final List component5() { return parts; }

        public final boolean getChunked() {
            return !kotlin.text.StringsKt.isBlank(partsBase)
                && !parts.isEmpty();
        }

        public final MapPayload.Manifest copy(String version, long size, String sha256, String partsBase, List parts) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(partsBase, "partsBase");
            Intrinsics.checkNotNullParameter(parts, "parts");
            return new MapPayload.Manifest(version, size, sha256, partsBase, parts);
        }

        public static MapPayload.Manifest copy$default(MapPayload.Manifest self, String version, long size, String sha256, String partsBase, List parts,
                int mask, Object marker) {
            if ((mask & 1) != 0) version = self.version;
            if ((mask & 2) != 0) size = self.size;
            if ((mask & 4) != 0) sha256 = self.sha256;
            if ((mask & 8) != 0) partsBase = self.partsBase;
            if ((mask & 16) != 0) parts = self.parts;
            return self.copy(version, size, sha256, partsBase, parts);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof MapPayload.Manifest)) return false;
            MapPayload.Manifest o = (MapPayload.Manifest) other;
            if (!Intrinsics.areEqual(version, o.version)) return false;
            if (size != o.size) return false;
            if (!Intrinsics.areEqual(sha256, o.sha256)) return false;
            if (!Intrinsics.areEqual(partsBase, o.partsBase)) return false;
            if (!Intrinsics.areEqual(parts, o.parts)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = version.hashCode();
            result = result * 31 + Long.hashCode(size);
            result = result * 31 + sha256.hashCode();
            result = result * 31 + partsBase.hashCode();
            result = result * 31 + parts.hashCode();
            return result;
        }

        @Override public String toString() {
            return "Manifest(version=" + version
                + ", size=" + size
                + ", sha256=" + sha256
                + ", partsBase=" + partsBase
                + ", parts=" + parts
                + ")";
        }
    }
}
