package com.dquid.sdk.core;

import com.dquid.sdk.utils.ByteUtils;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
class AuthenticationV1 {
    private static final String BLE_PW_STR = "AU_!_CU_NI_CURRISPUNNI_PPI_TTIA?";

    AuthenticationV1() {
    }

    private static List<byte[]> checkAuth(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = new byte[32];
        byte[] bArr6 = new byte[8];
        byte[] bArr7 = new byte[8];
        byte[] bArr8 = new byte[8];
        byte[] bArr9 = new byte[8];
        byte[] bArr10 = new byte[16];
        byte[] bArr11 = new byte[16];
        byte[] bArr12 = new byte[16];
        byte[] bArr13 = new byte[16];
        System.arraycopy(bArr, 0, bArr5, 0, 16);
        System.arraycopy(bArr2, 8, bArr5, 16, 16);
        System.arraycopy(bArr, 16, bArr11, 0, 8);
        System.arraycopy(bArr3, 0, bArr11, 8, 8);
        System.arraycopy(bArr, 24, bArr10, 0, 8);
        System.arraycopy(bArr3, 24, bArr10, 8, 8);
        System.arraycopy(bArr2, 24, bArr13, 0, 8);
        System.arraycopy(bArr4, 24, bArr13, 8, 8);
        System.arraycopy(bArr2, 0, bArr7, 0, 8);
        System.arraycopy(bArr3, 8, bArr12, 0, 8);
        System.arraycopy(bArr4, 0, bArr12, 8, 8);
        System.arraycopy(bArr3, 16, bArr6, 0, 8);
        System.arraycopy(bArr4, 16, bArr8, 0, 8);
        System.arraycopy(bArr4, 8, bArr9, 0, 8);
        String str = new String(bArr5);
        String str2 = new String(bArr7);
        String str3 = new String(bArr9);
        String str4 = new String(bArr6);
        String str5 = new String(bArr8);
        if (str.equals(BLE_PW_STR) && str2.equals("UUID_ext") && str3.equals("uuid_EXT") && str4.equals("UUID_int") && str5.equals("uuid_INT")) {
            byte[] bArrArray = ByteBuffer.allocate(16).putLong(System.currentTimeMillis()).array();
            byte[] bArrComputePwChk1 = computePwChk1(bArr13, bArr10);
            byte[] bArrComputePwChk2 = computePwChk2(bArr11, bArrArray);
            try {
                byte[] bArrEncryptAES256_Challenge = encryptAES256_Challenge(bArr12, bArr5, bArrComputePwChk1);
                byte[] bArrEncryptAES256_Challenge2 = encryptAES256_Challenge(bArr12, bArr5, bArrComputePwChk2);
                byte[] bArr14 = new byte[64];
                System.arraycopy(bArrEncryptAES256_Challenge, 0, bArr14, 0, 32);
                System.arraycopy(bArrEncryptAES256_Challenge2, 0, bArr14, 32, 32);
                List<byte[]> listComputePw = computePw(bArrArray, bArr11, bArr13);
                listComputePw.add(0, bArr14);
                return listComputePw;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    static List<byte[]> computePassword(byte[] bArr) {
        try {
            return checkAuth(decryptAES256_Challenge(Arrays.copyOfRange(bArr, 0, 32)), decryptAES256_Challenge(Arrays.copyOfRange(bArr, 32, 64)), decryptAES256_Challenge(Arrays.copyOfRange(bArr, 64, 96)), decryptAES256_Challenge(Arrays.copyOfRange(bArr, 96, 128)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static List<byte[]> computePw(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[32];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 32; i3++) {
            if (i3 % 2 == 0) {
                bArr4[i3] = bArr[i2];
                i2++;
            } else {
                bArr4[i3] = bArr2[i];
                i++;
            }
        }
        Vector vector = new Vector();
        vector.add(bArr4);
        vector.add(bArr3);
        return vector;
    }

    private static byte[] computePwChk1(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 32; i3++) {
            if (i3 % 2 == 0) {
                bArr3[i3] = bArr[i2];
                i2++;
            } else {
                bArr3[i3] = bArr2[i];
                i++;
            }
        }
        return bArr3;
    }

    private static byte[] computePwChk2(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 32; i3++) {
            if (i3 % 2 == 0) {
                bArr3[i3] = bArr[i2];
                i2++;
            } else {
                bArr3[i3] = bArr2[i];
                i++;
            }
        }
        return bArr3;
    }

    private static byte[] decryptAES256_Challenge(byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        byte[] bytes = "MAX_CULOMINNIGAYPOUSPOUSMANDINGO".getBytes("UTF8");
        IvParameterSpec ivParameterSpec = new IvParameterSpec("mysecretpassword".getBytes("UTF8"));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    private static byte[] encryptAES256_Challenge(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        int length = 16 - (bArr3.length % 16);
        int length2 = bArr3.length;
        return cipher.doFinal(ByteUtils.fillToSize(bArr3, bArr3.length + length, (Byte) (byte) 0, false));
    }

    static boolean isAuthAck(byte[] bArr, Crypter crypter) {
        byte[] bArrDecrypt;
        return bArr != null && (bArrDecrypt = crypter.decrypt(bArr)) != null && bArrDecrypt.length >= 2 && bArrDecrypt[0] == 79 && bArrDecrypt[1] == 75;
    }
}
