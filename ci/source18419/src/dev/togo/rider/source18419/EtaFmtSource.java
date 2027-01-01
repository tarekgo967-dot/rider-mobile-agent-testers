package dev.togo.rider.source18419;

import android.util.Log;
import java.util.Locale;

/**
 * 18451: نقل EtaFmt كاملة من smali إلى سورس Java مترجم
 * (jadx exit 0 متقاطعًا مع smali tree150؛ النصوص والفروع حرفية).
 * الغلاف EtaFmt يرثها بنفس الكونستركتور العام، والميثودز الاستاتيك
 * موروثة بتوقيعاتها الحرفية.
 */
public class EtaFmtSource {
    public EtaFmtSource() {
    }

    public static String durTxt(double d) {
        int round = (int) Math.round(d / 60.0d);
        if (round < 1) {
            round = 1;
        }
        if (round < 60) {
            return round + " د";
        }
        int i = round / 60;
        int i2 = round % 60;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" س");
        if (i2 != 0) {
            sb.append(" ");
            sb.append(i2);
            sb.append(" د");
        }
        return sb.toString();
    }

    public static String humanMin(int i) {
        if (i < 1) {
            i = 1;
        }
        if (i < 60) {
            return minTxt(i, true);
        }
        int i2 = i / 60;
        int i3 = i % 60;
        StringBuilder sb = new StringBuilder();
        if (i2 == 1) {
            sb.append("ساعة");
        } else if (i2 == 2) {
            sb.append("ساعتين");
        } else {
            sb.append(i2);
            sb.append(i2 <= 10 ? " ساعات" : " ساعة");
        }
        if (i3 != 0) {
            sb.append(" و");
            sb.append(minTxt(i3, false));
        }
        return sb.toString();
    }

    public static String kmTxt(double d) {
        int round = (int) Math.round(d);
        if (round < 0) {
            round = 0;
        }
        if (round < 1000) {
            return round + " م";
        }
        int i = (round + 50) / 100;
        return (i / 10) + "." + (i % 10) + " كم";
    }

    private static String minTxt(int i, boolean z) {
        if (i == 1) {
            if (!z) {
                return "دقيقة";
            }
        } else if (i == 2 && !z) {
            return "دقيقتين";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append((i > 10 || i <= 2) ? " دقيقة" : " دقائق");
        return sb.toString();
    }

    public static void selfTest() {
        double[] dArr = {1959.2d, 2202.6d, 367.0d, 0.0d};
        double[] dArr2 = {36029.0d, 38092.2d, 3350.5d, 0.0d};
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i = 0; i < 4; i++) {
            if (i != 0) {
                d += 240.0d;
            }
            d += dArr[i];
            d2 += dArr2[i];
            Log.i("RiderEtaFmt", "etafmt row=" + (i + 1) + " " + durTxt(d) + " / " + kmTxt(d2));
        }
    }

    public static String sheetTxt(double d, double d2) {
        if (Double.isNaN(d) || Double.isInfinite(d) || Double.isNaN(d2) || Double.isInfinite(d2) || d <= 0.0d || d2 < 0.0d) {
            return "";
        }
        int round = (int) Math.round(d / 60.0d);
        if (round < 1) {
            round = 1;
        }
        return humanMin(round) + " · " + String.format(Locale.US, "%.1f كم", Double.valueOf(d2 / 1000.0d));
    }
}
