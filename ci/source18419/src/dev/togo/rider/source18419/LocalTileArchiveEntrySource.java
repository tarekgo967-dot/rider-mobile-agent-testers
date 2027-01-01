package dev.togo.rider.source18419;

/** 18452: نقل LocalTileArchive$Entry (package-private) من smali. */
public class LocalTileArchiveEntrySource {
    private final long id;
    private final int length;
    private final long offset;
    private final long run;

    public LocalTileArchiveEntrySource(long id, long run, int length, long offset) {
        this.id = id;
        this.run = run;
        this.length = length;
        this.offset = offset;
    }

    public final long getId() { return this.id; }
    public final int getLength() { return this.length; }
    public final long getOffset() { return this.offset; }
    public final long getRun() { return this.run; }
}
