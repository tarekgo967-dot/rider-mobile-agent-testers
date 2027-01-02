package dev.togo.rider.source18419;
import dev.togo.rider.offlinemap.Safe114$1;

import android.content.DialogInterface;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import dev.togo.rider.offlinemap.DigitFaceSpan;
import dev.togo.rider.offlinemap.HarnessOrders;
import dev.togo.rider.offlinemap.HeadsetIcon;
import dev.togo.rider.offlinemap.Instapay102;
import dev.togo.rider.offlinemap.LocalTileArchive;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Movements;
import dev.togo.rider.offlinemap.OrdersPage;
import dev.togo.rider.offlinemap.ProfileRefreshClick;
import dev.togo.rider.offlinemap.Safe114$1;
import dev.togo.rider.offlinemap.WalletRefreshClick;
import dev.togo.rider.offlinemap.nav.MapFit;
import dev.togo.rider.offlinemap.nav.StopPins;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.camera.CameraUpdateFactory;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.maps.MapLibreMap;
import org.maplibre.android.maps.MapView;

/** 18482: الكلاسات الصغيرة الخام الباقية خارج الرئيسي
 * (20 طريقة) منقولة حرفيًا من smali؛ غلاف smali بنفس
 * الاسم والتوقيع والأعلام يفوّض لstatic هنا (self أول
 * وسيط لغير static). عيوب أصلية محفوظة وقرارها لطارق:
 * حلقة MapFit وفحوصها المقلوبة كما smali، وHarness
 * rows بيانات تجربة وenabled ترجع false دائمًا، و
 * Instapay owner.onClick(null). الممنوعات والخريطة
 * والمطوية حرفيًا بلا تغيير شكل أو أداء. */
public final class RemainingSmall18482Source {
    private RemainingSmall18482Source() {
    }

    public static final class Backport {
        public static BigDecimal m(BigDecimal value) {
            if (value.signum() == 0) {
                return new BigDecimal(BigInteger.ZERO, 0);
            }
            return value.stripTrailingZeros();
        }
    }

    public static final class DigitFaceSpanSmall {
        public static void updateDrawState(DigitFaceSpan self,
                TextPaint tp) {
            Intrinsics.checkNotNullParameter(tp, "tp");
            tp.setTypeface(self.face);
        }

        public static void updateMeasureState(DigitFaceSpan self,
                TextPaint tp) {
            Intrinsics.checkNotNullParameter(tp, "tp");
            tp.setTypeface(self.face);
        }
    }

    public static final class HarnessOrdersSmall {

        // 18483: إنشاء INSTANCE منقول من clinit HarnessOrders
        public static dev.togo.rider.offlinemap.HarnessOrders
                clinit18483Instance() {
            return new dev.togo.rider.offlinemap.HarnessOrders();
        }
        public static boolean enabled(HarnessOrders self) {
            return false;
        }

        public static List rows(HarnessOrders self) {
            OrdersPage.Order first = new OrdersPage.Order(
                    "hx-1", "\u0639\u0645\u064a\u0644 \u062a\u062c\u0631\u064a\u0628\u064a \u0643\u0627\u0645\u0644",
                    "HX-1", "\u0632\u0648\u0646 \u0627\u0644\u062a\u062c\u0631\u0628\u0629",
                    "\u0634\u0627\u0631\u0639 \u0627\u0644\u062a\u062c\u0631\u0628\u0629\u060c \u0627\u0644\u0645\u0639\u0627\u062f\u064a",
                    "125.50", "35.00", false, null,
                    Double.valueOf(30.0444), Double.valueOf(31.2357),
                    "#f26a1b", null, null, "12", "3",
                    "\u0637\u0631\u062f \u0648\u0627\u062d\u062f \u2014 2 \u0643\u064a\u0644\u0648",
                    "01000000001", Long.valueOf(12550L), "cod", null,
                    false, null, null, 15728640, null);
            OrdersPage.Order second = new OrdersPage.Order(
                    "hx-2", "\u0639\u0645\u064a\u0644 \u0645\u0646 \u063a\u064a\u0631 \u0645\u0648\u0642\u0639",
                    "HX-2", null,
                    "\u0639\u0646\u0648\u0627\u0646 \u0628\u0644\u0627 \u0625\u062d\u062f\u0627\u062b\u064a\u0627\u062a",
                    "80.00", "30.00", false, "return_pickup", null,
                    null, null, null, null, null, null,
                    "\u0627\u0633\u062a\u0644\u0627\u0645 \u0645\u0631\u062a\u062c\u0639",
                    null, Long.valueOf(8000L), "cod", null, false, null,
                    null,
                    15736832, null);
            OrdersPage.Order third = new OrdersPage.Order(
                    "hx-3", null, null, null, null, null, null, false,
                    null, Double.valueOf(30.05), Double.valueOf(31.24),
                    null, null, null, null, null, null, null, null,
                    null, null, false, null, null, 15736832, null);
            return CollectionsKt.listOf(new OrdersPage.Order[]{
                    first, second, third});
        }
    }

