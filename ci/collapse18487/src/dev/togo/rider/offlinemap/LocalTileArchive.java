package dev.togo.rider.offlinemap;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import dev.togo.rider.source18419.*;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class LocalTileArchive implements Closeable {

    private static final String ARCHIVE = "egypt.pmtiles";
    public static final LocalTileArchive.Companion Companion =
            new LocalTileArchive.Companion(null);

    private final long archiveLength;
    private volatile FileChannel channel;
    private final long dataLimit;
    private final long dataOffset;
    private final long dataStart;
    private final ConcurrentHashMap directories;
    private final ByteBuffer header;
    private volatile Closeable holder;
    private final long leafLimit;
    private final long leafOffset;
    private final Function0 opener;
    private final List root;

    public LocalTileArchive(final AssetManager assets) throws IOException {
        this(openChecked(assets), new Function0() {
            public Object invoke() {
                try {
                    return LocalTileArchive.Companion.openAsset(assets);
                } catch (IOException e) {
                    throw sneaky(e);
                }
            }
        });
    }

    private static dev.togo.rider.offlinemap.LocalTileArchive.Opened openChecked(AssetManager assets) throws IOException {
        Intrinsics.checkNotNullParameter(assets, "assets");
        return Companion.openAsset(assets);
    }

    public LocalTileArchive(final File file) throws IOException {
        this(openFileChecked(file), new Function0() {
            public Object invoke() {
                try {
                    return openFile(file);
                } catch (IOException e) {
                    throw sneaky(e);
                }
            }
        });
    }

    private static dev.togo.rider.offlinemap.LocalTileArchive.Opened openFileChecked(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        return openFile(file);
    }

    private static dev.togo.rider.offlinemap.LocalTileArchive.Opened openFile(File file) throws IOException {
        FileChannel channel = new FileInputStream(file).getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        return new dev.togo.rider.offlinemap.LocalTileArchive.Opened(channel, 0L, file.length(), null);
    }

    private LocalTileArchive(dev.togo.rider.offlinemap.LocalTileArchive.Opened opened,
            Function0 opener) throws IOException {
        this.opener = opener;
        this.channel = opened.getChannel();
        this.dataStart = opened.getDataStart();
        this.archiveLength = opened.getArchiveLength();
        this.holder = opened.getHolder();
        ByteBuffer order = ByteBuffer.wrap(read(0L, 127)).order(ByteOrder.LITTLE_ENDIAN);
        this.header = order;
        this.leafOffset = order.getLong(40);
        this.dataOffset = order.getLong(56);
        this.leafLimit = order.getLong(48);
        this.dataLimit = order.getLong(64);
        this.directories = new ConcurrentHashMap(64);
        byte[] array = order.array();
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        if (!Intrinsics.areEqual(StringsKt.decodeToString(
                ArraysKt.copyOfRange(array, 0, 7)), "PMTiles")
                || order.get(7) != 3 || order.get(97) != 2
                || order.get(98) != 2 || order.get(99) != 1) {
            throw new IOException("Expected PMTiles v3, gzip directories and gzip MVT");
        }
        this.root = directory(order.getLong(8), bounded(order.getLong(16)));
    }

    LocalTileArchive(dev.togo.rider.offlinemap.LocalTileArchive.Opened opened,
            Function0 opener, int mask, DefaultConstructorMarker marker)
            throws IOException {
        this(opened, (mask & 2) != 0 ? null : opener);
    }

    public final double[] getBounds() {
        return new double[]{this.header.getInt(102) / 1.0E7d,
                this.header.getInt(106) / 1.0E7d,
                this.header.getInt(110) / 1.0E7d,
                this.header.getInt(114) / 1.0E7d};
    }

    public final LocalTileArchive.Tile tile(int z, int x, int y) {
        try {
            return tileOnce(z, x, y);
        } catch (IOException unused) {
            if (recover()) {
                try {
                    return tileOnce(z, x, y);
                } catch (IOException e) {
                    throw sneaky(e);
                }
            }
            return null;
        }
    }

    private final LocalTileArchive.Tile tileOnce(int z, int x, int y) throws IOException {
        long tileId = Companion.tileId$app_release(z, x, y);
        Ref.ObjectRef ref = new Ref.ObjectRef();
        ref.element = this.root;
        for (int i = 0; i < 5; i++) {
            dev.togo.rider.offlinemap.LocalTileArchive.Entry entry =
                    floor((List) ref.element, tileId);
            if (entry == null) {
                return null;
            }
            if (entry.getRun() > 0) {
                if (tileId - entry.getId() >= entry.getRun()) {
                    return null;
                }
                if (entry.getOffset() < 0
                        || entry.getOffset() + entry.getLength() > this.dataLimit) {
                    throw new IOException("Tile bytes outside archive");
                }
                long offset = this.dataOffset + entry.getOffset();
                return new LocalTileArchive.Tile(offset, read(offset, entry.getLength()));
            }
            if (entry.getOffset() < 0
                    || entry.getOffset() + entry.getLength() > this.leafLimit) {
                throw new IOException("Leaf outside archive");
            }
            long offset = this.leafOffset + entry.getOffset();
            List dir = (List) this.directories.get(Long.valueOf(offset));
            if (dir == null) {
                dir = directory(offset, entry.getLength());
                if (this.directories.size() > 256) {
                    this.directories.clear();
                }
                this.directories.put(Long.valueOf(offset), dir);
            }
            ref.element = dir;
        }
        throw new IOException("PMTiles directory too deep");
    }

    private final dev.togo.rider.offlinemap.LocalTileArchive.Entry floor(List a, long id) {
        int size = a.size();
        int i = 0;
        while (i < size) {
            int mid = (i + size) >>> 1;
            if (((dev.togo.rider.offlinemap.LocalTileArchive.Entry) a.get(mid)).getId() <= id) {
                i = mid + 1;
            } else {
                size = mid;
            }
        }
        if (i == 0) {
            return null;
        }
        return (dev.togo.rider.offlinemap.LocalTileArchive.Entry) a.get(i - 1);
    }

    private final int bounded(long n) throws IOException {
        if (1 > n || n >= 8388609) {
            throw new IOException("Invalid PMTiles read length");
        }
        return (int) n;
    }

    private final List directory(long offset, int length) throws IOException {
        GZIPInputStream gzip = new GZIPInputStream(
                new ByteArrayInputStream(read(offset, length)));
        byte[] bytes;
        try {
            bytes = ByteStreamsKt.readBytes(gzip);
        } catch (Throwable th) {
            CloseableKt.closeFinally(gzip, th);
            throw sneaky(th);
        }
        CloseableKt.closeFinally(gzip, null);
        Ref.IntRef pos = new Ref.IntRef();
        int count = bounded(directory$v(pos, bytes));
        if (count > bytes.length / 4) {
            throw new IOException("Invalid PMTiles directory size");
        }
        long[] ids = new long[count];
        long id = 0;
        for (int i = 0; i < count; i++) {
            id += directory$v(pos, bytes);
            ids[i] = id;
        }
        long[] runs = new long[count];
        for (int i = 0; i < count; i++) {
            runs[i] = directory$v(pos, bytes);
        }
        int[] lengths = new int[count];
        for (int i = 0; i < count; i++) {
            lengths[i] = bounded(directory$v(pos, bytes));
        }
        ArrayList entries = new ArrayList(count);
        long entryOffset = 0;
        for (int i = 0; i < count; i++) {
            long v = directory$v(pos, bytes);
            entryOffset = (v != 0 || i <= 0) ? v - 1 : entryOffset + lengths[i - 1];
            if (entryOffset < 0) {
                throw new IOException("Invalid PMTiles offset");
            }
            entries.add(new dev.togo.rider.offlinemap.LocalTileArchive.Entry(ids[i], runs[i], lengths[i], entryOffset));
        }
        return entries;
    }

    private static <T extends Throwable> RuntimeException sneaky(Throwable th) throws T {
        throw (T) th;
    }

    private static final long directory$v(Ref.IntRef pos, byte[] bytes) throws IOException {
        long result = 0;
        for (int shift = 0; pos.element < bytes.length && shift < 63; shift += 7) {
            int i = pos.element;
            pos.element = i + 1;
            result |= ((long) (bytes[i] & 0x7f)) << shift;
            if ((bytes[i] & 0x80) == 0) {
                return result;
            }
        }
        throw new IOException("Invalid PMTiles varint");
    }

    private final byte[] read(long offset, int length) throws IOException {
        if (offset < 0) {
            throw new IOException("Invalid PMTiles read offset");
        }
        long len = length;
        bounded(len);
        if (len + offset > this.archiveLength) {
            throw new IOException("PMTiles read exceeds packaged archive");
        }
        byte[] data = new byte[length];
        ByteBuffer buffer = ByteBuffer.wrap(data);
        long position = this.dataStart + offset;
        while (buffer.hasRemaining()) {
            int read = this.channel.read(buffer, position);
            if (read <= 0) {
                throw new IOException("PMTiles read was truncated");
            }
            position += read;
        }
        return data;
    }

    public final synchronized boolean recover() {
        Function0 opener = this.opener;
        if (opener == null) {
            return false;
        }
        try {
            dev.togo.rider.offlinemap.LocalTileArchive.Opened opened =
                    (dev.togo.rider.offlinemap.LocalTileArchive.Opened) opener.invoke();
            FileChannel oldChannel = this.channel;
            Closeable oldHolder = this.holder;
            this.channel = opened.getChannel();
            this.holder = opened.getHolder();
            this.directories.clear();
            try {
                oldChannel.close();
            } catch (IOException unused) {
            }
            if (oldHolder != null) {
                try {
                    oldHolder.close();
                } catch (IOException unused) {
                }
            }
            Log.i("LocalTileArchive", "archive-recovered");
            return true;
        } catch (Throwable th) {
            Log.w("LocalTileArchive",
                    "archive-recover-failed " + th.getClass().getSimpleName());
            return false;
        }
    }

    public void close() {
        try {
            this.channel.close();
        } catch (IOException unused) {
        }
        try {
            Closeable holder = this.holder;
            if (holder != null) {
                holder.close();
            }
        } catch (IOException unused) {
        }
    }
    public final class Companion {

        private Companion() { }

        public final dev.togo.rider.offlinemap.LocalTileArchive.Opened openAsset(AssetManager assets)
                throws java.io.IOException {
            AssetFileDescriptor openFd = assets.openFd("egypt.pmtiles");
            Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
            FileChannel channel = new FileInputStream(openFd.getFileDescriptor()).getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
            return new dev.togo.rider.offlinemap.LocalTileArchive.Opened(channel, openFd.getStartOffset(),
                    openFd.getLength(), openFd);
        }

        public final long tileId$app_release(int z, int x, int y) {
            int n = 1 << z;
            long d = 0;
            for (int s = n >> 1; s > 0; s >>= 1) {
                int rx = (x & s) != 0 ? 1 : 0;
                int ry = (y & s) != 0 ? 1 : 0;
                long sl = s;
                d += sl * sl * ((rx * 3) ^ ry);
                if (ry == 0) {
                    if (rx == 1) {
                        x = n - 1 - x;
                        y = n - 1 - y;
                    }
                    int t = x;
                    x = y;
                    y = t;
                }
            }
            return (((1L << (z * 2)) - 1) / 3) + d;
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
        // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
        public static final dev.togo.rider.offlinemap.LocalTileArchive.Opened access$openAsset(dev.togo.rider.offlinemap.LocalTileArchive.Companion a0, android.content.res.AssetManager a1) {
            dev.togo.rider.offlinemap.LocalTileArchive.Opened p0 = a0.openAsset(a1);
            return p0;
        }
        private final dev.togo.rider.offlinemap.LocalTileArchive.Opened openAsset(android.content.res.AssetManager a0) {
            dev.togo.rider.offlinemap.LocalTileArchive.Opened v0 = dev.togo.rider.source18419.RemainingSmall18482Source.LocalTileArchiveCompanionSmall.openAsset(this, a0);
            return v0;
        }
    }
    public final class Opened {

        private final long archiveLength;
        private final FileChannel channel;
        private final long dataStart;
        private final Closeable holder;

        public Opened(FileChannel channel, long dataStart,
                long archiveLength, Closeable holder) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.channel = channel;
            this.dataStart = dataStart;
            this.archiveLength = archiveLength;
            this.holder = holder;
        }

        public final long getArchiveLength() { return this.archiveLength; }
        public final FileChannel getChannel() { return this.channel; }
        public final long getDataStart() { return this.dataStart; }
        public final Closeable getHolder() { return this.holder; }
    }
    final class Entry {

        private final long id;
        private final int length;
        private final long offset;
        private final long run;

        public Entry(long id, long run, int length, long offset) {
            this.id = id;
            this.run = run;
            this.length = length;
            this.offset = offset;
        }

        public final long getId() { return this.id; }
        public final int getLength() { return this.length; }
        public final long getOffset() { return this.offset; }
        public final long getRun() { return this.run; }
    }
    public final class Tile {

        protected final long offset;
        protected final byte[] data;

        public Tile(long offset, byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.offset = offset;
            this.data = data;
        }

        public final long getOffset() { return offset; }
        public final long component1() { return offset; }
        public final byte[] getData() { return data; }
        public final byte[] component2() { return data; }
        public final LocalTileArchive.Tile copy(long offset, byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new LocalTileArchive.Tile(offset, data);
        }

        public static LocalTileArchive.Tile copy$default(LocalTileArchive.Tile self, long offset, byte[] data,
                int mask, Object marker) {
            if ((mask & 1) != 0) offset = self.offset;
            if ((mask & 2) != 0) data = self.data;
            return self.copy(offset, data);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof LocalTileArchive.Tile)) return false;
            LocalTileArchive.Tile o = (LocalTileArchive.Tile) other;
            if (offset != o.offset) return false;
            if (!Intrinsics.areEqual(data, o.data)) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Long.hashCode(offset);
            result = result * 31 + java.util.Arrays.hashCode(data);
            return result;
        }

        @Override public String toString() {
            return "Tile(offset=" + offset
                + ", data=" + data
                + ")";
        }
    }
}
