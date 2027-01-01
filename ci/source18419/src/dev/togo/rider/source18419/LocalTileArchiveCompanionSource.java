package dev.togo.rider.source18419;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import dev.togo.rider.offlinemap.LocalTileArchive;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18452: نقل LocalTileArchive$Companion من smali (jadx exit 0
 * متقاطعًا مع smali tree151). tileId$app_release أُعيدت من smali
 * (jadx ترك متغيرًا غير معرف في حساب Hilbert). openAsset ترجع
 * نوع السورس الداخلي (Opened package-private لا يصلها السورس من
 * باكدج أخرى)؛ access$openAsset بجسمها الأصلي في غلاف Companion.
 */
public class LocalTileArchiveCompanionSource {
    protected LocalTileArchiveCompanionSource() { }

    public final LocalTileArchiveOpenedSource openAsset(AssetManager assets)
            throws java.io.IOException {
        AssetFileDescriptor openFd = assets.openFd("egypt.pmtiles");
        Intrinsics.checkNotNullExpressionValue(openFd, "openFd(...)");
        FileChannel channel = new FileInputStream(openFd.getFileDescriptor()).getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        return new LocalTileArchiveOpenedSource(channel, openFd.getStartOffset(),
                openFd.getLength(), openFd);
    }

    public final long tileId$app_release(int z, int x, int y) {
        int n = 1 << z;
        long d = 0;
        for (int s = n >> 1; s > 0; s >>= 1) {
            int rx = (x & s) != 0 ? 1 : 0;
            int ry = (y & s) != 0 ? 1 : 0;
            long sl = s;
            d += sl * sl * ((rx * 3) ^ ry);
            if (ry == 0) {
                if (rx == 1) {
                    x = n - 1 - x;
                    y = n - 1 - y;
                }
                int t = x;
                x = y;
                y = t;
            }
        }
        return (((1L << (z * 2)) - 1) / 3) + d;
    }
}
