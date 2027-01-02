import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.GatewayClient;

import android.content.Context;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import org.json.JSONArray;
import org.json.JSONObject;

public class Units18435Test {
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
        ok(dev.togo.rider.offlinemap.GatewayClient.class.getSuperclass() == Object.class,
            "Gateway superclass");
        dev.togo.rider.offlinemap.GatewayClient.class.getDeclaredConstructor(String.class);
        ok(true, "Gateway constructor (String)");
        for (String s : new String[] {"leaderActionWrite", "mutate",
                "mutateRpc", "riderPost", "rpc", "setProfile",
                "setWorking", "shiftEnd", "state", "table"}) {
            pub(dev.togo.rider.offlinemap.GatewayClient.class, s);
        }
        ok(dev.togo.rider.offlinemap.GatewayClient.class.getDeclaredMethod("state")
            .getReturnType() == GatewayClient.Answer.class,
            "Gateway state Answer");
        ok(dev.togo.rider.offlinemap.GatewayClient.class.getDeclaredMethod("table", String.class,
            String.class, JSONArray.class, int.class, String.class)
            .getReturnType() == GatewayClient.Answer.class,
            "Gateway table Answer");
        ok(dev.togo.rider.offlinemap.GatewayClient.class.getDeclaredMethod("setProfile",
            String.class, String.class, String.class, double.class,
            boolean.class).getReturnType()
            == GatewayClient.Answer.class, "Gateway setProfile Answer");
        ok(dev.togo.rider.offlinemap.GatewayClient.BASE.equals(
            "https://togo-change-gateway.menus-going.workers.dev"),
            "Gateway BASE");
        ok(dev.togo.rider.offlinemap.GatewayClient.ORIGIN.equals("https://localhost"),
            "Gateway ORIGIN");

        ok(dev.togo.rider.offlinemap.AuthClient.class.getSuperclass() == Object.class,
            "Auth superclass");
        dev.togo.rider.offlinemap.AuthClient.class.getDeclaredConstructor(Context.class);
        ok(true, "Auth constructor (Context)");
        for (String s : new String[] {"readIdentity", "rebuildCookie",
                "refreshIdentity", "refreshJwt", "signIn",
                "updateUser"}) {
            pub(dev.togo.rider.offlinemap.AuthClient.class, s);
        }
        ok(dev.togo.rider.offlinemap.AuthClient.class.getDeclaredMethod("signIn", String.class,
            String.class).getReturnType() == AuthClient.Result.class,
            "Auth signIn Result");
        ok(dev.togo.rider.offlinemap.AuthClient.class.getDeclaredMethod("readIdentity",
            Context.class).getReturnType() == AuthClient.Identity.class,
            "Auth readIdentity Identity");
        ok(dev.togo.rider.offlinemap.AuthClient.class.getDeclaredMethod("rebuildCookie",
            String.class).getReturnType() == boolean.class,
            "Auth rebuildCookie bool");
        ok(dev.togo.rider.offlinemap.AuthClient.AUTH_URL.endsWith("/neondb/auth"), "Auth AUTH_URL");
        System.out.println("Units18435Test OK " + n);
    }
}
