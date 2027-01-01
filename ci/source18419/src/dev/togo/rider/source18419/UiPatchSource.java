package dev.togo.rider.source18419;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import dev.togo.rider.offlinemap.OrdersPeek;
import dev.togo.rider.offlinemap.Typefaces;
import dev.togo.rider.offlinemap.nav.StopPins;
import java.lang.reflect.Field;
import java.util.List;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.MapLibreMap;

/**
 * 18456: نقل UiPatch (عنقود C2) من smali إلى سورس Java مترجم،
 * تكافؤ حرفي بلا أي تغيير: نفس الحقول الستاتيك (headerBottom/
 * overview volatile/peekPlaced/pillView) والنصوص والألوان
 * واللوجات والانعكاس حرفيًا (field/findField بسلسلة superclass،
 * وinvokeNav يقرأ onStartNavClick، وbold/hasReturnPoint/pri
 * بأسماء الكلاسات والحقول نفسها). UiPatch في smali غلاف يرث
 * هذا السورس بنفس الكونستركتور private. jadx اختصر fitContext
 * وdoneGate فأُعيد بناؤهما من smali: doneGate فارغة أصلًا
 * وUiPatch$1 يتيم بلا أي مرجع فحُذف، وfitContext يحسب
 * targetDpi ثم يرجع context دائمًا وكتلة تطبيق الكثافة بعده
 * غير قابلة للوصول (goto فوقها) فلم تُنقل، وsp يقرأ
 * DisplayMetrics ويرجع القيمة كما هي.
 */
public class UiPatchSource {
    public static int headerBottom;
    public static volatile boolean overview;
    public static boolean peekPlaced;
    public static View pillView;

    public UiPatchSource() {
    }

    static void access$0(View view) {
        invokeNav(view);
    }

