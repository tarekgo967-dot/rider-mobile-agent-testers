package dev.togo.rider.source18419;

import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import java.util.ArrayList;

/**
 * 18451: نقل WayNameIndex$Proto (package-private) من smali إلى
 * سورس Java مترجم (jadx exit 0 متقاطعًا مع smali tree150؛ فك
 * varint أُعيد من smali: ‏(b & 127) << shift ورفض bad varint).
 * الغلاف بنفس الاسم والكونستركتور العام.
 */
public class WayNameIndexProtoSource {
    private int at;
    private final byte[] bytes;

    public WayNameIndexProtoSource(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.bytes = bytes;
    }

    public final boolean hasMore() {
        return this.at < this.bytes.length;
    }

    public final long varint() {
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = this.at;
            byte[] bArr = this.bytes;
            if (i2 >= bArr.length || i >= 64) {
                break;
            }
            this.at = i2 + 1;
            j |= (long) (bArr[i2] & 127) << i;
            if ((bArr[i2] & 128) == 0) {
                return j;
            }
            i += 7;
        }
        throw new IllegalStateException("bad varint");
    }

    public final byte[] bytes() {
        int varint = (int) varint();
        if (varint >= 0) {
            int i = this.at;
            int i2 = i + varint;
            byte[] bArr = this.bytes;
            if (i2 <= bArr.length) {
                byte[] copyOfRange = ArraysKt.copyOfRange(bArr, i, i + varint);
                this.at += varint;
                return copyOfRange;
            }
        }
        throw new IllegalStateException("bad length");
    }

    public final String string() {
        return StringsKt.decodeToString(bytes());
    }

    public final int[] packed() {
        int varint = (int) varint();
        if (varint < 0 || this.at + varint > this.bytes.length) {
            throw new IllegalStateException("bad packed field");
        }
        ArrayList arrayList = new ArrayList(varint);
        int i = this.at + varint;
        while (this.at < i) {
            arrayList.add(Integer.valueOf((int) varint()));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public final void skip(int wire) {
        if (wire == 0) {
            varint();
            return;
        }
        if (wire == 1) {
            this.at += 8;
        } else if (wire == 2) {
            this.at += (int) varint();
        } else {
            if (wire == 5) {
                this.at += 4;
                return;
            }
            throw new IllegalStateException("bad wire type " + wire);
        }
    }
}
