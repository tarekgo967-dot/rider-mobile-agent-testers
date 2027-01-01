import dev.togo.rider.offlinemap.AuthClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.source18419.AuthSource;
import dev.togo.rider.source18419.GatewaySource;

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
        ok(GatewaySource.class.getSuperclass() == Object.class,
            "Gateway superclass");
        GatewaySource.class.getDeclaredConstructor(String.class);
        ok(true, "Gateway constructor (String)");
        for (String s : new String[] {"leaderActionWrite", "mutate",
                "mutateRpc", "riderPost", "rpc", "setProfile",
                "setWorking", "shiftEnd", "state", "table"}) {
            pub(GatewaySource.class, s);
        }
        ok(GatewaySource.class.getDeclaredMethod("state")
            .getReturnType() == GatewayClient.Answer.class,
            "Gateway state Answer");
        ok(GatewaySource.class.getDeclaredMethod("table", String.class,
            String.class, JSONArray.class, int.class, String.class)
            .getReturnType() == GatewayClient.Answer.class,
            "Gateway table Answer");
        ok(GatewaySource.class.getDeclaredMethod("setProfile",
            String.class, String.class, String.class, double.class,
            boolean.class).getReturnType()
            == GatewayClient.Answer.class, "Gateway setProfile Answer");
        ok(GatewaySource.BASE.equals(
            "https://togo-change-gateway.menus-going.workers.dev"),
            "Gateway BASE");
        ok(GatewaySource.ORIGIN.equals("https://localhost"),
            "Gateway ORIGIN");
        // رفض rpc من غير شبكة: اسم مش في READS ولا WRITES
        GatewaySource gw = new GatewaySource("test-jwt");
        ok(!gw.rpc("not_a_read", new JSONObject()).getOk(),
            "Gateway rpc denied not-a-read");
        ok(!gw.mutateRpc("not_a_write", new JSONObject(), "k").getOk(),
            "Gateway mutateRpc denied not-a-write");
        JSONObject leaderArgs = new JSONObject().put("p",
            new JSONObject().put("kind", "wallet_summary"));
        ok(!gw.mutateRpc("leader_v2_action", leaderArgs, "k").getOk(),
            "Gateway mutateRpc denied read-kind-on-write");

        ok(AuthSource.class.getSuperclass() == Object.class,
            "Auth superclass");
        AuthSource.class.getDeclaredConstructor(Context.class);
        ok(true, "Auth constructor (Context)");
        for (String s : new String[] {"readIdentity", "rebuildCookie",
                "refreshIdentity", "refreshJwt", "signIn",
                "updateUser"}) {
            pub(AuthSource.class, s);
        }
        ok(AuthSource.class.getDeclaredMethod("signIn", String.class,
            String.class).getReturnType() == AuthClient.Result.class,
            "Auth signIn Result");
        ok(AuthSource.class.getDeclaredMethod("readIdentity",
            Context.class).getReturnType() == AuthClient.Identity.class,
            "Auth readIdentity Identity");
        ok(AuthSource.class.getDeclaredMethod("rebuildCookie",
            String.class).getReturnType() == boolean.class,
            "Auth rebuildCookie bool");
        ok(AuthSource.AUTH_URL.endsWith("/neondb/auth"), "Auth AUTH_URL");
        System.out.println("Units18435Test OK " + n);
    }
}