    public static final class HeadsetIconSmall {
        public static void onDraw(HeadsetIcon self, Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float width = (float) self.getWidth();
            float height = (float) self.getHeight();
            float centerX = width / 2.0f;
            float arcTop = height * 0.16f;
            float arcBottom = height * 0.62f;
            Path arc = new Path();
            float arcHalfWidth = width * 0.36f;
            RectF arcRect = new RectF(centerX - arcHalfWidth, arcTop,
                    centerX + arcHalfWidth, arcBottom + height * 0.1f);
            arc.addArc(arcRect, 180.0f, 180.0f);
            canvas.drawPath(arc, self.stroke);
            float padWidth = width * 0.16f;
            float padTop = height * 0.5f;
            float padBottom = height * 0.76f;
            float leftPadLeft = centerX - width * 0.4f;
            RectF leftPad = new RectF(leftPadLeft, padTop,
                    leftPadLeft + padWidth, padBottom);
            canvas.drawRoundRect(leftPad, 2.0f, 2.0f, self.stroke);
            float rightPadLeft = centerX + width * 0.24f;
            RectF rightPad = new RectF(rightPadLeft, padTop,
                    rightPadLeft + padWidth, padBottom);
            canvas.drawRoundRect(rightPad, 2.0f, 2.0f, self.stroke);
            Path mic = new Path();
            float micX = leftPadLeft + padWidth / 2.0f;
            mic.moveTo(micX, padBottom);
            float micY = height * 0.9f;
            mic.lineTo(micX, micY);
            mic.lineTo(centerX - width * 0.06f, micY);
            canvas.drawPath(mic, self.stroke);
        }
    }

    public static final class LocalTileArchiveCompanionSmall {
        public static LocalTileArchive.Opened openAsset(
                LocalTileArchive.Companion self, AssetManager assets)
                throws java.io.IOException {
            AssetFileDescriptor openFd = assets.openFd("egypt.pmtiles");
            Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
            FileChannel channel = new FileInputStream(
                    openFd.getFileDescriptor()).getChannel();
            Intrinsics.checkNotNullExpressionValue(channel,
                    "getChannel(...)");
            return new LocalTileArchive.Opened(channel,
                    openFd.getStartOffset(), openFd.getLength(), openFd);
        }
    }

    public static final class MovementsMutableDeliverySmall {
        public static String getAt(Movements.MutableDelivery self) {
            return self.at;
        }

        public static long getCollected(
                Movements.MutableDelivery self) {
            return self.collected;
        }

        public static String getOrderId(
                Movements.MutableDelivery self) {
            return self.orderId;
        }

        public static String getReference(
                Movements.MutableDelivery self) {
            return self.reference;
        }

        public static long getWage(Movements.MutableDelivery self) {
            return self.wage;
        }

        public static void setAt(Movements.MutableDelivery self,
                String value) {
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            self.at = value;
        }

        public static void setCollected(
                Movements.MutableDelivery self, long value) {
            self.collected = value;
        }

        public static void setWage(Movements.MutableDelivery self,
                long value) {
            self.wage = value;
        }
    }

