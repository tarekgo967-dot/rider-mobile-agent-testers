package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.LocalTileArchive;
import dev.togo.rider.offlinemap.byte[];
import kotlin.jvm.internal.Intrinsics;

/**
 * 18441: نقل وحدة LocalTileArchive$Tile (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 2 حقلًا بترتيبها، فحوص
 * Intrinsics على ['data']، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * LocalTileArchive$Tile في smali غلاف يرث LocalTileSource.
 */
public class LocalTileSource {
    protected final long offset;
    protected final byte[] data;

    protected LocalTileSource(long offset, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.offset = offset;
        this.data = data;
    }

    public final long getOffset() { return offset; }
    public final long component1() { return offset; }
    public final byte[] getData() { return data; }
    public final byte[] component2() { return data; }
    public final LocalTileArchive.Tile copy(long offset, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new LocalTileArchive.Tile(offset, data);
    }

    public static LocalTileArchive.Tile copy$default(LocalTileArchive.Tile self, long offset, byte[] data,
            int mask, Object marker) {
        if ((mask & 1) != 0) offset = self.offset;
        if ((mask & 2) != 0) data = self.data;
        return self.copy(offset, data);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof LocalTileArchive.Tile)) return false;
        LocalTileArchive.Tile o = (LocalTileArchive.Tile) other;
        if (offset != o.offset) return false;
        if (!Intrinsics.areEqual(data, o.data)) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Long.hashCode(offset);
        result = result * 31 + java.util.Arrays.hashCode(data);
        return result;
    }

    @Override public String toString() {
        return "Tile(offset=" + offset
            + ", data=" + data
            + ")";
    }
}
