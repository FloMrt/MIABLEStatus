package org.apache.olingo.odata2.core.commons;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public class Decoder {
    public static String decode(String str) throws IllegalArgumentException {
        if (str == null) {
            return str;
        }
        byte[] bArr = new byte[str.length()];
        byte b = -2;
        int i = 0;
        for (char c : str.toCharArray()) {
            if (c > 127) {
                throw new IllegalArgumentException();
            }
            if (c == '%') {
                if (b != -2) {
                    throw new IllegalArgumentException();
                }
                b = -1;
            } else if (b == -1) {
                b = (byte) c;
            } else if (b >= 0) {
                int i2 = Integer.parseInt(String.valueOf(new char[]{(char) b, c}), 16);
                if (i2 >= 0) {
                    bArr[i] = (byte) i2;
                    b = -2;
                    i++;
                } else {
                    throw new NumberFormatException();
                }
            } else {
                bArr[i] = (byte) c;
                i++;
            }
        }
        if (b >= 0) {
            throw new IllegalArgumentException();
        }
        try {
            return new String(bArr, 0, i, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
