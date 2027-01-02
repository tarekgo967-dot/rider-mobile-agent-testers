import dev.togo.rider.offlinemap.MapDownload;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MapDownload;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.NavState;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.OrdersPage.Order;

import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

import okhttp3.OkHttpClient;

public class Units18438Test {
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
    static String hex(byte[] bytes) throws Exception {
        StringBuilder out = new StringBuilder();
        for (byte b : bytes) {
            out.append(String.format("%02x",
                new Object[] { Byte.valueOf(b) }));
        }
        return out.toString();
    }

    public static void main(String[] args) throws Exception {
        for (String s : new String[] {"download", "partFile", "sha256",
                "shaOrEmpty"}) {
            pub(dev.togo.rider.offlinemap.MapDownload.class, s);
        }
        pub(dev.togo.rider.offlinemap.nav.NavState.class, "copy");
        pub(dev.togo.rider.offlinemap.OrdersPage.Order.class, "copy");
        ok(MapDownload.TAG.equals("RiderMap"), "TAG");

        File dir = Files.createTempDirectory("md138").toFile();
        MapDownload md = MapDownload.INSTANCE;
        ok(md.partFile(dir, 3).getName().equals("part03.bin"), "partFile");
        ok(md.partFile(dir, 12).getName().equals("part12.bin"), "partFile12");
        File f = new File(dir, "x.bin");
        Files.write(f.toPath(), "abc".getBytes(StandardCharsets.UTF_8));
        String sha = hex(MessageDigest.getInstance("SHA-256")
            .digest("abc".getBytes(StandardCharsets.UTF_8)));
        ok(md.sha256(f).equals(sha), "sha256");
        ok(md.shaOrEmpty(f).equals(sha), "shaOrEmpty");
        ok(md.shaOrEmpty(new File(dir, "nope")).equals(""), "shaOrEmpty missing");

        final List logs = new ArrayList();
        Function1 onLog = new Function1() {
            @Override public Object invoke(Object it) {
                logs.add(it); return Unit.INSTANCE;
            }
        };
        final List progress = new ArrayList();
        Function3 onProgress = new Function3() {
            @Override public Object invoke(Object a, Object b, Object c) {
                progress.add(a + "/" + b + "/" + c); return Unit.INSTANCE;
            }
        };
        // manifest-incomplete: empty parts / blank sha
        MapDownload.Result r = md.download("https://x/", Collections.emptyList(),
            10L, sha, dir, f, new OkHttpClient(), onProgress, onLog);
        ok(!r.getOk() && r.getReason().equals("manifest-incomplete"),
            "manifest empty");
        List parts = Arrays.asList(new PartPlan.Part("p1", 3L, sha));
        r = md.download("https://x/", parts, 3L, "  ", dir, f,
            new OkHttpClient(), onProgress, onLog);
        ok(!r.getOk() && r.getReason().equals("manifest-incomplete"),
            "manifest blank");
        // already-on-disk (case-insensitive sha)
        r = md.download("https://x/", parts, 3L, sha.toUpperCase(), dir, f,
            new OkHttpClient(), onProgress, onLog);
        ok(r.getOk() && r.getReason().equals("already") && r.getBytes() == 3L
            && r.getSha256().equals(sha), "already");
        ok(logs.toString().contains("map-download-shared"), "already log");
        ok(progress.contains("1/1/100"), "already progress");
        // download$default with default client/progress/log
        r = dev.togo.rider.offlinemap.MapDownload.download$default(md, "https://x/", parts, 3L,
            sha, dir, f, null, null, null, 0x1c0, null);
        ok(r.getOk() && r.getReason().equals("already"), "download$default");
        // assemble via reflection: two parts on disk
        File partsDir = new File(dir, "parts"); partsDir.mkdirs();
        Files.write(md.partFile(partsDir, 1).toPath(),
            "ab".getBytes(StandardCharsets.UTF_8));
        Files.write(md.partFile(partsDir, 2).toPath(),
            "c".getBytes(StandardCharsets.UTF_8));
        List two = Arrays.asList(new PartPlan.Part("a", 2L, ""),
            new PartPlan.Part("b", 1L, ""));
        Method assemble = dev.togo.rider.offlinemap.MapDownload.class.getDeclaredMethod(
            "assemble", List.class, File.class, File.class, long.class,
            String.class, Function3.class, Function1.class);
        assemble.setAccessible(true);
        File target = new File(dir, "out.bin");
        Pair pair = (Pair) assemble.invoke(md, two, partsDir, target, 3L,
            sha, onProgress, onLog);
        ok(pair != null && ((Number) pair.getFirst()).longValue() == 3L
            && pair.getSecond().equals(sha), "assemble ok");
        ok(new String(Files.readAllBytes(target.toPath()),
            StandardCharsets.UTF_8).equals("abc"), "assemble bytes");
        ok(logs.toString().contains("map-assemble-ok"), "assemble log");
        // assemble mismatch deletes .new and returns null
        pair = (Pair) assemble.invoke(md, two, partsDir, target, 99L,
            sha, onProgress, onLog);
        ok(pair == null && logs.toString().contains("map-assemble-mismatch"),
            "assemble mismatch");
        ok(!new File(dir, "out.bin.new").exists(), "assemble mismatch cleanup");
        // assemble missing part blocked
        md.partFile(partsDir, 2).delete();
        pair = (Pair) assemble.invoke(md, two, partsDir, target, 3L,
            sha, onProgress, onLog);
        ok(pair == null
            && logs.toString().contains("map-assemble-blocked missing=2"),
            "assemble blocked");

        // NavState data class behaviour
        NavState a = new NavState(true, false, 12.5, null, null, Double.NaN,
            "st", null, Arrays.asList("x"), "5", "0", false, true, false,
            "cust", Collections.emptyList(), 30.0, 31.0, null, true, 90.0);
        NavState b = new NavState(true, false, 12.5, null, null, Double.NaN,
            "st", null, Arrays.asList("x"), "5", "0", false, true, false,
            "cust", Collections.emptyList(), 30.0, 31.0, null, true, 90.0);
        ok(a.equals(b) && a.hashCode() == b.hashCode(), "NavState equals/hash");
        ok(a.component1() && a.component7().equals("st")
            && a.component21() == 90.0, "NavState components");
        ok(a.toString().startsWith("NavState(hasRoute=true, fallback=false, "
            + "distanceToManeuver=12.5"), "NavState toString");
        NavState c = a.copy(false, false, 1.0, null, null, 2.0, "s2", null,
            Collections.emptyList(), null, "3", true, false, true, null,
            Collections.emptyList(), 0.0, 0.0, Double.valueOf(1.0), false,
            0.0);
        ok(!c.getHasRoute() && c.getStatus().equals("s2")
            && !c.equals(a), "NavState copy");
        NavState d = dev.togo.rider.offlinemap.nav.NavState.copy$default(a, false, false, 0.0, null,
            null, 0.0, null, null, null, null, null, false, false, false,
            null, null, 0.0, 0.0, null, false, 0.0, 0x1fffff, null);
        ok(d.equals(a), "NavState copy$default all kept");
        NavState e = dev.togo.rider.offlinemap.nav.NavState.copy$default(a, false, false, 0.0, null,
            null, 0.0, "new", null, null, null, null, false, false, false,
            null, null, 0.0, 0.0, null, false, 0.0, 0x1fffff & ~0x40, null);
        ok(e.getStatus().equals("new") && e.getHasRoute(),
            "NavState copy$default one changed");
        ok(new NavState().getSpeedText().equals("0")
            && new NavState().getAltLabels().isEmpty(), "NavState defaults stub");

        // Order data class behaviour
        OrdersPage.Order o1 = new OrdersPage.Order("id1", "name", "ref",
            "zone", "addr", "due", "fee", false, "kind", Double.valueOf(30.0),
            Double.valueOf(31.0), "zc", "ls", "nb", "bld", "apt", "det",
            "0100", Long.valueOf(500L), "cash", null, false,
            Long.valueOf(2L), "doneAt");
        OrdersPage.Order o2 = new OrdersPage.Order("id1", "name", "ref",
            "zone", "addr", "due", "fee", false, "kind", Double.valueOf(30.0),
            Double.valueOf(31.0), "zc", "ls", "nb", "bld", "apt", "det",
            "0100", Long.valueOf(500L), "cash", null, false,
            Long.valueOf(2L), "doneAt");
        ok(o1.equals(o2) && o1.hashCode() == o2.hashCode(), "Order equals/hash");
        ok(o1.component1().equals("id1") && o1.component24().equals("doneAt"),
            "Order components");
        ok(o1.toString().startsWith("Order(id=id1, customerName=name"),
            "Order toString");
        o1.invoiceNo = "INV9"; o1.setDeliveryDate("2027-01-02");
        o1.adminNote91 = "note";
        ok(o1.getInvoiceNo().equals("INV9")
            && o1.getDeliveryDate().equals("2027-01-02")
            && o1.adminNote91.equals("note"), "Order mutable fields");
        OrdersPage.Order o3 = dev.togo.rider.offlinemap.OrdersPage.Order.copy$default(o1, null, null, null,
            null, null, null, null, true, null, null, null, null, null, null,
            null, null, null, null, null, null, null, false, null, null,
            0xffffff & ~0x80, null);
        ok(o3.getDone() && o3.getId().equals("id1")
            && o3.invoiceNo == null, "Order copy$default");
        boolean threw = false;
        try {
            new OrdersPage.Order(null, null, null, null, null, null, null,
                false, null, null, null, null, null, null, null, null, null,
                null, null, null, null, false, null, null);
        } catch (NullPointerException ex) {
            threw = "id".equals(ex.getMessage());
        }
        ok(threw, "Order id checkNotNull");

        System.out.println("Units18438Test OK " + n);
    }
}