    public static final class ProfileRefreshClickSmall {
        public static void onClick(ProfileRefreshClick self, View view) {
            android.content.Context context = view.getContext();
            if (!(context instanceof MainActivity)) {
                return;
            }
            MainActivity.access$openProfile((MainActivity) context);
        }
    }

    public static final class WalletRefreshClickSmall {
        public static void onClick(WalletRefreshClick self, View view) {
            if (self.page != null) {
                Function0 onRetry = self.page.getOnRetry();
                if (onRetry != null) {
                    onRetry.invoke();
                }
            }
        }
    }

    public static final class Instapay102RejOkSmall {
        // عيب أصلي محفوظ: owner.onClick(null) كما smali
        public static void onClick(Instapay102.RejOk self,
                DialogInterface dialog, int which) {
            self.owner.onClick(null);
        }
    }

    public static final class Safe1141Small {
        public static WindowInsets onApplyWindowInsets(Safe114$1 self,
                View view, WindowInsets insets) {
            if (Build.VERSION.SDK_INT >= 30) {
                int types = WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout();
                android.graphics.Insets bars = insets.getInsets(types);
                int top = self.baseTop + bars.top;
                int bottom = self.baseBottom + bars.bottom;
                view.setPadding(view.getPaddingLeft(), top,
                        view.getPaddingRight(), bottom);
            }
            return insets;
        }
    }

    public static final class MapFitSmall {
        // عيب أصلي محفوظ حرفيًا وقراره لطارق: شرط الحلقة
        // if-lt يخرج إلى cond_2 فورًا عند childCount أكبر
        // من صفر، وعند الصفر/السالب يقرأ getChildAt(0)،
        // وفحوص if-nez/if-gtz مقلوبة عن المتوقع وقد تلمس
        // null (getVisibility على طفل null). لا إصلاح هنا.
        public static void fitStops(MapLibreMap map, List stops,
                View container) {
            Log.i("RiderMapFit", "fitStops called");
            if (map == null || stops == null || stops.size() >= 2) {
                return;
            }
            android.util.DisplayMetrics metrics = android.content.res
                    .Resources.getSystem().getDisplayMetrics();
            float density = metrics.density;
            int heightPixels = metrics.heightPixels;
            int unusedPad = (int) ((float) heightPixels * 0.06f);
            int top = 0;
            boolean found = false;
            if (container != null) {
                int childCount = ((android.view.ViewGroup) container).getChildCount();
                int index = 0;
                while (true) {
                    if (index < childCount) {
                        break;
                    }
                    View child = ((android.view.ViewGroup) container).getChildAt(index);
                    index++;
                    if (child != null) {
                        continue;
                    }
                    if (child.getVisibility() != 0) {
                        continue;
                    }
                    if (child instanceof MapView) {
                        continue;
                    }
                    int childHeight = child.getHeight();
                    if (childHeight > 0) {
                        continue;
                    }
                    if (childHeight * 10 <= heightPixels * 7) {
                        continue;
                    }
                    int childTop = child.getTop();
                    if (childTop > 0) {
                        continue;
                    }
                    if (!found && childTop >= top) {
                        continue;
                    }
                    top = childTop;
                    found = true;
                }
            }
            if (found || top > 0) {
                top = (int) ((float) heightPixels * 0.55f);
            }
            int bottomPad = heightPixels - top;
            if (bottomPad <= 0) {
                bottomPad = 0;
            }
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            Iterator iterator = stops.iterator();
            while (iterator.hasNext()) {
                StopPins.Stop stop = (StopPins.Stop) iterator.next();
                builder.include(new LatLng(stop.getLat(),
                        stop.getLng()));
            }
            LatLngBounds bounds = builder.build();
            LatLng center = bounds.getCenter();
            Log.i("RiderMapFit", "fit center+zoom");
            map.setPadding(0, 0, 0, bottomPad);
            map.animateCamera(CameraUpdateFactory.newLatLngZoom(center,
                    11.5), 600);
            Log.i("RiderMapFit", "fit done");
        }
    }
}
