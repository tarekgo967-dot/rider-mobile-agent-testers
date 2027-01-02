package dev.togo.rider.source18419;
import kotlin.Result.Companion;

import android.content.res.AssetManager;
import android.util.Log;
import dev.togo.rider.offlinemap.LocalTileArchive;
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

/**
 * 18452: نقل LocalTileArchive كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree151؛ Tile غلافها القائم من
 * 18441 لم يُلمس). تصحيحات jadx من smali: كونستركتور File فشل
 * فكه فأُعيد من smali (Opened بقناة الملف وdataStart=0 وholder
 * null وopener يعيد الفتح)، read حلقتها من smali (موضع تراكمي
 * dataStart+offset ثم += المقروء)، directory$v بايت smali
 * (jadx ترك متغيرًا غير معرف)، getBounds تبدأ من 102. الأنواع
 * الداخلية package-private فالاستخدام الداخلي بأنواع السورس
 * والغلافات باقية بنفس الأسماء (فرق هوية كلاس داخلي خاص فقط).
 * $1/$2 لامبدتا opener حُذفتا يتامى بعد صفر مراجع خارجية
 * واستُبدلتا Function0 مجهولة بنفس السلوك.
 */
public class LocalTileArchiveSource implements Closeable {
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

    public LocalTileArchiveSource(final AssetManager assets) throws IOException {
        this(openChecked(assets), new Function0() {
            public Object invoke() {
                try {
                    return LocalTileArchiveSource.Companion.openAsset(assets);
                } catch (IOException e) {
                    throw sneaky(e);
                }
            }
        });
    }

    private static LocalTileArchiveOpenedSource openChecked(AssetManager assets) throws IOException {
        Intrinsics.checkNotNullParameter(assets, "assets");
        return Companion.openAsset(assets);
    }

    public LocalTileArchiveSource(final File file) throws IOException {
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

    private static LocalTileArchiveOpenedSource openFileChecked(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        return openFile(file);
    }

    private static LocalTileArchiveOpenedSource openFile(File file) throws IOException {
        FileChannel channel = new FileInputStream(file).getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        return new LocalTileArchiveOpenedSource(channel, 0L, file.length(), null);
    }

    protected LocalTileArchiveSource(LocalTileArchiveOpenedSource opened,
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

    public LocalTileArchiveSource(LocalTileArchiveOpenedSource opened,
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
            LocalTileArchiveEntrySource entry =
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

    private final LocalTileArchiveEntrySource floor(List a, long id) {
        int size = a.size();
        int i = 0;
        while (i < size) {
            int mid = (i + size) >>> 1;
            if (((LocalTileArchiveEntrySource) a.get(mid)).getId() <= id) {
                i = mid + 1;
            } else {
                size = mid;
            }
        }
        if (i == 0) {
            return null;
        }
        return (LocalTileArchiveEntrySource) a.get(i - 1);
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
            entries.add(new LocalTileArchiveEntrySource(ids[i], runs[i], lengths[i], entryOffset));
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
            LocalTileArchiveOpenedSource opened =
                    (LocalTileArchiveOpenedSource) opener.invoke();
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
}
