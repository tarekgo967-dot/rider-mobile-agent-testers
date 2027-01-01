package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: الغلاف الحقيقي يرث LocalTileArchiveSource (18452).
 * الكونستركتور بلا وسيط stub فقط لاختبار 18451 (أرشيف PMTiles
 * مصغر مؤقت) وليس في الغلاف الحقيقي. */
public final class LocalTileArchive
        extends dev.togo.rider.source18419.LocalTileArchiveSource {
    public LocalTileArchive(android.content.res.AssetManager assets)
            throws java.io.IOException { super(assets); }
    public LocalTileArchive(java.io.File file) throws java.io.IOException { super(file); }
    public LocalTileArchive() throws java.io.IOException { this(minimalArchive()); }
    LocalTileArchive(Opened opened, kotlin.jvm.functions.Function0 opener)
            throws java.io.IOException {
        super(opened, opener);
    }
    public LocalTileArchive(Opened opened, kotlin.jvm.functions.Function0 opener,
            int mask, kotlin.jvm.internal.DefaultConstructorMarker marker)
            throws java.io.IOException {
        super(opened, opener, mask, marker);
    }
    private static java.io.File minimalArchive() {
        try {
            java.io.ByteArrayOutputStream dir = new java.io.ByteArrayOutputStream();
            java.util.zip.GZIPOutputStream gzip = new java.util.zip.GZIPOutputStream(dir);
            gzip.write(new byte[]{1, 0, 1, 1, 1});
            gzip.close();
            byte[] directory = dir.toByteArray();
            byte[] header = new byte[127];
            System.arraycopy("PMTiles".getBytes("UTF-8"), 0, header, 0, 7);
            header[7] = 3;
            java.nio.ByteBuffer buffer = java.nio.ByteBuffer.wrap(header)
                    .order(java.nio.ByteOrder.LITTLE_ENDIAN);
            buffer.putLong(8, 127L);
            buffer.putLong(16, directory.length);
            buffer.putLong(40, 127L + directory.length);
            buffer.putLong(48, 1L);
            buffer.putLong(56, 127L + directory.length);
            buffer.putLong(64, 1L);
            header[97] = 2; header[98] = 2; header[99] = 1;
            java.io.File file = java.io.File.createTempFile("stub-archive", ".pmtiles");
            java.io.FileOutputStream out = new java.io.FileOutputStream(file);
            out.write(header); out.write(directory); out.write(0); out.close();
            return file;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static final class Companion
            extends dev.togo.rider.source18419.LocalTileArchiveCompanionSource {
        private Companion() { super(); }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker marker) { super(); }
        public static final Opened access$openAsset(Companion companion,
                android.content.res.AssetManager assets) throws java.io.IOException {
            return (Opened) companion.openAsset(assets);
        }
    }
    public static final class Opened
            extends dev.togo.rider.source18419.LocalTileArchiveOpenedSource {
        public Opened(java.nio.channels.FileChannel channel, long dataStart,
                long archiveLength, java.io.Closeable holder) {
            super(channel, dataStart, archiveLength, holder);
        }
    }
    public static final class Entry
            extends dev.togo.rider.source18419.LocalTileArchiveEntrySource {
        public Entry(long id, long run, int length, long offset) {
            super(id, run, length, offset);
        }
    }
    public static final class Tile extends dev.togo.rider.source18419.LocalTileSource {
        public Tile(long offset, byte[] data) { super(offset, data); }
    }
}
