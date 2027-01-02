import dev.togo.rider.source18419.ApproachPolicySource;
import dev.togo.rider.source18419.ArrivalRuleSource;
import dev.togo.rider.source18419.LastKilometreSource;
import dev.togo.rider.source18419.NavVoicePlayerSource;
import dev.togo.rider.source18419.OffRouteGateSource;
import dev.togo.rider.source18419.ProgressPhraseObjectSource;
import dev.togo.rider.source18419.PromptPolicySource;
import dev.togo.rider.source18419.RerouteAlertSource;
import dev.togo.rider.source18419.SpokenOnceCompanionSource;
import dev.togo.rider.source18419.SpokenOnceSource;
import dev.togo.rider.source18419.VoiceDurationsSource;
import dev.togo.rider.source18419.VoiceQueueSource;
import dev.togo.rider.source18419.VoiceRulesSource;
import dev.togo.rider.offlinemap.nav.ArrivalRule;
import dev.togo.rider.offlinemap.nav.RerouteAlert;
import dev.togo.rider.offlinemap.nav.alert.LastKilometre;
import dev.togo.rider.offlinemap.nav.alert.OffRouteGate;
import dev.togo.rider.offlinemap.nav.alert.SpokenOnce;
import dev.togo.rider.offlinemap.nav.voice.ApproachPolicy;
import dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer;
import dev.togo.rider.offlinemap.nav.voice.ProgressPhrase;
import dev.togo.rider.offlinemap.nav.voice.PromptPolicy;
import dev.togo.rider.offlinemap.nav.voice.VoiceDurations;
import dev.togo.rider.offlinemap.nav.voice.VoiceQueue;
import dev.togo.rider.offlinemap.nav.voice.VoiceRules;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.source18419.*;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/** اختبار وحدات 18446: عنقود NavVoice+alert وبقايا VoiceCatalog
 * (NavVoicePlayer/ApproachPolicy/VoiceRules/RerouteAlert/
 * ProgressPhrase/OffRouteGate/PromptPolicy/VoiceQueue/
 * VoiceDurations/SpokenOnce/LastKilometre/ArrivalRule).
 * قيم ذهبية محسوبة من صيغ smali بمدخلات ثابتة؛ الصوت المسموع
 * فعليًا لا يثبت هنا ولا على المحاكي. */
