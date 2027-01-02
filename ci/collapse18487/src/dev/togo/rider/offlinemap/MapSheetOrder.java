package dev.togo.rider.offlinemap;

import dev.togo.rider.source18419.*;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

// 18485: انهيار الغلافات — كلاس حقيقي بنفس الاسم الكامل
// (جسم Source + طرق/حقول الغلاف؛ smali/stub/Source محذوفة)
public final class MapSheetOrder {

    public MapSheetOrder() {
    }

    public final MapSheetOrder.Card choose(MapSheetOrder.Facts f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (f.getWork() && f.getBrk() && !f.getHasNextStop()) {
            return MapSheetOrder.Card.BREAK;
        }
        if (!f.getHasNextStop()) {
            if (!f.getWork() && !f.getShiftKnown()) {
                return MapSheetOrder.Card.NO_SHIFT_ASSIGNED;
            }
            if (!f.getHasData() && (f.getBooting() || f.getLoadError())) {
                return MapSheetOrder.Card.NONE;
            }
        }
        if (!f.getHasNextStop() && !f.getWork()) {
            return MapSheetOrder.Card.SHIFT;
        }
        if (f.getMembershipLag() && !f.getHasNextStop()) {
            return MapSheetOrder.Card.PREPARING;
        }
        if (!f.getHasNextStop() && f.getLeft() > 0
                && f.getNoLocationAll()) {
            return MapSheetOrder.Card.NO_LOCATION;
        }
        if (!f.getHasNextStop() && f.getLeft() > 0
                && f.getRouteLockGap()) {
            return MapSheetOrder.Card.ORDER_LOCK_GAP;
        }
        if (!f.getHasNextStop() && f.getLeft() > 0) {
            return MapSheetOrder.Card.NO_LOCATION;
        }
        if (!f.getHasNextStop() && f.getNavReturn()) {
            return MapSheetOrder.Card.RETURN_POINT;
        }
        if (!f.getHasNextStop() && f.getDone() > 0) {
            return MapSheetOrder.Card.DONE;
        }
        if (!f.getHasNextStop()) {
            return MapSheetOrder.Card.NO_NEXT_ORDER;
        }
        return MapSheetOrder.Card.NEXT_STOP;
    }

