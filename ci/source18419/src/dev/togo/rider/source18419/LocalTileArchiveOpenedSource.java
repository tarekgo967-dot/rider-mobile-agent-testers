package dev.togo.rider.source18419;

import java.io.Closeable;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;

/** 18452: نقل LocalTileArchive$Opened (package-private) من smali. */
public class LocalTileArchiveOpenedSource {
    private final long archiveLength;
    private final FileChannel channel;
    private final long dataStart;
    private final Closeable holder;

    public LocalTileArchiveOpenedSource(FileChannel channel, long dataStart,
            long archiveLength, Closeable holder) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
        this.dataStart = dataStart;
        this.archiveLength = archiveLength;
        this.holder = holder;
    }

    public final long getArchiveLength() { return this.archiveLength; }
    public final FileChannel getChannel() { return this.channel; }
    public final long getDataStart() { return this.dataStart; }
    public final Closeable getHolder() { return this.holder; }
}
