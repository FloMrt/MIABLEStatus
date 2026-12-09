package com.dquid.sdk.utils;

import java.util.Collection;
import java.util.Vector;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: classes.dex */
public class ByteUtils {
    public static long reverseBits(long j, int i) {
        long j2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j2 |= ((((long) (1 << i2)) & j) >> i2) << ((i - 1) - i2);
        }
        return j2;
    }

    public static long reverseBits(long j) {
        return reverseBits(j, ((int) Math.floor(Math.log(j) / Math.log(2.0d))) + 1);
    }

    public static long reverseBits(double d, int i) {
        return reverseBits((long) d, i);
    }

    public static long reverseBits(double d) {
        return reverseBits((long) d);
    }

    public static byte[] getPrimitiveArray(Collection<? extends Byte> collection) {
        return ArrayUtils.toPrimitive((Byte[]) collection.toArray(new Byte[0]));
    }

    public static byte[] getFirstBytes(byte[] bArr, int i) {
        if (bArr.length <= i) {
            return null;
        }
        byte[] bArr2 = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr2[i2] = bArr[i2];
        }
        return bArr2;
    }

    public static byte[] getLastBytes(byte[] bArr, int i) {
        if (bArr.length <= i) {
            return null;
        }
        byte[] bArr2 = new byte[i];
        int length = bArr.length - i;
        for (int i2 = 0; i2 < i; i2++) {
            bArr2[i2] = bArr[i2 + length];
        }
        return bArr2;
    }

    public static Vector<Byte> getLastBytes(Collection<? extends Byte> collection, int i) {
        byte[] lastBytes = getLastBytes(getPrimitiveArray(collection), i);
        if (lastBytes == null) {
            return null;
        }
        Vector<Byte> vector = new Vector<>(lastBytes.length);
        for (byte b : lastBytes) {
            vector.add(Byte.valueOf(b));
        }
        return vector;
    }

    public static Vector<Byte> getFirstBytes(Collection<? extends Byte> collection, int i) {
        byte[] firstBytes = getFirstBytes(getPrimitiveArray(collection), i);
        if (firstBytes == null) {
            return null;
        }
        Vector<Byte> vector = new Vector<>(firstBytes.length);
        for (byte b : firstBytes) {
            vector.add(Byte.valueOf(b));
        }
        return vector;
    }

    public static Vector<Byte> fillToSize(Collection<? extends Byte> collection, int i, Byte b, boolean z) {
        byte[] bArrFillToSize = fillToSize(getPrimitiveArray(collection), i, b, z);
        if (bArrFillToSize == null) {
            return null;
        }
        Vector<Byte> vector = new Vector<>(bArrFillToSize.length);
        for (byte b2 : bArrFillToSize) {
            vector.add(Byte.valueOf(b2));
        }
        return vector;
    }

    public static byte[] fillToSize(byte[] bArr, int i, Byte b, boolean z) {
        if (bArr.length > i) {
            return null;
        }
        if (bArr.length == i) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        int length = i - bArr.length;
        int i2 = 0;
        if (z) {
            while (i2 < i) {
                if (i2 < length) {
                    bArr2[i2] = b.byteValue();
                } else {
                    bArr2[i2] = bArr[i2 - length];
                }
                i2++;
            }
        } else {
            while (i2 < i) {
                if (i2 < bArr.length) {
                    bArr2[i2] = bArr[i2];
                } else {
                    bArr2[i2] = b.byteValue();
                }
                i2++;
            }
        }
        return bArr2;
    }

    public static byte[] reverseBytes(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            bArr2[i] = bArr[length];
            i++;
        }
        return bArr2;
    }
}
