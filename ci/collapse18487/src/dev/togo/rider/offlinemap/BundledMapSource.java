package dev.togo.rider.offlinemap;

import android.content.res.AssetManager;
import android.os.SystemClock;
import android.util.Log;
import dev.togo.rider.offlinemap.LocalTileArchive;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.MapPayload;
import dev.togo.rider.offlinemap.WayNameIndex;
import dev.togo.rider.source18419.*;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Proxy;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class BundledMapSource implements Closeable {

    public static final BundledMapSource.Companion Companion =
            new BundledMapSource.Companion(null);
    private static final Regex GLYPHS;
    private static final String HOST = "togo.local";
    private static final List INITIAL_VIEW_TILES;
    private static final String JSON = "application/json";
    private static final String MVT = "application/vnd.mapbox-vector-tile";
    private static final List PREFETCH_FILES;
    public static final double SCREEN_HEIGHT_PX = 3400.0d;
    public static final double SCREEN_WIDTH_PX = 1600.0d;
    private static final Regex SPRITES;
    private static final Map STATUS;
    private static final String TEXT = "text/plain";
    private static final Regex ZXY;

    static {
        STATUS = MapsKt.mapOf(new kotlin.Pair[]{
                TuplesKt.to(Integer.valueOf(200), "OK"),
                TuplesKt.to(Integer.valueOf(204), "No Content"),
                TuplesKt.to(Integer.valueOf(404), "Not Found")});
        ZXY = new Regex("(base|cairo)/([0-9]{1,2})/([0-9]{1,6})/([0-9]{1,6})\\.pbf");
        GLYPHS = new Regex("fonts/Noto Sans (Regular|Bold|Italic)/[0-9]+-[0-9]+\\.pbf");
        SPRITES = new Regex("sprites/ofm(?:@2x)?\\.(?:png|json)");
        PREFETCH_FILES = CollectionsKt.listOf((Object[]) new String[]{
                "fonts/Noto Sans Regular/0-255.pbf",
                "fonts/Noto Sans Regular/256-511.pbf",
                "fonts/Noto Sans Regular/1536-1791.pbf",
                "fonts/Noto Sans Bold/0-255.pbf",
                "fonts/Noto Sans Bold/256-511.pbf",
                "fonts/Noto Sans Bold/1536-1791.pbf",
                "fonts/Noto Sans Italic/0-255.pbf",
                "fonts/Noto Sans Italic/256-511.pbf",
                "fonts/Noto Sans Italic/1536-1791.pbf",
                "sprites/ofm.json", "sprites/ofm.png",
                "sprites/ofm@2x.json", "sprites/ofm@2x.png"});
        INITIAL_VIEW_TILES = BundledMapSource.Companion.access$initialTiles(Companion);
    }

    private final LocalTileArchive archive;
    private final AssetManager assets;
    private final String baseUrl;
    private final ConcurrentHashMap fileCache;
    private final boolean fromFile;
    private final String prefix;
    private int servedTiles;
    private final String styleJson;
    private final ConcurrentHashMap tileCache;
    private volatile boolean tileServed;

    public BundledMapSource(AssetManager assets, File archiveFile) throws IOException {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.assets = assets;
        boolean fromFile = archiveFile != null && MapPayload.INSTANCE.valid(archiveFile);
        this.fromFile = fromFile;
        if (fromFile) {
            Intrinsics.checkNotNull(archiveFile);
            this.archive = new LocalTileArchive(archiveFile);
        } else {
            this.archive = new LocalTileArchive(assets);
        }
        Log.i(MainActivity.TAG, MapPayload.INSTANCE.sourceLine(fromFile,
                archiveFile != null ? archiveFile.length() : -1L, ""));
        Log.i(MainActivity.TAG, "map-coverage bounds=" + ArraysKt.joinToString$default(
                getCoverageBounds(), ",", null, null, 0, null, new Function1() {
                    public Object invoke(Object value) {
                        double d = ((Number) value).doubleValue();
                        StringCompanionObject companion = StringCompanionObject.INSTANCE;
                        String format = String.format(Locale.US, "%.4f",
                                Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                        return format;
                    }
                }, 30, null));
        String prefix = "/" + UUID.randomUUID() + "/";
        this.prefix = prefix;
        String baseUrl = "http://togo.local" + prefix;
        this.baseUrl = baseUrl;
        InputStream open = assets.open("style.local.json");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader reader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader buffered = reader instanceof BufferedReader
                ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        String readText;
        try {
            readText = TextStreamsKt.readText(buffered);
        } catch (Throwable th) {
            CloseableKt.closeFinally(buffered, th);
            throw sneaky(th);
        }
        CloseableKt.closeFinally(buffered, null);
        this.styleJson = StringsKt.replace$default(readText, "__MAPDIR__",
                StringsKt.removeSuffix(baseUrl, "/"), false, 4, null);
        this.fileCache = new ConcurrentHashMap();
        this.tileCache = new ConcurrentHashMap();
    }

    private static <T extends Throwable> RuntimeException sneaky(Throwable th) throws T {
        throw (T) th;
    }

    public BundledMapSource(AssetManager assets, File archiveFile, int mask,
            DefaultConstructorMarker marker) throws IOException {
        this(assets, (mask & 2) != 0 ? null : archiveFile);
    }

    public final String getBaseUrl() { return this.baseUrl; }

    public final double[] getCoverageBounds() { return this.archive.getBounds(); }

    public final boolean getTileServed() { return this.tileServed; }

    public final String style() { return this.styleJson; }

    public final boolean recover() {
        boolean recover = this.archive.recover();
        this.tileCache.clear();
        this.fileCache.clear();
        Log.i("BundledMapSource", "map-recover ok=" + recover);
        return recover;
    }

    public final WayNameIndex wayNames() {
        try {
            return new WayNameIndex(this.archive);
        } catch (Throwable th) {
            return null;
        }
    }

    public final OkHttpClient client() {
        final BundledMapSource self = this;
        return new OkHttpClient.Builder().proxy(Proxy.NO_PROXY)
                .followRedirects(false).followSslRedirects(false)
                .addInterceptor(new Interceptor() {
                    public Response intercept(Interceptor.Chain chain) throws IOException {
                        return client$lambda$2(self, chain);
                    }
                }).build();
    }

    public static final Response client$lambda$2(BundledMapSource this$0,
            Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(chain, "chain");
        return this$0.serve(chain.request());
    }

    private final Response serve(Request request) throws IOException {
        HttpUrl url = request.url();
        if (!Intrinsics.areEqual(url.scheme(), "http")
                || !Intrinsics.areEqual(url.host(), HOST) || url.port() != 80
                || !StringsKt.startsWith$default(url.encodedPath(), this.prefix,
                        false, 2, null)) {
            throw new IOException("Only bundled map data is allowed");
        }
        String decode = URLDecoder.decode(
                StringsKt.removePrefix(url.encodedPath(), this.prefix), "UTF-8");
        Intrinsics.checkNotNull(decode);
        MatchResult match = ZXY.matchEntire(decode);
        if (match != null) {
            List groups = match.getDestructured().getMatch().getGroupValues();
            String kind = (String) groups.get(1);
            int z = Integer.parseInt((String) groups.get(2));
            int x = Integer.parseInt((String) groups.get(3));
            int y = Integer.parseInt((String) groups.get(4));
            IntRange zooms = Intrinsics.areEqual(kind, "base")
                    ? new IntRange(0, 14) : new IntRange(15, 18);
            if (z > zooms.getLast() || zooms.getFirst() > z
                    || x < 0 || x >= (1 << z) || y < 0 || y >= (1 << z)) {
                return reply(request, 404, TEXT, new byte[0]);
            }
            long tileId = dev.togo.rider.offlinemap.LocalTileArchive.Companion.tileId$app_release(z, x, y);
            byte[] data = (byte[]) this.tileCache.get(Long.valueOf(tileId));
            if (data == null) {
                LocalTileArchive.Tile tile = this.archive.tile(z, x, y);
                byte[] tileData = tile == null ? null : tile.getData();
                data = tileData == null ? null : plainTile(tileData);
            }
            if (data == null) {
                return reply(request, Intrinsics.areEqual(kind, "cairo") ? 204 : 404,
                        TEXT, new byte[0]);
            }
            if (this.tileCache.size() > 96) {
                this.tileCache.clear();
            }
            this.tileCache.put(Long.valueOf(tileId), data);
            this.tileServed = true;
            if (this.servedTiles < 3) {
                Byte first = ArraysKt.getOrNull(data, 0);
                Log.i(MainActivity.TAG, "tile-served z=" + z + " x=" + x + " y=" + y
                        + " bytes=" + data.length + " first="
                        + (first != null ? first.byteValue() : (byte) -1));
            }
            this.servedTiles++;
            return reply(request, 200, MVT, data);
        }
        if (Intrinsics.areEqual(decode, "style.json")) {
            byte[] bytes = this.styleJson.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return reply(request, 200, JSON, bytes);
        }
        if (!GLYPHS.matches(decode) && !SPRITES.matches(decode)) {
            return reply(request, 404, TEXT, new byte[0]);
        }
        byte[] data = (byte[]) this.fileCache.get(decode);
        if (data == null) {
            try {
                InputStream open = this.assets.open(decode);
                try {
                    Intrinsics.checkNotNull(open);
                    data = ByteStreamsKt.readBytes(open);
                } catch (Throwable th) {
                    CloseableKt.closeFinally(open, th);
                    throw sneaky(th);
                }
                CloseableKt.closeFinally(open, null);
            } catch (IOException unused) {
                data = null;
            }
            if (data == null) {
                return reply(request, 404, TEXT, new byte[0]);
            }
        }
        this.fileCache.put(decode, data);
        String mime = JSON;
        if (!StringsKt.endsWith$default(decode, ".json", false, 2, null)) {
            mime = StringsKt.endsWith$default(decode, ".png", false, 2, null)
                    ? "image/png" : "application/x-protobuf";
        }
        return reply(request, 200, mime, data);
    }

    private final Response reply(Request request, int code, String mime, byte[] body) {
        String message = (String) STATUS.get(Integer.valueOf(code));
        if (message == null) {
            message = "OK";
        }
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1)
                .code(code).message(message).header("Content-Type", mime)
                .body(ResponseBody.Companion.create(body, MediaType.Companion.get(mime)))
                .build();
    }

    private final byte[] plainTile(byte[] data) {
        try {
            GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(data));
            byte[] readBytes;
            try {
                readBytes = ByteStreamsKt.readBytes(gzip);
            } catch (Throwable th) {
                CloseableKt.closeFinally(gzip, th);
                throw sneaky(th);
            }
            CloseableKt.closeFinally(gzip, null);
            return readBytes;
        } catch (IOException unused) {
            return data;
        }
    }

    public final void prefetchInitialView() {
        long started = SystemClock.elapsedRealtimeNanos();
        int bytes = 0;
        Iterator it = INITIAL_VIEW_TILES.iterator();
        while (it.hasNext()) {
            Triple tile = (Triple) it.next();
            byte[] data = null;
            try {
                LocalTileArchive.Tile archiveTile = this.archive.tile(
                        ((Integer) tile.getFirst()).intValue(),
                        ((Integer) tile.getSecond()).intValue(),
                        ((Integer) tile.getThird()).intValue());
                byte[] tileData = archiveTile == null ? null : archiveTile.getData();
                if (tileData != null) {
                    data = plainTile(tileData);
                }
            } catch (Throwable th) {
                if (!(th instanceof IOException)) {
                    throw sneaky(th);
                }
            }
            if (data != null) {
                this.tileCache.put(Long.valueOf(
                        dev.togo.rider.offlinemap.LocalTileArchive.Companion.tileId$app_release(
                                ((Integer) tile.getFirst()).intValue(),
                                ((Integer) tile.getSecond()).intValue(),
                                ((Integer) tile.getThird()).intValue())), data);
                bytes += data.length;
            }
        }
        for (Object item : PREFETCH_FILES) {
            String name = (String) item;
            byte[] data = null;
            try {
                InputStream open = this.assets.open(name);
                try {
                    Intrinsics.checkNotNull(open);
                    data = ByteStreamsKt.readBytes(open);
                } catch (Throwable th) {
                    CloseableKt.closeFinally(open, th);
                    throw sneaky(th);
                }
                CloseableKt.closeFinally(open, null);
            } catch (IOException unused) {
                data = null;
            }
            if (data != null) {
                this.fileCache.put(name, data);
                bytes += data.length;
            }
        }
        Log.i(MainActivity.TAG, "prefetch tiles=" + this.tileCache.size()
                + " files=" + this.fileCache.size() + " bytes=" + bytes
                + " elapsedNs=" + (SystemClock.elapsedRealtimeNanos() - started));
    }

    public void close() {
        this.archive.close();
    }
    public static final class Companion {

        private Companion() { }

        public final List initialTiles() {
            double degreesPerPixel = 360.0d / (Math.pow(2.0d, 12.5d) * 512.0d);
            double widthDegrees = dev.togo.rider.offlinemap.BundledMapSource.SCREEN_WIDTH_PX * degreesPerPixel;
            double heightDegrees = degreesPerPixel * dev.togo.rider.offlinemap.BundledMapSource.SCREEN_HEIGHT_PX
                    * Math.cos(Math.toRadians(30.0444d));
            IntRange xs = new IntRange(
                    initialTiles$tileX(4096, 31.2357d - widthDegrees / 2),
                    initialTiles$tileX(4096, widthDegrees / 2 + 31.2357d));
            IntRange ys = new IntRange(
                    initialTiles$tileY(4096, heightDegrees / 2 + 30.0444d),
                    initialTiles$tileY(4096, 30.0444d - heightDegrees / 2));
            ArrayList tiles = new ArrayList();
            Iterator it = xs.iterator();
            while (it.hasNext()) {
                int x = ((IntIterator) it).nextInt();
                ArrayList column = new ArrayList(
                        CollectionsKt.collectionSizeOrDefault(ys, 10));
                Iterator it2 = ys.iterator();
                while (it2.hasNext()) {
                    column.add(new Triple(Integer.valueOf(12), Integer.valueOf(x),
                            Integer.valueOf(((IntIterator) it2).nextInt())));
                }
                CollectionsKt.addAll(tiles, column);
            }
            return tiles;
        }

        private static final int initialTiles$tileX(int n, double lng) {
            return (int) (((lng + 180.0d) / 360.0d) * n);
        }

        private static final int initialTiles$tileY(int n, double lat) {
            double radians = Math.toRadians(lat);
            return (int) (((1 - (Math.log(Math.tan(radians)
                    + (1 / Math.cos(radians))) / 3.141592653589793d)) / 2) * n);
        }
        public Companion(kotlin.jvm.internal.DefaultConstructorMarker a0) {
            this();
        }
        // 18485: طرق الغلاف (تفويض/access$/r8) بأجسام حقيقية
        public static final java.util.List access$initialTiles(dev.togo.rider.offlinemap.BundledMapSource.Companion a0) {
            java.util.List p0 = a0.initialTiles();
            return p0;
        }
    }
}