    public static void addOrdersLabel(View view) {
        try {
            Context context = view.getContext();
            if (!(view instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            View childAt = viewGroup.getChildAt(0);
            if (!(childAt instanceof LinearLayout)) {
                return;
            }
            LinearLayout linearLayout = (LinearLayout) childAt;
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View child = linearLayout.getChildAt(i);
                if (child instanceof TextView
                        && "طلبات".equals(
                                ((TextView) child).getText().toString())) {
                    return;
                }
            }
            TextView textView = new TextView(context);
            textView.setText("طلبات");
            textView.setTextSize(13.0f);
            textView.setTextColor(-5589821);
            textView.setGravity(16);
            textView.setIncludeFontPadding(false);
            textView.setTextDirection(3);
            textView.setSingleLine(true);
            LinearLayout.LayoutParams layoutParams =
                    new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(dp(viewGroup, 4.0f));
            linearLayout.addView(textView, layoutParams);
            TextView arrow = new TextView(context);
            arrow.setText("▾");
            arrow.setTextSize(12.0f);
            arrow.setTextColor(-5589821);
            arrow.setGravity(16);
            arrow.setIncludeFontPadding(false);
            arrow.setSingleLine(true);
            linearLayout.addView(arrow,
                    new LinearLayout.LayoutParams(-2, -2));
        } catch (Throwable th) {
        }
    }

    public static void addTimeDistance(OrdersPeek peek,
            LinearLayout parent, OrdersPeek.Row row) {
        String time = row.getTime();
        String distance = row.getDistance();
        if (time != null && time.length() > 0) {
            TextView textView = new TextView(peek.getContext());
            textView.setText(time);
            textView.setTextSize(sp(15.0f));
            textView.setTypeface(Typefaces.INSTANCE.bold());
            textView.setTextColor(-15656921);
            textView.setGravity(16);
            LinearLayout.LayoutParams layoutParams =
                    new LinearLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = dp(8.0f);
            parent.addView(textView, layoutParams);
        }
        if (distance != null && distance.length() > 0) {
            TextView textView = new TextView(peek.getContext());
            textView.setText(distance);
            textView.setTextSize(sp(13.0f));
            textView.setTypeface(Typefaces.INSTANCE.medium());
            textView.setTextColor(-10193781);
            textView.setGravity(16);
            LinearLayout.LayoutParams layoutParams =
                    new LinearLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = dp(8.0f);
            parent.addView(textView, layoutParams);
        }
    }

    public static void addressBeforeFacts(View view) {
        try {
            ViewGroup factsParent = factsParent(view, 0);
            if (factsParent == null) {
                return;
            }
            int index = 0;
            while (true) {
                if (index >= factsParent.getChildCount()) {
                    index = -1;
                    break;
                }
                if (factsParent.getChildAt(index).getClass().getName()
                        .endsWith("FlowRow")) {
                    break;
                }
                index++;
            }
            if (index >= 0 && index + 1 < factsParent.getChildCount()) {
                View childAt = factsParent.getChildAt(index + 1);
                if (!(childAt instanceof TextView)) {
                    return;
                }
                factsParent.removeViewAt(index + 1);
                factsParent.addView(childAt, index);
            }
        } catch (Throwable th) {
        }
    }

    private static Typeface bold() {
        try {
            Class<?> cls = Class.forName(
                    "dev.togo.rider.offlinemap.Typefaces");
            Object instance = cls.getField("INSTANCE").get(null);
            return (Typeface) cls.getMethod("bold", new Class[0])
                    .invoke(instance, new Object[0]);
        } catch (Throwable th) {
            return Typeface.DEFAULT_BOLD;
        }
    }

    public static void doneGate(View view) {
    }

    public static int dp(float value) {
        return (int) (value * Resources.getSystem()
                .getDisplayMetrics().density + 0.5f);
    }

    private static int dp(View view, float value) {
        return Math.round(value * view.getResources()
                .getDisplayMetrics().density);
    }

    private static ViewGroup factsParent(View view, int depth) {
        if (depth > 12 || !(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i).getClass().getName()
                    .endsWith("FlowRow")) {
                return viewGroup;
            }
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            ViewGroup found = factsParent(viewGroup.getChildAt(i),
                    depth + 1);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private static Object field(Object obj, String name) {
        try {
            Field found = findField(obj.getClass(), name);
            if (found == null) {
                return null;
            }
            found.setAccessible(true);
            return found.get(obj);
        } catch (Throwable th) {
            return null;
        }
    }

    private static Field findField(Class<?> cls, String name) {
        while (cls != null) {
            try {
                return cls.getDeclaredField(name);
            } catch (Throwable th) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Context fitContext(Context context) {
        try {
            android.util.DisplayMetrics metrics =
                    context.getResources().getDisplayMetrics();
            int widthPixels = metrics.widthPixels;
            if (widthPixels > 0 && metrics.densityDpi > 0) {
                Math.abs(Math.round((float) widthPixels * 160.0f
                        / 412.0f) - metrics.densityDpi);
            }
            return context;
        } catch (Throwable th) {
            Log.i("UiFit", "UiFit failed");
            return context;
        }
    }

    public static void fitStops(MapLibreMap map, List stops) {
        Log.i("RiderOverlay", "fit-stops enter");
        if (map == null || stops == null || stops.size() < 2) {
            return;
        }
        int size = stops.size();
        try {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            for (int i = 0; i < size; i++) {
                StopPins.Stop stop = (StopPins.Stop) stops.get(i);
                builder.include(new LatLng(stop.getLat(), stop.getLng()));
            }
            LatLngBounds bounds = builder.build();
            int sidePadding = dp(40.0f);
            CameraPosition camera = map.getCameraForLatLngBounds(bounds,
                    new int[]{sidePadding, dp(90.0f), sidePadding,
                            (int) ((float) Resources.getSystem()
                                    .getDisplayMetrics().heightPixels
                                    * 0.4f)});
            if (camera == null) {
                return;
            }
            double zoom = camera.zoom;
            if (zoom > 16.0d) {
                zoom = 16.0d;
            }
            map.animateCamera(CameraUpdateFactory.newCameraPosition(
                    new CameraPosition.Builder(camera).zoom(zoom).build()),
                    600);
        } catch (Throwable th) {
            Log.i("RiderOverlay", "fit-fail "
                    + th.getClass().getSimpleName() + th.getMessage());
            return;
        }
        overview = true;
        Log.i("RiderOverlay", "fit-stops n=" + size);
    }

    private static boolean hasReturnPoint(Context context) {
        try {
            Class<?> cls = Class.forName(
                    "dev.togo.rider.offlinemap.ReturnPoint");
            Object instance = cls.getField("INSTANCE").get(null);
            Object result = cls.getMethod("load",
                    new Class[]{Context.class})
                    .invoke(instance, new Object[]{context});
            return result != null;
        } catch (Throwable th) {
            return false;
        }
    }

    private static void invokeNav(View view) {
        try {
            Object onStartNavClick = field(view, "onStartNavClick");
            if (onStartNavClick == null) {
                return;
            }
            onStartNavClick.getClass()
                    .getMethod("invoke", new Class[0])
                    .invoke(onStartNavClick, new Object[0]);
        } catch (Throwable th) {
        }
    }

    public static void moveToEnd(ViewGroup parent, View view) {
        if (parent != null && view != null) {
            try {
                parent.removeView(view);
                parent.addView(view);
            } catch (Throwable th) {
            }
        }
    }

    private static int pri(Object obj) {
        try {
            Field found = findField(obj.getClass(), "PRI");
            found.setAccessible(true);
            return found.getInt(obj);
        } catch (Throwable th) {
            return -890341;
        }
    }

    public static float sp(float value) {
        Resources.getSystem().getDisplayMetrics();
        return value;
    }

    public static View zeroView(View view) {
        View zero = new View(view.getContext());
        zero.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        return zero;
    }
}
