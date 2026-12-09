package com.dquid.sdk.utils;

import com.google.common.base.Ascii;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class StringUtils {
    protected static final char[] hexArray = "0123456789ABCDEF".toCharArray();

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = hexArray;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & Ascii.SI];
        }
        return new String(cArr);
    }

    public static String bytesToHex(Collection<? extends Byte> collection) {
        return bytesToHex(ByteUtils.getPrimitiveArray(collection));
    }
}
