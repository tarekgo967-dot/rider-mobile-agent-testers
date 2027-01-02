import dev.togo.rider.offlinemap.Assignments;
import dev.togo.rider.offlinemap.MapDownload;
import dev.togo.rider.offlinemap.MapSheetOrder;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.PartPlan;
import dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.offlinemap.ReturnPoint;
import dev.togo.rider.offlinemap.RiderProfile;
import dev.togo.rider.offlinemap.ShiftCard;
import dev.togo.rider.offlinemap.UpdatePatch;
import dev.togo.rider.offlinemap.UpdateRelease;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.OrdersPage.Adjustment;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.Assignments.Result;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MapDownload.Result;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.MapSheetOrder.Facts;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.PartPlan.Part;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.ReturnPoint.Point;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.ShiftCard.Badge;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.ShiftCard.Model;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.ShiftCard.Orders;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.UpdateRelease;
import dev.togo.rider.source18419.dev.togo.rider.offlinemap.WalletPage.Summary;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Units18439Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static MapSheetOrder.Facts facts(boolean work, boolean brk,
            boolean shiftKnown, boolean hasData, boolean booting,
            boolean loadError, boolean membershipLag, boolean hasNextStop,
            int left, int done, boolean navReturn, boolean routeLockGap,
            boolean noLocationAll) {
        return new MapSheetOrder.Facts(work, brk, shiftKnown, hasData,
            booting, loadError, membershipLag, hasNextStop, left, done,
            navReturn, routeLockGap, noLocationAll);
    }

    public static void main(String[] args) throws Exception {
        // WalletPage$Summary data class
        List entries = Collections.emptyList();
        WalletPage.Summary s1 = new WalletPage.Summary("2027-01-01",
            "2027-01-31", 100L, 10L, 5L, 1L, 2L, 3L, 90L, 7L, 97L, 90L,
            85L, 12, 4L, "cash", 6L, entries);
        WalletPage.Summary s2 = new WalletPage.Summary("2027-01-01",
            "2027-01-31", 100L, 10L, 5L, 1L, 2L, 3L, 90L, 7L, 97L, 90L,
            85L, 12, 4L, "cash", 6L, entries);
        ok(s1.equals(s2) && s1.hashCode() == s2.hashCode(), "Summary eq/hash");
        ok(s1.component1().equals("2027-01-01") && s1.component14() == 12
            && s1.component18() == entries, "Summary components");
        ok(s1.toString().startsWith("Summary(from=2027-01-01, to=2027-01-31"
            + ", income=100"), "Summary toString");
        WalletPage.Summary s3 = dev.togo.rider.offlinemap.WalletPage.Summary.copy$default(s1, null,
            null, 200L, null, null, null, null, null, null, null, null, null,
            null, null, null, null, null, null, 0x3ffff & ~0x4, null);
        ok(s3.getIncome() == 200L && s3.getFrom().equals("2027-01-01"),
            "Summary copy$default");
        ok(new WalletPage.Summary().getEntries().isEmpty(), "Summary no-arg");
        boolean threw = false;
        try {
            new WalletPage.Summary(null, null, null, null, null, null, null,
                null, null, null, null, null, null, null, null, null, null,
                null);
        } catch (NullPointerException e) {
            threw = "entries".equals(e.getMessage());
        }
        ok(threw, "Summary entries check");

        // MapSheetOrder choose/source over Facts
        MapSheetOrder mso = MapSheetOrder.INSTANCE;
        ok(mso.choose(facts(true, true, true, true, false, false, false,
            false, 0, 0, false, false, false)) == MapSheetOrder.Card.BREAK,
            "choose BREAK");
        ok(mso.choose(facts(false, false, false, false, false, false, false,
            false, 0, 0, false, false, false))
            == MapSheetOrder.Card.NO_SHIFT_ASSIGNED, "choose NO_SHIFT");
        ok(mso.choose(facts(true, false, true, false, true, false, false,
            false, 0, 0, false, false, false)) == MapSheetOrder.Card.NONE,
            "choose NONE booting");
        ok(mso.choose(facts(true, false, true, false, false, true, false,
            false, 0, 0, false, false, false)) == MapSheetOrder.Card.NONE,
            "choose NONE loadError");
        ok(mso.choose(facts(false, false, true, true, false, false, false,
            false, 0, 0, false, false, false)) == MapSheetOrder.Card.SHIFT,
            "choose SHIFT");
        ok(mso.choose(facts(true, false, true, true, false, false, true,
            false, 0, 0, false, false, false))
            == MapSheetOrder.Card.PREPARING, "choose PREPARING");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            false, 3, 0, false, true, true))
            == MapSheetOrder.Card.NO_LOCATION, "choose NO_LOCATION all");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            false, 3, 0, false, true, false))
            == MapSheetOrder.Card.ORDER_LOCK_GAP, "choose LOCK_GAP");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            false, 3, 0, false, false, false))
            == MapSheetOrder.Card.NO_LOCATION, "choose NO_LOCATION left");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            false, 0, 0, true, false, false))
            == MapSheetOrder.Card.RETURN_POINT, "choose RETURN_POINT");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            false, 0, 2, false, false, false)) == MapSheetOrder.Card.DONE,
            "choose DONE");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            false, 0, 0, false, false, false))
            == MapSheetOrder.Card.NO_NEXT_ORDER, "choose NO_NEXT");
        ok(mso.choose(facts(true, false, true, true, false, false, false,
            true, 0, 0, false, false, false))
            == MapSheetOrder.Card.NEXT_STOP, "choose NEXT_STOP");
        ok(mso.source(MapSheetOrder.Card.BREAK).equals("index.html:2037")
            && mso.source(MapSheetOrder.Card.NEXT_STOP)
                .equals("index.html:2057")
            && mso.source(MapSheetOrder.Card.NO_NEXT_ORDER)
                .equals("index.html:2060")
            && mso.source(MapSheetOrder.Card.DONE).equals("index.html:2056"),
            "source mapping");
        MapSheetOrder.Facts f1 = facts(true, false, true, true, false, false,
            false, true, 1, 2, false, false, false);
        ok(dev.togo.rider.offlinemap.MapSheetOrder.Facts.copy$default(f1, false, false, false, false,
            false, false, false, false, 0, 0, false, false, false, 0x1fff,
            null).equals(f1), "Facts copy$default");
        ok(f1.toString().startsWith("Facts(work=true, brk=false"),
            "Facts toString");

        // UpdateRelease chunked/patchFrom + data behaviour
        UpdatePatch.Plan plan = new UpdatePatch.Plan(18419, "u", "s", 10L);
        UpdateRelease rel = new UpdateRelease(18439, "v", "apk", "sha", 99L,
            "base", Arrays.asList("p1"), Arrays.asList(plan));
        ok(rel.getChunked(), "chunked true");
        ok(!new UpdateRelease(1, "v", "a", "s", 1L, null,
            Arrays.asList("p"), Collections.emptyList()).getChunked(),
            "chunked no base");
        ok(!new UpdateRelease(1, "v", "a", "s", 1L, "base",
            Collections.emptyList(), Collections.emptyList()).getChunked(),
            "chunked no parts");
        ok(rel.patchFrom(18419) == plan && rel.patchFrom(1) == null,
            "patchFrom");
        ok(dev.togo.rider.offlinemap.UpdateRelease.copy$default(rel, 0, null, null, null, 0L,
            null, null, null, 0xff, null).equals(rel),
            "UpdateRelease copy$default");
        ok(rel.component1() == 18439 && rel.component5() == 99L
            && rel.toString().startsWith("UpdateRelease(versionCode=18439"),
            "UpdateRelease components/toString");

        // ProfileData
        ProfileData pd = new ProfileData("name", "0100", null, 18439L, 123L,
            10, 3, 5, null);
        ok(pd.getName().equals("name") && pd.component9() == null
            && pd.toString().startsWith("ProfileData(name=name, phone=0100"),
            "ProfileData");
        ok(dev.togo.rider.offlinemap.ProfileData.copy$default(pd, "n2", null, null, null, null,
            null, null, null, null, 0x1ff & ~0x1, null).getName()
            .equals("n2"), "ProfileData copy$default");

        // ReturnPoint$Point toJson
        ReturnPoint.Point pt = new ReturnPoint.Point("id1", 30.5, 31.25,
            "src", "queued", "t0", null, "t1");
        // android.jar JSONObject is stubbed on JVM; toJson body verified
        // against smali const-strings, presence checked here.
        ok(dev.togo.rider.offlinemap.ReturnPoint.Point.class.getDeclaredMethod("toJson") != null,
            "Point toJson present");
        ok(dev.togo.rider.offlinemap.ReturnPoint.Point.copy$default(pt, null, 0, 0, null, null, null,
            "after1", null, 0xff & ~0x40, null).getAfter().equals("after1"),
            "Point copy$default");
        ok(pt.equals(new ReturnPoint.Point("id1", 30.5, 31.25, "src",
            "queued", "t0", null, "t1")), "Point equals");

        // ShiftCard Model/Badge/Orders
        ShiftCard.Badge badge = new ShiftCard.Badge("txt", 1, 2, 3, true);
        ShiftCard.Orders orders = new ShiftCard.Orders(2,
            Arrays.asList("r1", "r2"));
        ShiftCard.Model model = new ShiftCard.Model("title", 9, "sub", badge,
            orders, "foot", true);
        ok(model.getBadge().equals(badge) && model.getOrders().getCount() == 2
            && model.component7(), "ShiftCard model");
        ok(dev.togo.rider.offlinemap.ShiftCard.Model.copy$default(model, null, 0, null, null, null,
            null, false, 0x7f, null).equals(model), "Model copy$default");
        ok(dev.togo.rider.offlinemap.ShiftCard.Badge.copy$default(badge, "t2", 0, 0, 0, false,
            0x1f & ~0x1, null).getText().equals("t2"), "Badge copy$default");
        ok(dev.togo.rider.offlinemap.ShiftCard.Orders.copy$default(orders, 5, null, 0x2, null)
            .getCount() == 5, "Orders copy$default");

        // Assignments$Result
        Assignments.Result ar = new Assignments.Result(
            Arrays.asList("o1"), 1, 2, 3, Collections.emptyList(),
            Collections.emptyList());
        ok(ar.getDropped() == 1 && ar.component6().isEmpty()
            && dev.togo.rider.offlinemap.Assignments.Result.copy$default(ar, null, 9, 0, 0, null,
                null, 0x3f & ~0x2, null).getDropped() == 9,
            "Assignments Result");

        // MapDownload$Result
        MapDownload.Result mr = new MapDownload.Result(true, 42L, "sha", 3,
            1, 2, "already");
        ok(mr.getOk() && mr.getBytes() == 42L
            && dev.togo.rider.offlinemap.MapDownload.Result.copy$default(mr, false, 0L, null, 0, 0,
                0, null, 0x7f, null).equals(mr), "MapDownload Result");

        // OrdersPage$Adjustment
        OrdersPage.Adjustment adj = new OrdersPage.Adjustment(true, "ref",
            "cust", "2027-01-01", "10", "-5");
        ok(adj.getSettlement() && adj.component4().equals("2027-01-01")
            && dev.togo.rider.offlinemap.OrdersPage.Adjustment.copy$default(adj, false, null, null, null,
                null, null, 0x3f, null).equals(adj), "Adjustment");

        // PartPlan logic + Part
        PartPlan pp = PartPlan.INSTANCE;
        PartPlan.Part part = new PartPlan.Part("p1", 100L, "ABC");
        ok(pp.action(part, 100L) == PartPlan.Action.KEEP
            && pp.action(part, 99L) == PartPlan.Action.FETCH
            && pp.action(new PartPlan.Part("z", 0L, "s"), 0L)
                == PartPlan.Action.FETCH, "PartPlan action");
        ok(pp.tempName(part).equals("p1.tmp"), "tempName");
        ok(pp.belongsToGeneration(5L, 5L) && !pp.belongsToGeneration(5L, 6L),
            "belongsToGeneration");
        Map present = new HashMap();
        present.put("p1", 100L);
        ok(pp.complete(Arrays.asList(part), present)
            && !pp.complete(Collections.emptyList(), present)
            && !pp.complete(Arrays.asList(part), new HashMap()),
            "complete");
        ok(pp.pending(Arrays.asList(part), new HashMap()).size() == 1
            && pp.pending(Arrays.asList(part), present).isEmpty(), "pending");
        Map hashes = new HashMap();
        hashes.put("p1", "abc");
        ok(pp.allHashesMatch(Arrays.asList(part), hashes)
            && pp.allHashesMatch(Collections.emptyList(), hashes)
            && !pp.allHashesMatch(Arrays.asList(part), new HashMap()),
            "allHashesMatch");
        ok(pp.progressText(0, 17, 150).endsWith("1 من 17 — 100%")
            && pp.progressText(99, 17, -5).endsWith("17 من 17 — 0%"),
            "progressText coerce");
        ok(pp.retryText(0, 3).endsWith("1 فشل، بنعيده")
            && pp.retryText(99, 3).endsWith("3 فشل، بنعيده"), "retryText");
        ok(dev.togo.rider.offlinemap.PartPlan.Part.copy$default(part, null, 200L, null, 0x5, null)
            .getSize() == 200L, "Part copy$default");

        // RiderProfile constants / null-context checks
        ok(RiderProfile.DEFAULT_NAME.equals("ToGo"), "DEFAULT_NAME");
        threw = false;
        try {
            RiderProfile.INSTANCE.name(null);
        } catch (NullPointerException e) {
            threw = "context".equals(e.getMessage());
        }
        ok(threw, "RiderProfile context check");

        System.out.println("Units18439Test OK " + n);
    }
}