public class Units18446Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    static void near(double a, double b, String name) {
        ok(Math.abs(a - b) <= 1e-9, name + " expected=" + b + " actual=" + a);
    }
    static void eq(Object a, Object b, String name) {
        ok(a == null ? b == null : a.equals(b),
           name + " expected=" + b + " actual=" + a);
    }

    public static void main(String[] args) throws Exception {
        // وراثة الغلافات وINSTANCE
        ok(VoiceRules.class.getSuperclass() == VoiceRulesSource.class, "VoiceRules wrapper");
        ok(ArrivalRule.class.getSuperclass() == ArrivalRuleSource.class, "ArrivalRule wrapper");
        ok(ProgressPhrase.class.getSuperclass() == ProgressPhraseObjectSource.class, "ProgressPhrase wrapper");
        ok(PromptPolicy.class.getSuperclass() == PromptPolicySource.class, "PromptPolicy wrapper");
        ok(RerouteAlert.class.getSuperclass() == RerouteAlertSource.class, "RerouteAlert wrapper");
        ok(VoiceDurations.class.getSuperclass() == VoiceDurationsSource.class, "VoiceDurations wrapper");
        ok(ApproachPolicy.class.getSuperclass() == ApproachPolicySource.class, "ApproachPolicy wrapper");
        ok(VoiceQueue.class.getSuperclass() == VoiceQueueSource.class, "VoiceQueue wrapper");
        ok(SpokenOnce.class.getSuperclass() == SpokenOnceSource.class, "SpokenOnce wrapper");
        ok(SpokenOnce.Companion.class.getSuperclass() == SpokenOnceCompanionSource.class, "SpokenOnce$Companion wrapper");
        ok(LastKilometre.class.getSuperclass() == LastKilometreSource.class, "LastKilometre wrapper");
        ok(OffRouteGate.class.getSuperclass() == OffRouteGateSource.class, "OffRouteGate wrapper");
        ok(NavVoicePlayer.class.getSuperclass() == NavVoicePlayerSource.class, "NavVoicePlayer wrapper");
        ok(VoiceRules.INSTANCE != null && PromptPolicy.INSTANCE != null
           && ProgressPhrase.INSTANCE != null && ArrivalRule.INSTANCE != null
           && RerouteAlert.INSTANCE != null && VoiceDurations.INSTANCE != null
           && SpokenOnce.Companion != null, "INSTANCEs");
        eq(NavVoicePlayer.TAG, "NavVoice", "TAG");

        // VoiceRules
        VoiceRules vr = VoiceRules.INSTANCE;
        near(VoiceRules.CLIP_SECONDS, 2.5, "CLIP_SECONDS");
        near(vr.leadMeters(0, 2.5), 60, "lead 0");
        near(vr.leadMeters(10, 2.5), 60, "lead floor");
        near(vr.leadMeters(20, 2.5), 100, "lead 20");
        near(vr.leadMeters(100, 2.5), 500, "lead cap");
        near(vr.leadMeters(Double.NaN, Double.NaN), 60, "lead NaN");
        near(vr.leadMeters(10, 10), 125, "lead clip10");
        near(VoiceRulesSource.leadMeters$default(vr, 20, 99, 2, null), 100, "lead$default mask2");
        ok(vr.level(60, 0, 2.5) == 3, "level 60");
        ok(vr.level(61, 0, 2.5) == 2, "level 61");
        ok(vr.level(220, 0, 2.5) == 2, "level 220");
        ok(vr.level(221, 0, 2.5) == 1, "level 221");
        ok(vr.level(520, 0, 2.5) == 1, "level 520");
        ok(vr.level(521, 0, 2.5) == 0, "level 521");
        ok(vr.level(-1, 0, 2.5) == 0, "level neg");
        ok(vr.level(Double.NaN, 0, 2.5) == 0, "level NaN");
        ok(vr.level(100, 20, 2.5) == 3, "level speed20 100");
        ok(vr.level(101, 20, 2.5) == 2, "level speed20 101");
        ok(VoiceRulesSource.level$default(vr, 60, 0, 99, 4, null) == 3, "level$default mask4");
        ok(!vr.earlyBandAllowed(100, 0, 2.5), "early 100/0");
        ok(vr.earlyBandAllowed(50, 0, 2.5), "early 50/0");
        ok(!vr.earlyBandAllowed(200, 20, 2.5), "early 200/20");
        ok(vr.earlyBandAllowed(140, 20, 2.5), "early 140/20");
        ok(VoiceRulesSource.earlyBandAllowed$default(vr, 50, 0, 99, 4, null), "early$default mask4");
        ok(vr.speakable(1, 0, false, false, 0, 0), "speakable basic");
        ok(!vr.speakable(1, 1, false, false, 0, 0), "speakable same level");
        ok(!vr.speakable(0, 0, false, false, 0, 0), "speakable level0");
        ok(!vr.speakable(2, 0, true, false, 0, 0), "speakable arrived");
        ok(!vr.speakable(2, 0, false, true, 0, 0), "speakable offRoute");
        ok(!vr.speakable(2, 0, false, false, -1, 0), "speakable fixAge neg");
        ok(vr.speakable(2, 0, false, false, 4000, 0), "speakable fixAge 4000 speed0");
        ok(!vr.speakable(2, 0, false, false, 4001, 0), "speakable fixAge 4001 speed0");
        ok(vr.speakable(2, 0, false, false, 3000, 10), "speakable fixAge 3000 speed10");
        ok(!vr.speakable(2, 0, false, false, 3001, 10), "speakable fixAge 3001 speed10");
        ok(vr.speakable(2, 0, false, false, 1500, 100), "speakable fixAge 1500 speed100");
        ok(!vr.speakable(2, 0, false, false, 1501, 100), "speakable fixAge 1501 speed100");
        eq(vr.spokenDistance(-1), "—", "spokenDistance neg");
        eq(vr.spokenDistance(Double.NaN), "—", "spokenDistance NaN");
        eq(vr.spokenDistance(0), "10 متر", "spokenDistance 0");
        eq(vr.spokenDistance(44), "40 متر", "spokenDistance 44");
        eq(vr.spokenDistance(99), "100 متر", "spokenDistance 99");
        eq(vr.spokenDistance(124), "100 متر", "spokenDistance 124");
        eq(vr.spokenDistance(126), "150 متر", "spokenDistance 126");
        eq(vr.spokenDistance(999), "1000 متر", "spokenDistance 999");
        eq(vr.spokenDistance(1000), "1.0 كيلومتر", "spokenDistance 1000");
        eq(vr.spokenDistance(1500), "1.5 كيلومتر", "spokenDistance 1500");
        eq(vr.spokenDistance(12500), "12.5 كيلومتر", "spokenDistance 12500");
        eq(vr.text(1, "انعطف", 100, false), "بعد 100 متر، انعطف", "text level1");
        eq(vr.text(2, "انعطف", 100, false), "بعد 100 متر، انعطف", "text level2");
        eq(vr.text(3, "انعطف", 100, false), "انعطف", "text level3");
        eq(vr.text(0, "انعطف", 100, false), "", "text level0");
        eq(vr.text(2, "انعطف", 100, true), "بعد 100 متر، ستصل إلى وجهتك", "text last level2");
        eq(vr.text(3, "انعطف", 100, true), "ستصل إلى وجهتك", "text last level3");
        eq(vr.startAnnouncement("عميل"), "بدأ التوجيه إلى عميل", "startAnnouncement");
        eq(vr.lastKilometreAnnouncement(), "باقي كيلومتر واحد على العميل", "lastKilometreAnnouncement");

        // ArrivalRule
        ArrivalRule ar = ArrivalRule.INSTANCE;
        near(ArrivalRule.MAX_METERS, 120, "MAX_METERS");
        near(ArrivalRule.MIN_METERS, 35, "MIN_METERS");
        near(ar.limit(0), 35, "limit 0");
        near(ar.limit(10), 40, "limit 10");
        near(ar.limit(30), 120, "limit 30");
        near(ar.limit(100), 120, "limit cap");
        near(ar.limit(Double.NaN), 35, "limit NaN");
        near(ar.limit(-5), 35, "limit neg");
        ok(ar.justArrived(35, 0, false), "justArrived 35");
        ok(!ar.justArrived(36, 0, false), "justArrived 36");
        ok(!ar.justArrived(10, 0, true), "justArrived was");
        ok(!ar.justArrived(-1, 0, false), "justArrived neg");
        ok(!ar.justArrived(Double.NaN, 0, false), "justArrived NaN");
        ok(ar.justArrived(100, 30, false), "justArrived speed30");

        // ProgressPhrase
        ProgressPhrase pp = ProgressPhrase.INSTANCE;
        ok(pp.format(35) == null, "phrase 35 null");
        ok(pp.format(0) == null, "phrase 0 null");
        ok(pp.format(Double.NaN) == null, "phrase NaN null");
        ok(pp.format(999901) == null, "phrase too far null");
        eq(pp.format(36).getKeys(),
           Arrays.asList("progress_prefix", "progress_n40", "progress_mplural"),
           "phrase 36 keys");
        near(pp.format(36).getRoundedMeters(), 40, "phrase 36 rounded");
        eq(pp.format(100).getKeys(), Collections.singletonList("d100"), "phrase 100 d100");
        eq(pp.format(95).getKeys(), Collections.singletonList("d100"), "phrase 95 d100");
        eq(pp.format(106).getKeys(),
           Arrays.asList("progress_prefix", "progress_n10", "progress_mplural"),
           "phrase 106 keys");
        eq(pp.format(250).getKeys(),
           Arrays.asList("progress_prefix", "progress_n200", "progress_n50", "progress_mplural"),
           "phrase 250 keys");
        eq(pp.format(500).getKeys(),
           Arrays.asList("progress_prefix", "progress_n500", "progress_mplural"),
           "phrase 500 keys");
        eq(pp.format(1000).getKeys(),
           Arrays.asList("progress_prefix", "progress_km1"), "phrase 1000 keys");
        eq(pp.format(2000).getKeys(),
           Arrays.asList("progress_prefix", "progress_km2"), "phrase 2000 keys");
        eq(pp.format(3000).getKeys(),
           Arrays.asList("progress_prefix", "progress_n3", "progress_kmplural"),
           "phrase 3000 keys");
        eq(pp.format(11000).getKeys(),
           Arrays.asList("progress_prefix", "progress_n11", "progress_kmplural"),
           "phrase 11000 keys");
        eq(pp.format(1100).getKeys(),
           Arrays.asList("progress_prefix", "progress_n1", "progress_point",
                         "progress_n1", "progress_kmplural"),
           "phrase 1100 keys");
        eq(pp.format(1500).getKeys(),
           Arrays.asList("progress_prefix", "progress_n1", "progress_kmplural",
                         "progress_n500", "progress_mplural"),
           "phrase 1500 keys");
        near(pp.format(1500).getRoundedMeters(), 1500, "phrase 1500 rounded");
        eq(pp.format(999900).getKeys(),
           Arrays.asList("progress_prefix", "progress_n900", "progress_n9",
                         "progress_n90", "progress_kmplural", "progress_n900",
                         "progress_mplural"),
           "phrase 999900 keys");

        // PromptPolicy
        PromptPolicy pr = PromptPolicy.INSTANCE;
        ok(PromptPolicy.BAND_1 == 1 && PromptPolicy.BAND_2 == 2
           && PromptPolicy.BAND_3 == 3 && PromptPolicy.NONE == 0, "bands");
        pr.setLeadMeters(45);
        near(pr.getLeadMeters(), 45, "leadMeters default set");
        ok(pr.level(45) == 3, "prompt level 45");
        ok(pr.level(46) == 2, "prompt level 46");
        ok(pr.level(220) == 2, "prompt level 220");
        ok(pr.level(221) == 1, "prompt level 221");
        ok(pr.level(520) == 1, "prompt level 520");
        ok(pr.level(521) == 0, "prompt level 521");
        ok(pr.level(-1) == 0 && pr.level(Double.NaN) == 0, "prompt level invalid");
        pr.setLeadMeters(100);
        ok(pr.level(100) == 3 && pr.level(101) == 2, "prompt level lead100");
        pr.setLeadMeters(45);
        ok(pr.fixValid(0, 0, true), "fixValid 0");
        ok(pr.fixValid(5000, 50, true), "fixValid edge");
        ok(!pr.fixValid(5001, 10, true), "fixValid age");
        ok(!pr.fixValid(-1, 10, true), "fixValid age neg");
        ok(!pr.fixValid(0, 51, true), "fixValid accuracy");
        ok(!pr.fixValid(0, Double.NaN, true), "fixValid accuracy NaN");
        ok(!pr.fixValid(0, 10, false), "fixValid no fix");
        PromptPolicy.Prompt prompt = pr.offer("r", "s", 1000, 600, 1000, 0, 10, true);
        ok(prompt != null && prompt.getLevel() == 1, "prompt offer level1");
        near(prompt.getAtMeters(), 1000, "prompt offer atMeters");
        ok(pr.offer("r", "s", 1000, 400, 1000, 0, 10, true) == null, "prompt offer level0");
        ok(pr.offer("r", "s", 1000, 600, 1000, 9999, 10, true) == null, "prompt offer bad fix");
        ok(pr.canPlay(prompt, "r", "s", 600, 6000, 0, 10, true), "prompt canPlay edge 5000");
        ok(!pr.canPlay(prompt, "r", "s", 600, 6001, 0, 10, true), "prompt canPlay stale");
        ok(pr.canPlay(prompt, "r", "s", 500, 2000, 0, 10, true), "prompt canPlay pos500");
        ok(!pr.canPlay(prompt, "r", "s", 800, 2000, 0, 10, true), "prompt canPlay level changed");
        ok(!pr.canPlay(prompt, "x", "s", 600, 2000, 0, 10, true), "prompt canPlay route");
        ok(!pr.canPlay(null, "r", "s", 600, 2000, 0, 10, true), "prompt canPlay null");

        // ApproachPolicy
        ApproachPolicy ap = new ApproachPolicy();
        ok(ap.offer("leg", 500, 0, true, true, false) == null, "approach offer before start");
        ap.startLeg("leg", 1000);
        eq(ap.legId(), "leg", "approach legId");
        near(ap.initialMeters(), 1000, "approach initial");
        ok(ap.quarter(1000) == 0, "quarter 1000");
        ok(ap.quarter(750) == 1, "quarter 750");
        ok(ap.quarter(500) == 2, "quarter 500");
        ok(ap.quarter(250) == 3, "quarter 250");
        ok(ap.quarter(0) == 3, "quarter 0 coerce");
        ApproachPolicy.Offer offer = ap.offer("leg", 750, 1000, true, true, false);
        ok(offer != null && offer.getQuarter() == 1 && offer.getRemainingMeters() == 750,
           "approach offer q1");
        ok(ap.canPlay(offer, "leg", 750, 6000, true, true, false), "approach canPlay edge");
        ok(!ap.canPlay(offer, "leg", 750, 6001, true, true, false), "approach canPlay stale");
        ok(ap.commit(offer, "leg", 750, 2000, true, true, false), "approach commit q1");
        ok(ap.spokenQuarter() == 1, "approach spoken 1");
        ok(ap.offer("leg", 750, 3000, true, true, false) == null, "approach offer same quarter");
        ApproachPolicy.Offer offer2 = ap.offer("leg", 500, 3000, true, true, false);
        ok(offer2 != null && offer2.getQuarter() == 2, "approach offer q2");
        ok(!ap.canPlay(offer2, "leg", 600, 4000, true, true, false), "approach canPlay quarter changed");
        ok(ap.commit(offer2, "leg", 500, 4000, true, true, false), "approach commit q2");
        ok(ap.offer("leg", 250, 5000, true, true, true) == null, "approach offer arrived");
        ok(ap.offer("leg", 250, 5000, false, true, false) == null, "approach offer off route");
        ok(ap.offer("leg", 250, 5000, true, false, false) == null, "approach offer not moving");
        ok(ap.offer("leg", 35, 5000, true, true, false) == null, "approach offer 35");
        ok(ap.offer("leg", 36, 5000, true, true, false) != null, "approach offer 36");
        ap.startLeg("leg", 2000);
        near(ap.initialMeters(), 1000, "approach startLeg same leg no reset");
        ap.finishLeg("other");
        eq(ap.legId(), "leg", "approach finishLeg other");
        ap.finishLeg("leg");
        ok(ap.legId() == null && ap.initialMeters() == 0 && ap.spokenQuarter() == 0,
           "approach finishLeg");
        ok(!ap.canPlay(offer2, "leg", 500, 4000, true, true, false), "approach epoch mismatch");
        ap.restore("leg2", 2000, 2);
        eq(ap.legId(), "leg2", "approach restore leg");
        ok(ap.spokenQuarter() == 2, "approach restore spoken");
        ok(ap.offer("leg2", 1000, 0, true, true, false) == null, "approach restore offer q2");
        ok(ap.offer("leg2", 500, 0, true, true, false) != null, "approach restore offer q3");
        ap.restore("leg3", 1000, 4);
        eq(ap.legId(), "leg2", "approach restore invalid quarter");
        ap.restore(null, 1000, 1);
        eq(ap.legId(), "leg2", "approach restore null");
        for (String m : new String[]{"startLeg", "quarter", "offer", "canPlay",
                "commit", "finishLeg", "legId", "initialMeters",
                "spokenQuarter", "restore"}) {
            boolean sync = false;
            for (java.lang.reflect.Method mm : ApproachPolicySource.class.getDeclaredMethods()) {
                if (mm.getName().equals(m)) sync = Modifier.isSynchronized(mm.getModifiers());
            }
            ok(sync, "approach synchronized " + m);
        }

        // VoiceQueue
        VoiceQueue q = new VoiceQueue();
        eq(q.submit("a", false), "a", "queue submit a");
        eq(q.current(), "a", "queue current a");
        ok(q.isPlaying(), "queue isPlaying");
        ok(q.submit("b", false) == null, "queue submit b pending");
        eq(q.pending(), Collections.singletonList("b"), "queue pending b");
        ok(q.submit("c", true) == null, "queue submit c replace");
        eq(q.pending(), Collections.singletonList("c"), "queue pending c");
        eq(q.finished(), "c", "queue finished -> c");
        ok(q.failed("x") == null, "queue failed unknown");
        eq(q.current(), "c", "queue current still c");
        ok(q.submit("d", false) == null, "queue submit d pending");
        ok(q.failed("d") == null, "queue failed pending d");
        ok(q.pending().isEmpty(), "queue pending empty after failed");
        ok(q.finished() == null && q.current() == null && !q.isPlaying(), "queue drained");
        ok(q.submit("", false) == null && q.current() == null, "queue submit empty");
        VoiceQueue q2 = new VoiceQueue(2);
        q2.submit("a", false); q2.submit("b", false); q2.submit("c", false);
        ok(q2.submit("d", false) == null, "queue capacity reject");
        eq(q2.pending(), Arrays.asList("b", "c"), "queue capacity pending");
        q2.dropPending(new Function1() {
            public Object invoke(Object o) { return Boolean.valueOf(!"b".equals(o)); }
        });
        eq(q2.pending(), Collections.singletonList("c"), "queue dropPending");
        q2.clear();
        ok(q2.current() == null && q2.pending().isEmpty(), "queue clear");
        eq(VoiceQueueSource.submit$default(q2, "z", true, 2, null), "z", "queue submit$default mask2");
        ok(VoiceQueueSource.class.getMethod("current") != null, "queue current() name");

        // SpokenOnce
        SpokenOnce so = new SpokenOnce(2);
        ok(so.trySpeak("a"), "spoken try a");
        ok(!so.trySpeak("a"), "spoken try a again");
        ok(so.canSpeak("b"), "spoken can b");
        so.commit("b");
        so.commit("c");
        ok(so.size() == 2 && so.canSpeak("a"), "spoken evict oldest");
        so.commit("x1");
        so.forget("x");
        ok(so.size() == 1, "spoken forget prefix");
        so.clear();
        ok(so.size() == 0 && so.canSpeak("c"), "spoken clear");
        eq(SpokenOnce.Companion.key("r", "s", 2), "r|s|2", "spoken companion key");
        SpokenOnce soDef = new SpokenOnce(0, 1, null);
        for (int i = 0; i < 65; i++) soDef.commit("k" + i);
        ok(soDef.size() == 64, "spoken default capacity 64");

        // LastKilometre
        LastKilometre lk = new LastKilometre();
        ok(lk.update("k", 1001, false) == false, "lastkm 1001");
        ok(lk.update("k", 0, false) == false, "lastkm 0");
        ok(lk.update("k", Double.NaN, false) == false, "lastkm NaN");
        ok(lk.update("k", 500, true) == false && !lk.hasSpoken(), "lastkm arrived");
        ok(lk.update("k", 1000, false), "lastkm 1000 fires");
        ok(lk.hasSpoken(), "lastkm hasSpoken");
        ok(!lk.update("k", 500, false), "lastkm once");
        lk.reset("k");
        ok(!lk.hasSpoken(), "lastkm reset");
        ok(lk.update("k2", 500, false), "lastkm new key fires");
        LastKilometre lk100 = new LastKilometre(100);
        ok(!lk100.update("k", 101, false) && lk100.update("k", 100, false),
           "lastkm custom threshold");
        ok(LastKilometreSource.class.getMethod("hasSpoken") != null, "lastkm hasSpoken() name");

        // OffRouteGate
        OffRouteGate og = new OffRouteGate();
        near(og.tolerance(0), 35, "tolerance 0");
        near(og.tolerance(10), 35, "tolerance 10");
        near(og.tolerance(40), 60, "tolerance 40");
        near(og.tolerance(100), 80, "tolerance cap");
        near(og.tolerance(Double.NaN), 35, "tolerance NaN");
        near(og.tolerance(-5), 35, "tolerance neg");
        ok(!og.update(100, 10, 500, 5.0, 0) && og.offCount() == 1 && og.isOff(),
           "offroute count1");
        ok(!og.update(100, 10, 500, 5.0, 100) && og.offCount() == 2, "offroute count2");
        ok(og.update(100, 10, 500, 5.0, 200) && og.offCount() == 0, "offroute fires");
        og.update(100, 10, 500, 5.0, 300);
        og.update(100, 10, 500, 5.0, 400);
        ok(!og.update(100, 10, 500, 5.0, 500) && og.offCount() == 3,
           "offroute min interval holds");
        ok(og.update(100, 10, 500, 5.0, 20000), "offroute after interval");
        og.update(100, 10, 500, 5.0, 21000);
        ok(!og.update(30, 10, 500, 5.0, 21100) && og.offCount() == 0,
           "offroute within tolerance resets");
        og.update(100, 10, 500, 5.0, 21200);
        ok(!og.update(100, 10, 500, null, 21300) && og.offCount() == 0,
           "offroute null speed resets");
        og.update(100, 10, 500, 5.0, 21400);
        ok(!og.update(100, 10, 500, 1.0, 21500) && og.offCount() == 0,
           "offroute slow resets");
        og.update(100, 10, 500, 5.0, 21600);
        ok(!og.update(100, 10, 60, 5.0, 21700) && og.offCount() == 0,
           "offroute remaining 60 resets");
        og.update(100, 10, 500, 5.0, 21800);
        ok(!og.update(100, 10, Double.NaN, 5.0, 21900) && og.offCount() == 0,
           "offroute remaining NaN resets");
        og.update(100, 10, 500, 5.0, 22000);
        og.markReroute(23000);
        ok(og.offCount() == 0 && !og.isOff(), "offroute markReroute");
        og.update(100, 10, 500, 5.0, 24000);
        og.reset();
        ok(og.offCount() == 0, "offroute reset");
        ok(OffRouteGateSource.class.getMethod("offCount") != null, "offroute offCount() name");

        // RerouteAlert
        RerouteAlert ra = RerouteAlert.INSTANCE;
        List oldPts = Arrays.asList(new LatLng(30.0, 31.0), new LatLng(30.001, 31.0));
        List samePts = Arrays.asList(new LatLng(30.0, 31.0), new LatLng(30.001, 31.0));
        List newPts = Arrays.asList(new LatLng(30.0, 31.00001), new LatLng(30.001, 31.0));
        ok(!ra.changed(oldPts, samePts), "reroute same");
        ok(ra.changed(oldPts, newPts), "reroute changed");
        ok(!ra.changed(null, newPts) && !ra.changed(oldPts, null), "reroute null");
        ok(!ra.changed(Collections.singletonList(new LatLng(30, 31)), newPts),
           "reroute size1");
        ok(ra.eligible("deviation", true, false, oldPts, newPts), "reroute eligible");
        ok(!ra.eligible("other", true, false, oldPts, newPts), "reroute eligible reason");
        ok(!ra.eligible("deviation", false, false, oldPts, newPts), "reroute eligible wasOn");
        ok(!ra.eligible("deviation", true, true, oldPts, newPts), "reroute eligible fallback");
        ok(!ra.eligible("deviation", true, false, oldPts, samePts), "reroute eligible same");

        // VoiceDurations / NavVoicePlayer: توقيعات فقط (Context حقيقي على الجهاز)
        ok(VoiceDurationsSource.class.getMethod("load", android.content.Context.class) != null,
           "durations load sig");
        ok(VoiceDurationsSource.class.getMethod("seconds", android.content.Context.class,
           String.class) != null, "durations seconds sig");
        ok(VoiceDurationsSource.class.getMethod("phraseSeconds", android.content.Context.class,
           List.class) != null, "durations phraseSeconds sig");
        ok(Modifier.isVolatile(VoiceDurationsSource.class.getDeclaredField("table")
           .getModifiers()), "durations table volatile");
        boolean npe = false;
        try { VoiceDurations.INSTANCE.load(null); }
        catch (NullPointerException e) { npe = "context".equals(e.getMessage()); }
        ok(npe, "durations load null context");
        ok(NavVoicePlayerSource.class.getMethod("say", List.class, boolean.class) != null,
           "navvoice say List sig");
        ok(NavVoicePlayerSource.class.getMethod("say", String[].class, boolean.class) != null,
           "navvoice say array sig");
        ok(NavVoicePlayerSource.class.getMethod("say$default", NavVoicePlayer.class,
           List.class, boolean.class, int.class, Object.class) != null,
           "navvoice say$default List sig");
        ok(NavVoicePlayerSource.class.getMethod("say$default", NavVoicePlayer.class,
           String[].class, boolean.class, int.class, Object.class) != null,
           "navvoice say$default array sig");
        ok(NavVoicePlayerSource.class.getMethod("getMuted") != null
           && NavVoicePlayerSource.class.getMethod("setMuted", boolean.class) != null
           && NavVoicePlayerSource.class.getMethod("isSpeaking") != null
           && NavVoicePlayerSource.class.getMethod("release") != null
           && NavVoicePlayerSource.class.getMethod("stop101") != null,
           "navvoice public sigs");
        ok(NavVoicePlayer.class.getConstructor(android.content.Context.class, String.class) != null,
           "navvoice ctor sig");

        System.out.println("Units18446Test OK " + n + " checks");
    }
}
