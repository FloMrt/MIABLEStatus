package com.appdoit.utils.string;

import com.google.common.base.Ascii;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: XRHashUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¨\u0006\b"}, d2 = {"sha512", "", "input", "sha256", "sha1", "md5", "hashString", "type", "appdoitUtils_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class XRHashUtilsKt {
    public static final String sha512(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return hashString("SHA-512", input);
    }

    public static final String sha256(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return hashString("SHA-256", input);
    }

    public static final String sha1(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return hashString("SHA-1", input);
    }

    public static final String md5(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return hashString("MD5", input);
    }

    private static final String hashString(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
        Intrinsics.checkNotNull(bArrDigest);
        for (byte b : bArrDigest) {
            sb.append(XRStringKt.HEX_CHARS.charAt((b >> 4) & 15));
            sb.append(XRStringKt.HEX_CHARS.charAt(b & Ascii.SI));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
