package com.gigya.android.sdk.utils;

import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.encryption.EncryptionException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes3.dex */
public class CipherUtils {
    public static String bytesToString(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 1];
        bArr2[0] = 1;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        return new BigInteger(bArr2).toString(36);
    }

    public static byte[] stringToBytes(String str) {
        byte[] byteArray = new BigInteger(str, 36).toByteArray();
        return Arrays.copyOfRange(byteArray, 1, byteArray.length);
    }

    public static byte[] toBytes(char[] cArr) {
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        ByteBuffer byteBufferEncode = Charset.forName("UTF-8").encode(charBufferWrap);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(byteBufferEncode.array(), byteBufferEncode.position(), byteBufferEncode.limit());
        Arrays.fill(charBufferWrap.array(), (char) 0);
        Arrays.fill(byteBufferEncode.array(), (byte) 0);
        return bArrCopyOfRange;
    }

    public static char[] toChars(byte[] bArr) {
        Charset charsetForName = Charset.forName("UTF-8");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        CharBuffer charBufferDecode = charsetForName.decode(byteBufferWrap);
        char[] cArrCopyOf = Arrays.copyOf(charBufferDecode.array(), charBufferDecode.limit());
        Arrays.fill(charBufferDecode.array(), (char) 0);
        Arrays.fill(byteBufferWrap.array(), (byte) 0);
        return cArrCopyOf;
    }

    public static String encrypt(String str, String str2, SecretKey secretKey) throws EncryptionException {
        GigyaLogger.debug("CipherUtils", str2 + " encrypt: ");
        try {
            Cipher cipher = Cipher.getInstance(str2);
            cipher.init(1, secretKey);
            return bytesToString(cipher.doFinal(str.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
            throw new EncryptionException("Session encryption exception", e.getCause());
        }
    }

    public static String decrypt(String str, String str2, SecretKey secretKey) throws EncryptionException {
        GigyaLogger.debug("CipherUtils", str2 + " decrypt: ");
        try {
            Cipher cipher = Cipher.getInstance(str2);
            cipher.init(2, secretKey);
            return new String(cipher.doFinal(stringToBytes(str)));
        } catch (Exception e) {
            e.printStackTrace();
            throw new EncryptionException("Session encryption exception", e.getCause());
        }
    }
}