    public final String source(MapSheetOrder.Card card) {
        Intrinsics.checkNotNullParameter(card, "card");
        switch (card) {
            case BREAK: return "index.html:2037";
            case NO_SHIFT_ASSIGNED: return "index.html:2039";
            case NONE: return "index.html:2042";
            case SHIFT: return "index.html:2044";
            case PREPARING: return "index.html:2047";
            case NO_LOCATION: return "index.html:2050";
            case ORDER_LOCK_GAP: return "index.html:2054";
            case RETURN_POINT: return "index.html:2055";
            case DONE: return "index.html:2056";
            case NO_NEXT_ORDER: return "index.html:2060";
            case NEXT_STOP: return "index.html:2057";
            default: throw new NoWhenBranchMatchedException();
        }
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.MapSheetOrder بنفس الترتيب
    // 18485: حقول الغلاف/clinit بعد تهيئة السورس
    public static final dev.togo.rider.offlinemap.MapSheetOrder INSTANCE = new dev.togo.rider.offlinemap.MapSheetOrder();
        public static enum Card {
            BREAK, NO_SHIFT_ASSIGNED, NONE, SHIFT, PREPARING, NO_LOCATION,
            ORDER_LOCK_GAP, RETURN_POINT, DONE, NO_NEXT_ORDER, NEXT_STOP;
            private static final kotlin.enums.EnumEntries $ENTRIES =
                kotlin.enums.EnumEntriesKt.enumEntries(values());
            public static kotlin.enums.EnumEntries getEntries() {
                return $ENTRIES;
            }
        }
    public static final class Facts {

        protected final boolean work;
        protected final boolean brk;
        protected final boolean shiftKnown;
        protected final boolean hasData;
        protected final boolean booting;
        protected final boolean loadError;
        protected final boolean membershipLag;
        protected final boolean hasNextStop;
        protected final int left;
        protected final int done;
        protected final boolean navReturn;
        protected final boolean routeLockGap;
        protected final boolean noLocationAll;

        public Facts(boolean work, boolean brk, boolean shiftKnown, boolean hasData, boolean booting, boolean loadError, boolean membershipLag, boolean hasNextStop, int left, int done, boolean navReturn, boolean routeLockGap, boolean noLocationAll) {
            this.work = work;
            this.brk = brk;
            this.shiftKnown = shiftKnown;
            this.hasData = hasData;
            this.booting = booting;
            this.loadError = loadError;
            this.membershipLag = membershipLag;
            this.hasNextStop = hasNextStop;
            this.left = left;
            this.done = done;
            this.navReturn = navReturn;
            this.routeLockGap = routeLockGap;
            this.noLocationAll = noLocationAll;
        }

        public final boolean getWork() { return work; }
        public final boolean component1() { return work; }
        public final boolean getBrk() { return brk; }
        public final boolean component2() { return brk; }
        public final boolean getShiftKnown() { return shiftKnown; }
        public final boolean component3() { return shiftKnown; }
        public final boolean getHasData() { return hasData; }
        public final boolean component4() { return hasData; }
        public final boolean getBooting() { return booting; }
        public final boolean component5() { return booting; }
        public final boolean getLoadError() { return loadError; }
        public final boolean component6() { return loadError; }
        public final boolean getMembershipLag() { return membershipLag; }
        public final boolean component7() { return membershipLag; }
        public final boolean getHasNextStop() { return hasNextStop; }
        public final boolean component8() { return hasNextStop; }
        public final int getLeft() { return left; }
        public final int component9() { return left; }
        public final int getDone() { return done; }
        public final int component10() { return done; }
        public final boolean getNavReturn() { return navReturn; }
        public final boolean component11() { return navReturn; }
        public final boolean getRouteLockGap() { return routeLockGap; }
        public final boolean component12() { return routeLockGap; }
        public final boolean getNoLocationAll() { return noLocationAll; }
        public final boolean component13() { return noLocationAll; }
        public final MapSheetOrder.Facts copy(boolean work, boolean brk, boolean shiftKnown, boolean hasData, boolean booting, boolean loadError, boolean membershipLag, boolean hasNextStop, int left, int done, boolean navReturn, boolean routeLockGap, boolean noLocationAll) {
            return new MapSheetOrder.Facts(work, brk, shiftKnown, hasData, booting, loadError, membershipLag, hasNextStop, left, done, navReturn, routeLockGap, noLocationAll);
        }

        public static MapSheetOrder.Facts copy$default(MapSheetOrder.Facts self, boolean work, boolean brk, boolean shiftKnown, boolean hasData, boolean booting, boolean loadError, boolean membershipLag, boolean hasNextStop, int left, int done, boolean navReturn, boolean routeLockGap, boolean noLocationAll,
                int mask, Object marker) {
            if ((mask & 1) != 0) work = self.work;
            if ((mask & 2) != 0) brk = self.brk;
            if ((mask & 4) != 0) shiftKnown = self.shiftKnown;
            if ((mask & 8) != 0) hasData = self.hasData;
            if ((mask & 16) != 0) booting = self.booting;
            if ((mask & 32) != 0) loadError = self.loadError;
            if ((mask & 64) != 0) membershipLag = self.membershipLag;
            if ((mask & 128) != 0) hasNextStop = self.hasNextStop;
            if ((mask & 256) != 0) left = self.left;
            if ((mask & 512) != 0) done = self.done;
            if ((mask & 1024) != 0) navReturn = self.navReturn;
            if ((mask & 2048) != 0) routeLockGap = self.routeLockGap;
            if ((mask & 4096) != 0) noLocationAll = self.noLocationAll;
            return self.copy(work, brk, shiftKnown, hasData, booting, loadError, membershipLag, hasNextStop, left, done, navReturn, routeLockGap, noLocationAll);
        }

        @Override public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof MapSheetOrder.Facts)) return false;
            MapSheetOrder.Facts o = (MapSheetOrder.Facts) other;
            if (work != o.work) return false;
            if (brk != o.brk) return false;
            if (shiftKnown != o.shiftKnown) return false;
            if (hasData != o.hasData) return false;
            if (booting != o.booting) return false;
            if (loadError != o.loadError) return false;
            if (membershipLag != o.membershipLag) return false;
            if (hasNextStop != o.hasNextStop) return false;
            if (left != o.left) return false;
            if (done != o.done) return false;
            if (navReturn != o.navReturn) return false;
            if (routeLockGap != o.routeLockGap) return false;
            if (noLocationAll != o.noLocationAll) return false;
            return true;
        }

        @Override public int hashCode() {
            int result = Boolean.hashCode(work);
            result = result * 31 + Boolean.hashCode(brk);
            result = result * 31 + Boolean.hashCode(shiftKnown);
            result = result * 31 + Boolean.hashCode(hasData);
            result = result * 31 + Boolean.hashCode(booting);
            result = result * 31 + Boolean.hashCode(loadError);
            result = result * 31 + Boolean.hashCode(membershipLag);
            result = result * 31 + Boolean.hashCode(hasNextStop);
            result = result * 31 + left;
            result = result * 31 + done;
            result = result * 31 + Boolean.hashCode(navReturn);
            result = result * 31 + Boolean.hashCode(routeLockGap);
            result = result * 31 + Boolean.hashCode(noLocationAll);
            return result;
        }

        @Override public String toString() {
            return "Facts(work=" + work
                + ", brk=" + brk
                + ", shiftKnown=" + shiftKnown
                + ", hasData=" + hasData
                + ", booting=" + booting
                + ", loadError=" + loadError
                + ", membershipLag=" + membershipLag
                + ", hasNextStop=" + hasNextStop
                + ", left=" + left
                + ", done=" + done
                + ", navReturn=" + navReturn
                + ", routeLockGap=" + routeLockGap
                + ", noLocationAll=" + noLocationAll
                + ")";
        }

        // 18483: synthetic ctor منقول حرفيًا من dev.togo.rider.offlinemap.MapSheetOrder.Facts
        // (ماسك الافتراضيات بنفس الترتيب؛ الغلاف synthetic يفوّض)
        public Facts(boolean a0, boolean a1, boolean a2, boolean a3, boolean a4, boolean a5, boolean a6, boolean a7, int a8, int a9, boolean a10, boolean a11, boolean a12, int mask, kotlin.jvm.internal.DefaultConstructorMarker marker) {
            this(a0, a1, a2, a3, a4, a5, a6, a7, a8, (mask & 512) != 0 ? 0 : a9, a10, (mask & 2048) != 0 ? false : a11, (mask & 4096) != 0 ? false : a12);
        }
    }
}
