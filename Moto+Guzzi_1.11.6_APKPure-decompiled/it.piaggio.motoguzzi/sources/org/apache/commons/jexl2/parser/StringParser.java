package org.apache.commons.jexl2.parser;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes5.dex */
public class StringParser {
    private static final int BASE10 = 10;
    private static final char FIRST_ASCII = ' ';
    private static final char LAST_ASCII = 127;
    private static final int SHIFT = 12;
    private static final int UCHAR_LEN = 4;

    public static String buildString(CharSequence charSequence, boolean z) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        read(sb, charSequence, z ? 1 : 0, charSequence.length() - (z ? 1 : 0), z ? charSequence.charAt(0) : (char) 0);
        return sb.toString();
    }

    public static int readString(StringBuilder sb, CharSequence charSequence, int i, char c) {
        return read(sb, charSequence, i, charSequence.length(), c);
    }

    private static int read(StringBuilder sb, CharSequence charSequence, int i, int i2, char c) {
        int i3;
        boolean z = false;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (z) {
                if (cCharAt != 'u' || (i3 = i + 4) >= i2 || readUnicodeChar(sb, charSequence, i + 1) <= 0) {
                    if (c != 0 ? cCharAt != c : !(cCharAt == '\'' || cCharAt == '\"')) {
                        if (cCharAt != '\\') {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        }
                    }
                    sb.append(cCharAt);
                } else {
                    i = i3;
                }
                z = false;
            } else if (cCharAt == '\\') {
                z = true;
            } else {
                sb.append(cCharAt);
                if (cCharAt == c) {
                    break;
                }
            }
            i++;
        }
        return i;
    }

    private static int readUnicodeChar(StringBuilder sb, CharSequence charSequence, int i) {
        int i2;
        int i3 = 12;
        char c = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            char cCharAt = charSequence.charAt(i + i4);
            if (cCharAt >= '0' && cCharAt <= '9') {
                i2 = cCharAt - '0';
            } else if (cCharAt >= 'a' && cCharAt <= 'h') {
                i2 = cCharAt - 'W';
            } else {
                if (cCharAt < 'A' || cCharAt > 'H') {
                    return 0;
                }
                i2 = cCharAt - '7';
            }
            c = (char) (c | (i2 << i3));
            i3 -= 4;
        }
        sb.append(c);
        return 4;
    }

    public static String escapeString(String str, char c) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 2);
        sb.append(c);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != 0) {
                if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else if (cCharAt == '\'') {
                    sb.append("\\'");
                } else if (cCharAt == '\\') {
                    sb.append("\\\\");
                } else if (cCharAt == '\f') {
                    sb.append("\\f");
                } else if (cCharAt != '\r') {
                    switch (cCharAt) {
                        case '\b':
                            sb.append("\\b");
                            break;
                        case '\t':
                            sb.append("\\t");
                            break;
                        case '\n':
                            sb.append("\\n");
                            break;
                        default:
                            if (cCharAt >= ' ' && cCharAt <= 127) {
                                sb.append(cCharAt);
                            } else {
                                sb.append("\\u");
                                String hexString = Integer.toHexString(cCharAt);
                                for (int length2 = hexString.length(); length2 < 4; length2++) {
                                    sb.append('0');
                                }
                                sb.append(hexString);
                            }
                            break;
                    }
                } else {
                    sb.append("\\r");
                }
            }
        }
        sb.append(c);
        return sb.toString();
    }
}
