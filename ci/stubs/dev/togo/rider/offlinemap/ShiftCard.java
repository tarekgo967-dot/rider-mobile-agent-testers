package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.ShiftCardBadgeSource;
import dev.togo.rider.source18419.ShiftCardModelSource;
import dev.togo.rider.source18419.ShiftCardOrdersSource;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
/** Stub تجميع فقط: Model/Badge/Orders غلافات smali ترث السورس. */
public class ShiftCard {
    public static class Badge extends ShiftCardBadgeSource {
        public Badge(String text, int bg, int fg, int border, boolean pill) {
            super(text, bg, fg, border, pill);
        }
        public Badge(String text, int bg, int fg, int border, boolean pill,
                int mask, DefaultConstructorMarker marker) {
            super(text, bg, fg, border, pill);
        }
    }
    public static class Orders extends ShiftCardOrdersSource {
        public Orders(int count, List rows) { super(count, rows); }
    }
    public static class Model extends ShiftCardModelSource {
        public Model(String title, int titleColor, String subtitle,
                Badge badge, Orders orders, String footer, boolean centred) {
            super(title, titleColor, subtitle, badge, orders, footer, centred);
        }
        public Model(String title, int titleColor, String subtitle,
                Badge badge, Orders orders, String footer, boolean centred,
                int mask, DefaultConstructorMarker marker) {
            super(title, titleColor, subtitle, badge, orders, footer, centred);
        }
    }
}
