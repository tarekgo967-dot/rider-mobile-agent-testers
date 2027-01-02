package dev.togo.rider.offlinemap.routing;

import btools.router.OsmNodeNamed;
import btools.router.OsmPathElement;
import btools.router.OsmTrack;
import btools.router.RoutingContext;
import btools.router.RoutingEngine;
import btools.router.RoutingParamCollector;
import btools.router.VoiceHint;
import btools.router.VoiceHintList;
import dev.togo.rider.offlinemap.routing.LatLng;
import dev.togo.rider.offlinemap.routing.RouteBuilder;
import dev.togo.rider.source18419.*;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class BrouterEngine {

    private final File profileFile;
    private final File segmentsDir;
    private final File workDir;

    public BrouterEngine(File workDir) {
        Intrinsics.checkNotNullParameter(workDir, "workDir");
        this.workDir = workDir;
        this.segmentsDir = new File(workDir, "segments4");
        this.profileFile = new File(workDir, "profiles2/car-eco.brf");
    }

        public final boolean isReady() {
        File[] listFiles;
        return this.segmentsDir.isDirectory() && (listFiles = this.segmentsDir.listFiles(new FileFilter() { // from class: dev.togo.rider.offlinemap.routing.BrouterEngine$$ExternalSyntheticLambda1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                boolean isReady$lambda$0;
                isReady$lambda$0 = isReady$lambda$0(file);
                return isReady$lambda$0;
            }
        })) != null && listFiles.length != 0 && this.profileFile.isFile();
    }

        public static final boolean isReady$lambda$0(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".rd5", false, 2, (Object) null);
    }

    public static /* synthetic */ BrouterEngine.Result route$default(BrouterEngine brouterEngine, LatLng latLng, LatLng latLng2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 15000;
        }
        return brouterEngine.route(latLng, latLng2, j);
    }

    public final BrouterEngine.Result route(LatLng from, LatLng to, long timeoutMs) {
        BrouterEngine.Result ok;
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (!isReady()) {
            if (this.segmentsDir.isDirectory()) {
                File[] listFiles = this.segmentsDir.listFiles(new FileFilter() { // from class: dev.togo.rider.offlinemap.routing.BrouterEngine$$ExternalSyntheticLambda0
                    @Override // java.io.FileFilter
                    public final boolean accept(File file) {
                        boolean route$lambda$1;
                        route$lambda$1 = route$lambda$1(file);
                        return route$lambda$1;
                    }
                });
                if (listFiles == null || listFiles.length == 0) {
                    str = "no-tiles";
                } else {
                    str = "no-profile";
                }
            } else {
                str = "no-segments-dir";
            }
            return new BrouterEngine.Result.Failed(str);
        }
        try {
            RoutingContext routingContext = new RoutingContext();
            routingContext.localFunction = this.profileFile.getAbsolutePath();
            routingContext.turnInstructionMode = 2;
            routingContext.turnInstructionCatchingRange = 40.0d;
            routingContext.turnInstructionRoundabouts = true;
            RoutingParamCollector routingParamCollector = new RoutingParamCollector();
            List<OsmNodeNamed> readPositions = routingParamCollector.readPositions(new double[]{from.getLng(), to.getLng()}, new double[]{from.getLat(), to.getLat()});
            routingParamCollector.setParams(routingContext, readPositions, new HashMap());
            RoutingEngine routingEngine = new RoutingEngine(null, null, this.segmentsDir, readPositions, routingContext, 0);
            routingEngine.quite = true;
            routingEngine.doRun(timeoutMs);
            String errorMessage = routingEngine.getErrorMessage();
            OsmTrack foundTrack = routingEngine.getFoundTrack();
            if (routingEngine.isTerminated()) {
                ok = new BrouterEngine.Result.Failed("timeout");
            } else if (foundTrack == null) {
                if (errorMessage == null) {
                    errorMessage = "no-route";
                }
                ok = new BrouterEngine.Result.Failed(errorMessage);
            } else {
                List<RouteBuilder.RawPoint> pointsOf = pointsOf(foundTrack);
                if (pointsOf.size() < 2) {
                    ok = new BrouterEngine.Result.Failed("route-too-short");
                } else {
                    ok = new BrouterEngine.Result.Ok(RouteBuilder.build$default(RouteBuilder.INSTANCE, pointsOf, hintsOf(foundTrack), 0.0d, 4, null));
                }
            }
            return ok;
        } catch (Throwable th) {
            return new BrouterEngine.Result.Failed("routing-failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
        }
    }

        public static final boolean route$lambda$1(File file) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".rd5", false, 2, (Object) null);
    }

    private final List<RouteBuilder.RawPoint> pointsOf(OsmTrack track) {
        List<OsmPathElement> list = track.nodes;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        double d = 0.0d;
        LatLng latLng = null;
        for (OsmPathElement osmPathElement : list) {
            LatLng latLng2 = new LatLng((osmPathElement.getILat() / 1000000.0d) - 90.0d, (osmPathElement.getILon() / 1000000.0d) - 180.0d);
            double lat = latLng2.getLat();
            if (!Double.isInfinite(lat) && !Double.isNaN(lat)) {
                double lng = latLng2.getLng();
                if (!Double.isInfinite(lng) && !Double.isNaN(lng)) {
                    if (latLng != null) {
                        d += RouteBuilder.INSTANCE.distanceMeters(latLng, latLng2);
                    }
                    arrayList.add(new RouteBuilder.RawPoint(latLng2.getLat(), latLng2.getLng(), d, osmPathElement.getTime()));
                    latLng = latLng2;
                }
            }
        }
        return arrayList;
    }

    private final List<RouteBuilder.RawHint> hintsOf(OsmTrack track) {
        VoiceHintList voiceHintList = track.voiceHints;
        if (voiceHintList == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Field declaredField = voiceHintList.getClass().getDeclaredField("list");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(voiceHintList);
            List list = obj instanceof List ? (List) obj : null;
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (Object obj2 : list) {
                VoiceHint voiceHint = obj2 instanceof VoiceHint ? (VoiceHint) obj2 : null;
                if (voiceHint != null) {
                    arrayList.add(new RouteBuilder.RawHint(voiceHint.getTime(), commandOf(voiceHint), voiceHint.getExitNumber(), 0, angleOf(voiceHint), nameOf(voiceHint), 8, null));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return CollectionsKt.emptyList();
        }
    }

    private final String nameOf(VoiceHint hint) {
        String obj;
        try {
            Object invoke = hint.getClass().getMethod("getName", new Class[0]).invoke(hint, new Object[0]);
            String str = invoke instanceof String ? (String) invoke : null;
            if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
                return null;
            }
            if (obj.length() > 0) {
                return obj;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final Double angleOf(VoiceHint hint) {
        try {
            Field declaredField = hint.getClass().getDeclaredField("angle");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(hint);
            Float f = obj instanceof Float ? (Float) obj : null;
            if (f != null) {
                return Double.valueOf(f.floatValue());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final String commandOf(VoiceHint hint) {
        int i = 0;
        int[] iArr = {2, 0, 1};
        while (true) {
            String str = null;
            if (i >= 3) {
                return null;
            }
            try {
                str = hint.getCommandString(iArr[i]);
            } catch (Throwable unused) {
            }
            String str2 = str;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                return str;
            }
            i++;
        }
    }
    public static abstract class Result {

        private Result() {
        }

        public Result(DefaultConstructorMarker marker) {
            this();
        }
        public static final class Ok extends dev.togo.rider.offlinemap.routing.BrouterEngine.Result {

            protected final dev.togo.rider.offlinemap.routing.BrouterRoute route;

            public Ok(dev.togo.rider.offlinemap.routing.BrouterRoute route) {
                super((kotlin.jvm.internal.DefaultConstructorMarker) null);
                Intrinsics.checkNotNullParameter(route, "route");
                this.route = route;
            }

            public final dev.togo.rider.offlinemap.routing.BrouterRoute getRoute() { return route; }
            public final dev.togo.rider.offlinemap.routing.BrouterRoute component1() { return route; }
            public final dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok copy(dev.togo.rider.offlinemap.routing.BrouterRoute route) {
                Intrinsics.checkNotNullParameter(route, "route");
                return new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok(route);
            }

            public static dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok copy$default(dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok self, dev.togo.rider.offlinemap.routing.BrouterRoute route,
                    int mask, Object marker) {
                if ((mask & 1) != 0) route = self.route;
                return self.copy(route);
            }

            @Override public boolean equals(Object other) {
                if (this == other) return true;
                if (!(other instanceof dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok)) return false;
                dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok o = (dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok) other;
                if (!Intrinsics.areEqual(route, o.route)) return false;
                return true;
            }

            @Override public int hashCode() {
                int result = route.hashCode();
                return result;
            }

            @Override public String toString() {
                return "Ok(route=" + route
                    + ")";
            }
        }
        public static final class Failed extends dev.togo.rider.offlinemap.routing.BrouterEngine.Result {

            protected final String reason;

            public Failed(String reason) {
                super((kotlin.jvm.internal.DefaultConstructorMarker) null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() { return reason; }
            public final String component1() { return reason; }
            public final dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed(reason);
            }

            public static dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed copy$default(dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed self, String reason,
                    int mask, Object marker) {
                if ((mask & 1) != 0) reason = self.reason;
                return self.copy(reason);
            }

            @Override public boolean equals(Object other) {
                if (this == other) return true;
                if (!(other instanceof dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed)) return false;
                dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed o = (dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed) other;
                if (!Intrinsics.areEqual(reason, o.reason)) return false;
                return true;
            }

            @Override public int hashCode() {
                int result = reason.hashCode();
                return result;
            }

            @Override public String toString() {
                return "Failed(reason=" + reason
                    + ")";
            }
        }
    }
}
