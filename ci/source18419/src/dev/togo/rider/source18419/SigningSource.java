package dev.togo.rider.source18419;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/**
 * 18454: نقل Signing (object بصمة شهادة التوقيع) من smali إلى سورس
 * Java مترجم (jadx متقاطعًا مع smali tree153) بنقل حرفي: نفس
 * أعلام PackageManager وقيم unknown/no-file ونصوص اللوج وتنسيق
 * hex؛ لامبدا digest$1 اليتيمة استُبدلت بلامبدا مجهولة بنفس
 * السلوك. INSTANCE وclinit في الغلاف. لا مفاتيح حقيقية هنا:
 * بصمة SHA-256 لشهادة عامة فقط.
 */
public class SigningSource {
    private static final String TAG = "RiderSigning";

    protected SigningSource() {
    }

    public final String installed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageInfo info;
            if (Build.VERSION.SDK_INT >= 28) {
                info = context.getPackageManager().getPackageInfo(
                        context.getPackageName(), 134217728);
            } else {
                info = context.getPackageManager().getPackageInfo(
                        context.getPackageName(), 64);
            }
            Signature[] signatures;
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = info.signingInfo;
                signatures = signingInfo != null
                        ? signingInfo.getApkContentsSigners() : null;
            } else {
                signatures = info.signatures;
            }
            Signature signature = signatures == null ? null
                    : (Signature) firstOrNull(signatures);
            if (signature == null) {
                return "unknown";
            }
            byte[] bytes = signature.toByteArray();
            Intrinsics.checkNotNullExpressionValue(bytes, "toByteArray(...)");
            String digest = digest(bytes);
            return digest == null ? "unknown" : digest;
        } catch (Exception e) {
            Log.i(TAG, "installed-cert-failed text=" + e.getMessage());
            return "unknown";
        }
    }

    public final String archive(Context context, File apk) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apk, "apk");
        try {
            String digest;
            if (apk.isFile()) {
                PackageInfo info;
                if (Build.VERSION.SDK_INT >= 28) {
                    info = context.getPackageManager().getPackageArchiveInfo(
                            apk.getAbsolutePath(), 134217728);
                } else {
                    info = context.getPackageManager().getPackageArchiveInfo(
                            apk.getAbsolutePath(), 64);
                }
                Signature[] signatures = null;
                if (Build.VERSION.SDK_INT >= 28) {
                    SigningInfo signingInfo = info != null
                            ? info.signingInfo : null;
                    if (signingInfo != null) {
                        signatures = signingInfo.getApkContentsSigners();
                    }
                } else if (info != null) {
                    signatures = info.signatures;
                }
                Signature signature = signatures == null ? null
                        : (Signature) firstOrNull(signatures);
                if (signature == null) {
                    return "unknown";
                }
                byte[] bytes = signature.toByteArray();
                Intrinsics.checkNotNullExpressionValue(bytes,
                        "toByteArray(...)");
                digest = digest(bytes);
                if (digest == null) {
                    return "unknown";
                }
            } else {
                digest = "no-file";
            }
            return digest;
        } catch (Exception e) {
            Log.i(TAG, "archive-cert-failed text=" + e.getMessage());
            return "unknown";
        }
    }

    private static Object firstOrNull(Object[] array) {
        return array.length == 0 ? null : array[0];
    }

    private final String digest(byte[] bytes) {
        byte[] hashed;
        try {
            hashed = MessageDigest.getInstance("SHA-256").digest(bytes);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Intrinsics.checkNotNullExpressionValue(hashed, "digest(...)");
        return ArraysKt.joinToString$default(hashed, "", null, null, 0, null,
                new Function1() {
                    public final CharSequence invoke(byte b) {
                        String format = String.format("%02x",
                                Arrays.copyOf(new Object[]{Byte.valueOf(b)},
                                        1));
                        Intrinsics.checkNotNullExpressionValue(format,
                                "format(...)");
                        return format;
                    }

                    public Object invoke(Object arg) {
                        return invoke(((Byte) arg).byteValue());
                    }
                }, 30, null);
    }

    // 18483: إنشاء INSTANCE منقول من clinit dev.togo.rider.offlinemap.Signing بنفس الترتيب
    public static dev.togo.rider.offlinemap.Signing clinit18483INSTANCE() {
        return new dev.togo.rider.offlinemap.Signing();
    }
}
