package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: التوقيعات الحقيقية من smali. */
public class DownloadGuard {
    public static final DownloadGuard INSTANCE = new DownloadGuard();
    public enum Failure { NETWORK, OVERSIZE, RANGE_MISMATCH, SHA, SIZE, STORE }
    public int capWrite(long onDisk, long size, int read) { return read; }
    public String failureText(Failure failure, long have, long size, String detail) { return null; }
    public static String failureText$default(DownloadGuard self, Failure failure,
            long have, long size, String detail, int mask, Object marker) {
        return self.failureText(failure, have, size, detail);
    }
    public String mb(long bytes) { return null; }
    public boolean oversize(long have, long size) { return false; }
    public boolean rangeMatches(String range, long have) { return false; }
    public long resumePoint(long have, long size) { return have; }
}
