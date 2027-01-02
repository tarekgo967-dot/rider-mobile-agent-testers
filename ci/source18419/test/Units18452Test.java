import dev.togo.rider.source18419.BundledMapSourceCompanionSource;
import dev.togo.rider.source18419.BundledMapSourceSource;
import dev.togo.rider.source18419.LocalTileArchiveCompanionSource;
import dev.togo.rider.source18419.LocalTileArchiveEntrySource;
import dev.togo.rider.source18419.LocalTileArchiveOpenedSource;
import dev.togo.rider.source18419.LocalTileArchiveSource;
import dev.togo.rider.source18419.Nav053Source;
import dev.togo.rider.offlinemap.BundledMapSource;
import dev.togo.rider.offlinemap.LocalTileArchive;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.routing.BrouterRoute;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.RouteStep;
import dev.togo.rider.offlinemap.routing.StepSource;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.source18419.*;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/** اختبار وحدات 18452: Nav053 وBundledMapSource وLocalTileArchive.
 * قيم ذهبية من smali؛ BundledMapSource لا تُنشأ هنا (AssetManager
 * في android.jar stub) — توقيعاتها هنا وبوابة Revyl للحي،
 * وLocalTileArchive تُمرّن بأرشيف PMTiles مصغر حقيقي. */
public class Units18452Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }
    static void close(double a, double b, String name) {
        ok(Math.abs(a - b) < 1e-9, name + " expected=" + b + " actual=" + a);
    }

    static void varint(ByteArrayOutputStream out, long value) {
        while (true) {
            int b = (int) (value & 0x7f);
            value >>>= 7;
            if (value == 0) { out.write(b); return; }
            out.write(b | 0x80);
        }
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات
        ok(Nav053.class.getSuperclass() == Nav053Source.class, "Nav053 wrapper");
        ok(BundledMapSource.class.getSuperclass() == BundledMapSourceSource.class,
           "Bundled wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.BundledMapSource.Companion")
                .getSuperclass() == BundledMapSourceCompanionSource.class,
           "Bundled Companion wrapper");
        ok(LocalTileArchive.class.getSuperclass() == LocalTileArchiveSource.class,
           "Archive wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.LocalTileArchive.Companion")
                .getSuperclass() == LocalTileArchiveCompanionSource.class,
           "Archive Companion wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.LocalTileArchive.Opened")
                .getSuperclass() == LocalTileArchiveOpenedSource.class, "Opened wrapper");
        ok(Class.forName("dev.togo.rider.offlinemap.LocalTileArchive.Entry")
                .getSuperclass() == LocalTileArchiveEntrySource.class, "Entry wrapper");
        ok(java.io.Closeable.class.isAssignableFrom(BundledMapSource.class),
           "Bundled Closeable");
        ok(java.io.Closeable.class.isAssignableFrom(LocalTileArchive.class),
           "Archive Closeable");
        ok(BundledMapSource.Companion != null
                && BundledMapSource.Companion.getClass()
                        == BundledMapSource.Companion.class, "Bundled Companion instance");
        ok(LocalTileArchive.Companion != null
                && LocalTileArchive.Companion.getClass()
                        == LocalTileArchive.Companion.class, "Archive Companion instance");

        // توقيعات مكشوفة حرفية
        ok(Modifier.isPrivate(Nav053.class.getDeclaredConstructor().getModifiers()),
           "Nav053 private ctor");
        ok(Nav053.class.getField("navRunning").getType() == boolean.class,
           "navRunning field");
        ok(Nav053.class.getField("speed").getType() == double.class, "speed field");
        ok(Nav053.class.getMethod("haversine", double.class, double.class,
                double.class, double.class).getReturnType() == double.class,
           "haversine sig");
        ok(Nav053.class.getMethod("snapshotJson", android.content.Context.class)
                .getReturnType() == org.json.JSONObject.class, "snapshotJson sig");
        ok(Nav053.class.getMethod("setDest", String.class, String.class,
                double.class, double.class, String.class, String.class) != null,
           "setDest sig");
        ok(BundledMapSource.class.getMethod("style").getReturnType() == String.class,
           "style sig");
        ok(BundledMapSource.class.getMethod("client").getReturnType()
                == okhttp3.OkHttpClient.class, "client sig");
        ok(BundledMapSource.class.getMethod("wayNames").getReturnType()
                == dev.togo.rider.offlinemap.WayNameIndex.class, "wayNames sig");
        ok(BundledMapSource.class.getMethod("getCoverageBounds").getReturnType()
                == double[].class, "coverage sig");
        ok(BundledMapSource.class.getMethod("getTileServed").getReturnType()
                == boolean.class, "tileServed sig");
        ok(BundledMapSource.class.getMethod("prefetchInitialView") != null,
           "prefetch sig");
        ok(LocalTileArchive.class.getMethod("tile", int.class, int.class, int.class)
                .getReturnType() == LocalTileArchive.Tile.class, "tile sig");
        ok(LocalTileArchive.class.getMethod("getBounds").getReturnType()
                == double[].class, "bounds sig");
        ok(Modifier.isSynchronized(LocalTileArchive.class
                .getMethod("recover").getModifiers()), "recover synchronized");
        ok(LocalTileArchive.Companion.class.getMethod("tileId$app_release",
                int.class, int.class, int.class).getReturnType() == long.class,
           "tileId sig");

        // Nav053 ذهبي
        close(Nav053.heading, -1.0, "heading sentinel");
        close(Nav053.haversine(30, 31, 30, 31), 0.0, "haversine zero");
        ok(Math.abs(Nav053.haversine(30, 31, 31, 31) - 56.39267896271929) < 1e-9,
           "haversine degree");
        eq(Nav053.norm(null), "", "norm null");
        eq(Nav053.norm("  شارع  النصر!! "), "شارع النصر", "norm arabic");
        eq(Nav053.norm("أحمد-إبراهيم"), "احمد ابراهيم", "norm hamza");
        eq(Nav053.norm("مدرسةٌ"), "مدرسه", "norm teh marbuta");
        Nav053.altBusy = false;
        Nav053.lastAltAt = System.currentTimeMillis();
        ok(Nav053.altDue(), "altDue literal threshold");
        Nav053.altBusy = true;
        ok(!Nav053.altDue(), "altDue busy");
        Nav053.altBusy = false;
        Nav053.gateActive = false;
        Nav053.speed = 0;
        Nav053.heading = -1;
        eq(Nav053.bearingsSuffix(), "", "bearings empty");
        eq(Nav053.gatePart(), "", "gatePart empty");
        Nav053.speed = 10;
        Nav053.heading = 90.4;
        eq(Nav053.bearingsSuffix(), "&bearings=90,60;", "bearings suffix");
        Nav053.gateActive = true;
        Nav053.gateLat = 30.5;
        Nav053.gateLng = 31.25;
        eq(Nav053.gatePart(), "31.25,30.5;", "gatePart value");
        eq(Nav053.bearingsSuffix(), "", "bearings gate");
        Nav053.gateActive = false;
        Nav053.setDest("sid1", "عميل", 30.1, 31.2, "شارع النصر", "");
        eq(Nav053.destSid, "sid1", "setDest sid");
        eq(Nav053.destName, "عميل", "setDest name");
        close(Nav053.destLat, 30.1, "setDest lat");
        eq(Nav053.gateKey, "شارع النصر", "setDest gateKey");
        Nav053.setDest("sid2", "عميل", 30.1, 31.2, "", "عمارة 5");
        eq(Nav053.gateKey, "bld:عماره 5", "setDest building key");
        Nav053.setFix(7.5f, Float.valueOf(45f));
        close(Nav053.speed, 7.5, "setFix speed");
        close(Nav053.heading, 45.0, "setFix heading");
        Nav053.setFixD(3.25, null);
        close(Nav053.speed, 3.25, "setFixD speed");
        close(Nav053.heading, -1.0, "setFixD heading sentinel");
        close(Nav053.alongNearest("30,31;30.01,31", 30.01, 31),
              Nav053.haversine(30, 31, 30.01, 31), "alongNearest end");
        close(Nav053.alongNearest("30,31", 30, 31), -1.0, "alongNearest short");
        close(Nav053.alongNearest("bad", 30, 31), -1.0, "alongNearest bad");

        // mergeGateSteps: ARRIVE أوسط يُستبدل وDEPART أوسط يُحذف
        RouteStep depart = new RouteStep(0, 100, 10,
                new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null, null));
        RouteStep arriveMid = new RouteStep(100, 50, 5,
                new Maneuver(ManeuverType.ARRIVE, TurnSide.NONE, null, null));
        RouteStep departMid = new RouteStep(150, 70, 7,
                new Maneuver(ManeuverType.DEPART, TurnSide.NONE, null, null));
        RouteStep arriveEnd = new RouteStep(220, 0, 0,
                new Maneuver(ManeuverType.ARRIVE, TurnSide.NONE, null, null));
        BrouterRoute route = new BrouterRoute(
                Arrays.asList(new LatLng(30, 31), new LatLng(30.01, 31)),
                new double[]{0, 220}, new double[]{0, 22},
                Arrays.asList(depart, arriveMid, departMid, arriveEnd),
                220, 22, StepSource.HINTS);
        BrouterRoute merged = Nav053.mergeGateSteps(route);
        ok(merged.getSteps().size() == 3, "mergeGateSteps size");
        ok(((RouteStep) merged.getSteps().get(0)).getManeuver().getType()
                == ManeuverType.DEPART, "mergeGateSteps first depart");
        RouteStep straight = (RouteStep) merged.getSteps().get(1);
        ok(straight.getManeuver().getType() == ManeuverType.STRAIGHT,
           "mergeGateSteps straight");
        close(straight.getDistanceMeters(), 120.0, "mergeGateSteps distance");
        ok(((RouteStep) merged.getSteps().get(2)).getManeuver().getType()
                == ManeuverType.ARRIVE, "mergeGateSteps last arrive");
        BrouterRoute mergedRoutes = Nav053.mergeRoutes(route, route);
        ok(mergedRoutes.getPoints().size() == 3, "mergeRoutes points");
        close(mergedRoutes.getTotalSeconds(), 44.0, "mergeRoutes seconds");

        // tileId ذهبي (Hilbert)
        eq(LocalTileArchive.Companion.tileId$app_release(0, 0, 0), 0L, "tileId z0");
        eq(LocalTileArchive.Companion.tileId$app_release(1, 0, 0), 1L, "tileId 1,0,0");
        eq(LocalTileArchive.Companion.tileId$app_release(1, 0, 1), 2L, "tileId 1,0,1");
        eq(LocalTileArchive.Companion.tileId$app_release(1, 1, 1), 3L, "tileId 1,1,1");
        eq(LocalTileArchive.Companion.tileId$app_release(1, 1, 0), 4L, "tileId 1,1,0");
        eq(LocalTileArchive.Companion.tileId$app_release(12, 2403, 1688), 19714714L,
           "tileId cairo z12");

        // initialTiles ذهبي
        List tiles = BundledMapSource.Companion.access$initialTiles(
                BundledMapSource.Companion);
        ok(tiles.size() == 18, "initialTiles size");
        kotlin.Triple first = (kotlin.Triple) tiles.get(0);
        eq(first.getFirst(), 12, "initialTiles z");
        eq(first.getSecond(), 2402, "initialTiles first x");
        eq(first.getThird(), 1686, "initialTiles first y");
        kotlin.Triple last = (kotlin.Triple) tiles.get(tiles.size() - 1);
        eq(last.getSecond(), 2404, "initialTiles last x");
        eq(last.getThird(), 1691, "initialTiles last y");

        // Entry/Opened ذهبي
        Class entryClass = Class.forName(
                "dev.togo.rider.offlinemap.LocalTileArchive.Entry");
        Constructor entryCtor = entryClass.getDeclaredConstructor(
                long.class, long.class, int.class, long.class);
        entryCtor.setAccessible(true);
        Object entry = entryCtor.newInstance(10L, 2L, 30, 40L);
        eq(entryClass.getMethod("getId").invoke(entry), 10L, "Entry id");
        eq(entryClass.getMethod("getRun").invoke(entry), 2L, "Entry run");
        eq(entryClass.getMethod("getLength").invoke(entry), 30, "Entry length");
        eq(entryClass.getMethod("getOffset").invoke(entry), 40L, "Entry offset");

        // أرشيف PMTiles مصغر حقيقي: بلاطة واحدة معروفة
        byte[] tileData = "hello-tile".getBytes("UTF-8");
        ByteArrayOutputStream rawDir = new ByteArrayOutputStream();
        varint(rawDir, 1);
        varint(rawDir, 19714714L);
        varint(rawDir, 1);
        varint(rawDir, tileData.length);
        varint(rawDir, 1);
        ByteArrayOutputStream dirOut = new ByteArrayOutputStream();
        GZIPOutputStream gzip = new GZIPOutputStream(dirOut);
        gzip.write(rawDir.toByteArray());
        gzip.close();
        byte[] directory = dirOut.toByteArray();
        byte[] header = new byte[127];
        System.arraycopy("PMTiles".getBytes("UTF-8"), 0, header, 0, 7);
        header[7] = 3;
        ByteBuffer buffer = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN);
        buffer.putLong(8, 127L);
        buffer.putLong(16, directory.length);
        buffer.putLong(40, 127L + directory.length);
        buffer.putLong(48, tileData.length);
        buffer.putLong(56, 127L + directory.length);
        buffer.putLong(64, tileData.length);
        header[97] = 2; header[98] = 2; header[99] = 1;
        buffer.putInt(102, 310000000);
        buffer.putInt(106, 300000000);
        buffer.putInt(110, 320000000);
        buffer.putInt(114, 310000000);
        File archiveFile = File.createTempFile("units18452", ".pmtiles");
        FileOutputStream out = new FileOutputStream(archiveFile);
        out.write(header);
        out.write(directory);
        out.write(tileData);
        out.close();
        LocalTileArchive archive = new LocalTileArchive(archiveFile);
        double[] bounds = archive.getBounds();
        close(bounds[0], 31.0, "bounds minLng");
        close(bounds[1], 30.0, "bounds minLat");
        close(bounds[2], 32.0, "bounds maxLng");
        close(bounds[3], 31.0, "bounds maxLat");
        LocalTileArchive.Tile tile = archive.tile(12, 2403, 1688);
        ok(tile != null, "tile found");
        eq(new String(tile.getData(), "UTF-8"), "hello-tile", "tile data");
        eq(tile.getOffset(), 127L + directory.length, "tile offset");
        ok(archive.tile(12, 2404, 1688) == null, "tile missing run");
        ok(archive.tile(0, 0, 0) == null, "tile missing z0");
        ok(archive.recover(), "archive recover");
        LocalTileArchive.Tile afterRecover = archive.tile(12, 2403, 1688);
        ok(afterRecover != null
                && "hello-tile".equals(new String(afterRecover.getData(), "UTF-8")),
           "tile after recover");
        archive.close();
        archiveFile.delete();

        System.out.println("Units18452Test OK " + n + " checks");
    }
}
