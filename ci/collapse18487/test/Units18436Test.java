import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.Session;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.UpdateParts;

import android.content.Context;

import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Base64;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

import org.json.JSONArray;
import org.json.JSONObject;

public class Units18436Test {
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

    public static void main(String[] args) throws Exception {
        // SessionSource: interface + JWT time logic (no Android calls)
        ok(dev.togo.rider.offlinemap.Session.class.getSuperclass() == Object.class,
            "Session superclass");
        for (String s : new String[] {"clear", "cookie", "expiryOf", "jwt",
                "jwtArrival", "jwtMillisLeft", "life", "refreshToken",
                "renew", "save", "saveCookie", "saveJwt", "saveRefresh",
                "saveSessionExpiry", "saveSubject", "sessionExpiry",
                "subject", "token"}) {
            pub(dev.togo.rider.offlinemap.Session.class, s);
        }
        ok(dev.togo.rider.offlinemap.Session.class.getDeclaredMethod("renew", String.class,
            long.class, long.class).getReturnType() == Session.Renew.class,
            "Session renew Renew");
        dev.togo.rider.offlinemap.Session session = new Session();
        String payload = Base64.getUrlEncoder().withoutPadding()
            .encodeToString("{\"iat\":1000,\"exp\":4600}"
                .getBytes(StandardCharsets.UTF_8));
        // android.util.Base64 is a stub in android.jar: only the
        // no-payload paths are exercised here.
        ok(session.expiryOf("onlyonepart") == 0L, "expiryOf no payload");
        ok(session.life(null, 0L, 0L)
            .equals("jwt_ttl=-1s session_expires_in=-1s"), "life null");
        ok(session.life("a.b", 61000L, 1000L)
            .equals("jwt_ttl=-1s session_expires_in=60s"),
            "life bad payload");
        Session.Renew renew = session.renew(null, 0L, 5000L);
        ok(renew != null, "renew null jwt returns Renew");

        // PostgrestSource: interface + constants
        ok(dev.togo.rider.offlinemap.PostgrestClient.class.getSuperclass() == Object.class,
            "Postgrest superclass");
        dev.togo.rider.offlinemap.PostgrestClient.class.getDeclaredConstructor(String.class);
        ok(true, "Postgrest constructor (String)");
        for (String s : new String[] {"leaderActionWrite", "mutateRpc",
                "riderPost", "rpc", "setWorking", "shiftEnd", "state",
                "table"}) {
            pub(dev.togo.rider.offlinemap.PostgrestClient.class, s);
        }
        ok(dev.togo.rider.offlinemap.PostgrestClient.class.getDeclaredMethod("state")
            .getReturnType() == GatewayClient.Answer.class,
            "Postgrest state Answer");
        ok(dev.togo.rider.offlinemap.PostgrestClient.class.getDeclaredMethod("table", String.class,
            String.class, JSONArray.class, int.class, String.class)
            .getReturnType() == GatewayClient.Answer.class,
            "Postgrest table Answer");
        ok(dev.togo.rider.offlinemap.PostgrestClient.DATA_URL.endsWith("/neondb/rest/v1"),
            "Postgrest DATA_URL");

        // DataApiSource: interface + constants
        ok(dev.togo.rider.offlinemap.DataApiClient.class.getSuperclass() == Object.class,
            "DataApi superclass");
        dev.togo.rider.offlinemap.DataApiClient.class.getDeclaredConstructor(String.class);
        ok(true, "DataApi constructor (String)");
        for (String s : new String[] {"claimSupport", "courierState",
                "dayOpenIfNeeded", "deliver", "rpc", "setWorking",
                "shiftAck", "shiftEnd", "shiftStart", "state", "stopArrive",
                "warehouseReceive"}) {
            pub(dev.togo.rider.offlinemap.DataApiClient.class, s);
        }
        ok(dev.togo.rider.offlinemap.DataApiClient.class.getDeclaredMethod("state")
            .getReturnType() == DataApiClient.Outcome.class,
            "DataApi state Outcome");
        ok(dev.togo.rider.offlinemap.DataApiClient.class.getDeclaredMethod("deliver", String.class,
            long.class, long.class, String.class, double[].class,
            String.class).getReturnType() == DataApiClient.Outcome.class,
            "DataApi deliver Outcome");
        ok(dev.togo.rider.offlinemap.DataApiClient.class.getDeclaredMethod("dayOpenIfNeeded",
            Context.class).getReturnType() == DataApiClient.Outcome.class,
            "DataApi dayOpen Outcome");
        ok(dev.togo.rider.offlinemap.DataApiClient.ORIGIN.equals("https://localhost"),
            "DataApi ORIGIN");
        ok(dev.togo.rider.offlinemap.DataApiClient.PROFILE.equals("2024-01-01"), "DataApi PROFILE");
        ok(dev.togo.rider.offlinemap.DataApiClient.DATA_URL.equals(dev.togo.rider.offlinemap.PostgrestClient.DATA_URL),
            "DataApi DATA_URL matches Postgrest");

        // UpdatePartsSource: interface + pure helpers exercised for real
        ok(dev.togo.rider.offlinemap.UpdateParts.class.getSuperclass() == Object.class,
            "UpdateParts superclass");
        for (String s : new String[] {"download", "logLine", "partFile",
                "sha256"}) {
            pub(dev.togo.rider.offlinemap.UpdateParts.class, s);
        }
        ok(dev.togo.rider.offlinemap.UpdateParts.class.getDeclaredMethod("download",
            Context.class, String.class, java.util.List.class, long.class,
            String.class, File.class, File.class, Function5.class,
            Function1.class).getReturnType() == File.class,
            "UpdateParts download File");
        ok(dev.togo.rider.offlinemap.UpdateParts.TAG.equals("RiderUpdate"), "UpdateParts TAG");
        dev.togo.rider.offlinemap.UpdateParts parts = new dev.togo.rider.offlinemap
            .UpdateParts();
        ok(parts.logLine(2, "ok", 123L, "abc").equals(
            "update-part index=2 state=ok size=123 sha=abc"),
            "logLine format");
        ok(parts.partFile(new File("/tmp/x"), 3).getName()
            .equals("part03.bin"), "partFile name");
        ok(parts.partFile(new File("/tmp/x"), 12).getName()
            .equals("part12.bin"), "partFile name 12");
        File tmp = File.createTempFile("units18436", ".bin");
        Files.write(tmp.toPath(), "abc".getBytes(StandardCharsets.UTF_8));
        ok(parts.sha256(tmp).equals(
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad"),
            "sha256 abc");
        tmp.delete();
        ok(PartPlan.Action.KEEP != null, "PartPlan Action stub");
        System.out.println("Units18436Test OK " + n);
    }
}
