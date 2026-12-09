package com.gigya.android.sdk.utils;

import android.util.Base64;
import com.gigya.android.sdk.GigyaLogger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PKCEHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\u0006\u0010\u000e\u001a\u00020\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/gigya/android/sdk/utils/PKCEHelper;", "", "()V", "challenge", "", "getChallenge", "()Ljava/lang/String;", "setChallenge", "(Ljava/lang/String;)V", "verifier", "getVerifier", "setVerifier", "generateCodeChallenge", "generateCodeVerifier", "newChallenge", "", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PKCEHelper {
    private String challenge;
    private String verifier;

    public final String getVerifier() {
        return this.verifier;
    }

    public final void setVerifier(String str) {
        this.verifier = str;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final void setChallenge(String str) {
        this.challenge = str;
    }

    public final void newChallenge() {
        String strGenerateCodeVerifier = generateCodeVerifier();
        this.verifier = strGenerateCodeVerifier;
        Intrinsics.checkNotNull(strGenerateCodeVerifier);
        this.challenge = generateCodeChallenge(strGenerateCodeVerifier);
    }

    private final String generateCodeVerifier() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        String v = Base64.encodeToString(bArr, 11);
        GigyaLogger.debug("PKCE", "v:" + v);
        Intrinsics.checkNotNullExpressionValue(v, "v");
        return v;
    }

    private final String generateCodeChallenge(String verifier) throws NoSuchAlgorithmException {
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = verifier.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bytes, 0, bytes.length);
        String c = Base64.encodeToString(messageDigest.digest(), 11);
        GigyaLogger.debug("PKCE", "c:" + c);
        Intrinsics.checkNotNullExpressionValue(c, "c");
        return c;
    }
}
