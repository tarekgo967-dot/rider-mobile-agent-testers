package dev.togo.rider.offlinemap.routing;

import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة BrouterEngine$Result$Ok (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 1 حقلًا بترتيبها، فحوص
 * Intrinsics على ['route']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * BrouterEngine$Result$Ok في smali غلاف يرث BrouterEngine$Result$Ok.
 */
public final class BrouterEngine$Result$Ok extends dev.togo.rider.offlinemap.routing.BrouterEngine.Result {
    protected final dev.togo.rider.offlinemap.routing.BrouterRoute route;

    public BrouterEngine$Result$Ok(dev.togo.rider.offlinemap.routing.BrouterRoute route) {
        super((kotlin.jvm.internal.DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(route, "route");
        this.route = route;
    }

    public final dev.togo.rider.offlinemap.routing.BrouterRoute getRoute() { return route; }
    public final dev.togo.rider.offlinemap.routing.BrouterRoute component1() { return route; }
    public final dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok copy(dev.togo.rider.offlinemap.routing.BrouterRoute route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return new dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok(route);
    }

    public static dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok copy$default(dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok self, dev.togo.rider.offlinemap.routing.BrouterRoute route,
            int mask, Object marker) {
        if ((mask & 1) != 0) route = self.route;
        return self.copy(route);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok)) return false;
        dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok o = (dev.togo.rider.offlinemap.routing.BrouterEngine$Result$Ok) other;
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
