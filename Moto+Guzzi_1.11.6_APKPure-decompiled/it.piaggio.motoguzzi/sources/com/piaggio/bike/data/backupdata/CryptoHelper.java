package com.piaggio.bike.data.backupdata;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.binary.Base64;
import timber.log.Timber;

/* JADX INFO: compiled from: CryptoHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0007\u001a\u0004\u0018\u00010\u0005*\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005J*\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005J\f\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u0005J\f\u0010\u000e\u001a\u0004\u0018\u00010\u0005*\u00020\u0005J2\u0010\u000f\u001a\u0004\u0018\u00010\r*\u00020\r2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/data/backupdata/CryptoHelper;", "", "<init>", "()V", "ALGO_BLOWFISH", "", "ALGO_MODE", "encryptSymmetric", SDKConstants.PARAM_KEY, "algorithm", "algoMode", "decryptSymmetric", "encodeBase64", "", "decodeBase64", "cipher", "cipherMode", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CryptoHelper {
    private static final String ALGO_BLOWFISH = "Blowfish";
    private static final String ALGO_MODE = "Blowfish/ECB/PKCS5Padding";
    public static final CryptoHelper INSTANCE = new CryptoHelper();

    private CryptoHelper() {
    }

    public static /* synthetic */ String encryptSymmetric$default(CryptoHelper cryptoHelper, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = ALGO_BLOWFISH;
        }
        if ((i & 4) != 0) {
            str4 = ALGO_MODE;
        }
        return cryptoHelper.encryptSymmetric(str, str2, str3, str4);
    }

    public final String encryptSymmetric(String str, String str2, String algorithm, String algoMode) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(algoMode, "algoMode");
        String str3 = str2;
        if (str3 == null || StringsKt.isBlank(str3)) {
            Timber.INSTANCE.e("The encryption key is null", new Object[0]);
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrEncodeBase64 = Base64.encodeBase64(cipher(bytes, str2, 1, algorithm, algoMode));
        if (bArrEncodeBase64 != null) {
            return new String(bArrEncodeBase64, Charsets.UTF_8);
        }
        return null;
    }

    public static /* synthetic */ String decryptSymmetric$default(CryptoHelper cryptoHelper, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = ALGO_BLOWFISH;
        }
        if ((i & 4) != 0) {
            str4 = ALGO_MODE;
        }
        return cryptoHelper.decryptSymmetric(str, str2, str3, str4);
    }

    public final String decryptSymmetric(String str, String str2, String algorithm, String algoMode) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(algoMode, "algoMode");
        String str3 = str2;
        if (str3 == null || StringsKt.isBlank(str3)) {
            Timber.INSTANCE.e("The decryption key is null", new Object[0]);
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDecodeBase64 = Base64.decodeBase64(bytes);
        Intrinsics.checkNotNull(bArrDecodeBase64);
        byte[] bArrCipher = cipher(bArrDecodeBase64, str2, 2, algorithm, algoMode);
        if (bArrCipher != null) {
            return new String(bArrCipher, Charsets.UTF_8);
        }
        return null;
    }

    public final byte[] encodeBase64(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return Base64.encodeBase64(bytes);
    }

    public final String decodeBase64(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDecodeBase64 = Base64.decodeBase64(bytes);
        if (bArrDecodeBase64 != null) {
            return new String(bArrDecodeBase64, Charsets.UTF_8);
        }
        return null;
    }

    static /* synthetic */ byte[] cipher$default(CryptoHelper cryptoHelper, byte[] bArr, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = ALGO_BLOWFISH;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = ALGO_MODE;
        }
        return cryptoHelper.cipher(bArr, str, i, str4, str3);
    }

    private final byte[] cipher(byte[] bArr, String str, int i, String str2, String str3) {
        try {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, str2);
            Cipher cipher = Cipher.getInstance(str3);
            cipher.init(i, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (InvalidAlgorithmParameterException e2) {
            e2.printStackTrace();
            return null;
        } catch (InvalidKeyException e3) {
            e3.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e4) {
            e4.printStackTrace();
            return null;
        } catch (BadPaddingException e5) {
            e5.printStackTrace();
            return null;
        } catch (IllegalBlockSizeException e6) {
            e6.printStackTrace();
            return null;
        } catch (NoSuchPaddingException e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
