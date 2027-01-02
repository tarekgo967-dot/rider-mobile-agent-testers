package dev.togo.rider.offlinemap;

import dev.togo.rider.offlinemap.GatewayClient;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18440: نقل وحدة GatewayClient$Answer (data class) كاملة من smali إلى سورس
 * Java مترجم، تكافؤ سطر بسطر: 5 حقلًا بترتيبها، فحوص
 * Intrinsics على لا شيء، copy/copy$default بنفس بتات
 * الماسك، equals/hashCode/toString بنفس الترتيب والنصوص.
 * GatewayClient$Answer في smali غلاف يرث GatewayClient$Answer.
 */
public final class GatewayClient$Answer {
    protected final boolean ok;
    protected final String code;
    protected final org.json.JSONObject data;
    protected final Long version;
    protected final int bytes;

    public GatewayClient$Answer(boolean ok, String code, org.json.JSONObject data, Long version, int bytes) {
        this.ok = ok;
        this.code = code;
        this.data = data;
        this.version = version;
        this.bytes = bytes;
    }

    public final boolean getOk() { return ok; }
    public final boolean component1() { return ok; }
    public final String getCode() { return code; }
    public final String component2() { return code; }
    public final org.json.JSONObject getData() { return data; }
    public final org.json.JSONObject component3() { return data; }
    public final Long getVersion() { return version; }
    public final Long component4() { return version; }
    public final int getBytes() { return bytes; }
    public final int component5() { return bytes; }
    public final GatewayClient$Answer copy(boolean ok, String code, org.json.JSONObject data, Long version, int bytes) {
        return new GatewayClient$Answer(ok, code, data, version, bytes);
    }

    public static GatewayClient$Answer copy$default(GatewayClient$Answer self, boolean ok, String code, org.json.JSONObject data, Long version, int bytes,
            int mask, Object marker) {
        if ((mask & 1) != 0) ok = self.ok;
        if ((mask & 2) != 0) code = self.code;
        if ((mask & 4) != 0) data = self.data;
        if ((mask & 8) != 0) version = self.version;
        if ((mask & 16) != 0) bytes = self.bytes;
        return self.copy(ok, code, data, version, bytes);
    }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof GatewayClient$Answer)) return false;
        GatewayClient$Answer o = (GatewayClient$Answer) other;
        if (ok != o.ok) return false;
        if (!Intrinsics.areEqual(code, o.code)) return false;
        if (!Intrinsics.areEqual(data, o.data)) return false;
        if (!Intrinsics.areEqual(version, o.version)) return false;
        if (bytes != o.bytes) return false;
        return true;
    }

    @Override public int hashCode() {
        int result = Boolean.hashCode(ok);
        result = result * 31 + (code != null ? code.hashCode() : 0);
        result = result * 31 + (data != null ? data.hashCode() : 0);
        result = result * 31 + (version != null ? version.hashCode() : 0);
        result = result * 31 + bytes;
        return result;
    }

    @Override public String toString() {
        return "Answer(ok=" + ok
            + ", code=" + code
            + ", data=" + data
            + ", version=" + version
            + ", bytes=" + bytes
            + ")";
    }
}
