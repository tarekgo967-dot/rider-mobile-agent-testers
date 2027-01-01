package dev.togo.rider.offlinemap;
import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع + Style/Motion enumان سورس بنفس الاسم الكامل (يُdexان صراحة، 18453). */
public final class ExpandableSurface
        extends dev.togo.rider.source18419.ExpandableSurfaceSource {
    public ExpandableSurface(Context context, Style style) {
        super(context, style);
    }
    public ExpandableSurface(Context context, Style style, int mask,
            DefaultConstructorMarker marker) {
        super(context, style, mask, marker);
    }
    public static final class Companion
            extends dev.togo.rider.source18419.ExpandableSurfaceCompanionSource {
        private Companion() { super(); }
        public Companion(DefaultConstructorMarker marker) { super(); }
    }
    public enum Style {
        CARD(-15656921, 48, 24),
        PANEL(-1, 22, 22);
        private final int color;
        private final int radiusDp;
        private final int topRadiusDp;
        Style(int color, int radiusDp, int topRadiusDp) {
            this.color = color;
            this.radiusDp = radiusDp;
            this.topRadiusDp = topRadiusDp;
        }
        Style(int color, int radiusDp, int topRadiusDp, int mask,
                DefaultConstructorMarker marker) {
            this(color, radiusDp, (mask & 4) != 0 ? radiusDp : topRadiusDp);
        }
        public final int getColor() { return color; }
        public final int getRadiusDp() { return radiusDp; }
        public final int getTopRadiusDp() { return topRadiusDp; }
        private static final EnumEntries $ENTRIES =
            EnumEntriesKt.enumEntries(values());
        public static EnumEntries getEntries() { return $ENTRIES; }
    }
    public enum Motion {
        MORPH, SCALE;
        private static final EnumEntries $ENTRIES =
            EnumEntriesKt.enumEntries(values());
        public static EnumEntries getEntries() { return $ENTRIES; }
    }
}
