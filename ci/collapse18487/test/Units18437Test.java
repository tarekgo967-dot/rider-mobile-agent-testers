import dev.togo.rider.offlinemap.UpdatePatch;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.ManeuverType;
import dev.togo.rider.offlinemap.routing.OsrmEngine;
import dev.togo.rider.offlinemap.routing.TurnSide;
import dev.togo.rider.offlinemap.routing.VoiceHintMapper;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.OsrmEngine;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.UpdatePatch;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.VoiceHintMapper;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;

import okhttp3.OkHttpClient;

public class Units18437Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void pub(Class<?> cls, String name) {
        boolean found = false;
        for (Method m : cls.getDeclaredMethods()) {
            if (m.getName().equals(name)
                    && Modifier.isPublic(m.getModifiers())) found = true;
        }
        ok(found, cls.getSimpleName() + " public " + name);
    }
    static String hex(byte[] bytes) {
        StringBuilder out = new StringBuilder();
        for (byte b : bytes) {
            out.append(String.format("%02x",
                new Object[] { Byte.valueOf(b) }));
        }
        return out.toString();
    }

    public static void main(String[] args) throws Exception {
        // VoiceHintSource: interface + real mapping through stubs
        ok(dev.togo.rider.offlinemap.routing.VoiceHintMapper.class.getSuperclass() == Object.class,
            "VoiceHint superclass");
        for (String s : new String[] {"arrive", "depart", "map"}) {
            pub(dev.togo.rider.offlinemap.routing.VoiceHintMapper.class, s);
        }
        VoiceHintMapper mapper = VoiceHintMapper.INSTANCE;
        Maneuver m = mapper.map("TL", 0, null, null);
        ok(m.getType() == ManeuverType.TURN
            && m.getSide() == TurnSide.LEFT, "code TL");
        m = mapper.map("RNDB3", 0, null, null);
        ok(m.getType() == ManeuverType.ROUNDABOUT
            && m.getExit() != null && m.getExit().intValue() == 3,
            "code RNDB3 exit");
        m = mapper.map("take exit 2 at the roundabout", 0, null,
            "شارع التحرير");
        ok(m.getType() == ManeuverType.ROUNDABOUT
            && m.getExit() != null && m.getExit().intValue() == 2
            && "شارع التحرير".equals(m.getRoadName()),
            "roundabout exit + road");
        m = mapper.map("turn left", 0, null, null);
        ok(m.getType() == ManeuverType.TURN
            && m.getSide() == TurnSide.LEFT, "turn left");
        m = mapper.map("", 0, Double.valueOf(-40.0), null);
        ok(m.getType() == ManeuverType.TURN
            && m.getSide() == TurnSide.LEFT, "byAngle -40");
        m = mapper.map("B4", 0, null, null);
        ok(m.getType() == ManeuverType.STRAIGHT, "code B4");
        ok(mapper.arrive().getType() == ManeuverType.ARRIVE,
            "arrive");
        ok(mapper.depart().getType() == ManeuverType.DEPART,
            "depart");

        // OsrmEngineSource: interface + constants + private mappers
        ok(dev.togo.rider.offlinemap.routing.OsrmEngine.class.getSuperclass() == Object.class,
            "Osrm superclass");
        for (String s : new String[] {"alternatives", "route"}) {
            pub(dev.togo.rider.offlinemap.routing.OsrmEngine.class, s);
        }
        ok(dev.togo.rider.offlinemap.routing.OsrmEngine.DEFAULT_BASE_URL.equals(
            "https://router.project-osrm.org"), "Osrm DEFAULT_BASE_URL");
        ok(dev.togo.rider.offlinemap.routing.OsrmEngine.TIMEOUT_MS == 8000L, "Osrm TIMEOUT_MS");
        dev.togo.rider.offlinemap.routing.OsrmEngine osrm = new OsrmEngine(new OkHttpClient(),
            "https://example.invalid");
        Method maneuverType = dev.togo.rider.offlinemap.routing.OsrmEngine.class
            .getDeclaredMethod("maneuverType", String.class,
                String.class);
        maneuverType.setAccessible(true);
        ok(maneuverType.invoke(osrm, "turn", "slight left")
            == ManeuverType.SLIGHT, "maneuverType slight");
        ok(maneuverType.invoke(osrm, "roundabout", "")
            == ManeuverType.ROUNDABOUT, "maneuverType roundabout");
        ok(maneuverType.invoke(osrm, "unknown", "") == null,
            "maneuverType unknown null");
        Method sideOf = dev.togo.rider.offlinemap.routing.OsrmEngine.class
            .getDeclaredMethod("sideOf", String.class);
        sideOf.setAccessible(true);
        ok(sideOf.invoke(osrm, "sharp right") == TurnSide.RIGHT,
            "sideOf right");
        ok(sideOf.invoke(osrm, "straight") == TurnSide.NONE,
            "sideOf none");
        Method nearest = dev.togo.rider.offlinemap.routing.OsrmEngine.class
            .getDeclaredMethod("nearestIndex", List.class,
                double.class, double.class);
        nearest.setAccessible(true);
        // Companion stub distance is 0 for every point here.
        ok(((Integer) nearest.invoke(osrm,
            Arrays.asList(new LatLng(0, 0), new LatLng(1, 1)),
            0.0, 0.0)).intValue() == 0, "nearestIndex stub");

        // UpdatePatchSource: interface + real rebuild
        ok(dev.togo.rider.offlinemap.UpdatePatch.class.getSuperclass() == Object.class,
            "UpdatePatch superclass");
        for (String s : new String[] {"attempt", "rebuild"}) {
            pub(dev.togo.rider.offlinemap.UpdatePatch.class, s);
        }
        dev.togo.rider.offlinemap.UpdatePatch patcher = UpdatePatch.INSTANCE;
        File base = File.createTempFile("units18437-base", ".bin");
        Files.write(base.toPath(),
            "ABCDEFGHIJ".getBytes(StandardCharsets.US_ASCII));
        byte[] expected = "XCDEYZGT"
            .getBytes(StandardCharsets.US_ASCII);
        String expectedSha = hex(MessageDigest.getInstance("SHA-256")
            .digest(expected));
        ByteArrayOutputStream patchBytes = new ByteArrayOutputStream();
        ByteBuffer head = ByteBuffer.allocate(4 + 8 + 32 + 32 + 4 + 1
            + 4 + 1 + 4).order(ByteOrder.LITTLE_ENDIAN);
        head.put("TGP1".getBytes(StandardCharsets.US_ASCII));
        head.putLong(expected.length);
        head.put(new byte[32]);
        head.put(new byte[32]);
        head.putInt(1); head.put((byte) 'G');
        head.putInt(1); head.put((byte) 'T');
        head.putInt(2);
        patchBytes.write(head.array());
        ByteBuffer entry0 = ByteBuffer.allocate(1 + 2 + 1 + 16)
            .order(ByteOrder.LITTLE_ENDIAN);
        entry0.put((byte) 0); entry0.putShort((short) 1);
        entry0.put((byte) 'X');
        entry0.putLong(2L); entry0.putLong(3L);
        patchBytes.write(entry0.array());
        ByteBuffer entry1 = ByteBuffer.allocate(1 + 2 + 8 + 2)
            .order(ByteOrder.LITTLE_ENDIAN);
        entry1.put((byte) 1); entry1.putShort((short) 0);
        entry1.putLong(2L);
        entry1.put("YZ".getBytes(StandardCharsets.US_ASCII));
        patchBytes.write(entry1.array());
        File out = File.createTempFile("units18437-out", ".bin");
        String error = patcher.rebuild(base, patchBytes.toByteArray(),
            expectedSha, out);
        ok(error == null, "rebuild ok: " + error);
        ok(Arrays.equals(Files.readAllBytes(out.toPath()), expected),
            "rebuild bytes");
        ok("patch-too-small".equals(patcher.rebuild(base,
            new byte[10], expectedSha, out)), "rebuild too small");
        byte[] badMagic = patchBytes.toByteArray();
        badMagic[0] = (byte) 'X';
        ok("patch-magic".equals(patcher.rebuild(base, badMagic,
            expectedSha, out)), "rebuild magic");
        ok(patcher.rebuild(base, patchBytes.toByteArray(),
            "0000000000000000000000000000000000000000000000000000000000000000",
            out).startsWith("result-sha:"), "rebuild result-sha");
        base.delete(); out.delete();
        System.out.println("Units18437Test OK " + n);
    }
}
