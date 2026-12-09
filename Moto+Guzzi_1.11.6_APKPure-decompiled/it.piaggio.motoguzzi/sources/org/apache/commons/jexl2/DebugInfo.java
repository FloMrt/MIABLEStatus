package org.apache.commons.jexl2;

import com.facebook.internal.security.CertificateUtil;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfo implements JexlInfo {
    private final int column;
    private final int line;
    private final String name;

    @Override // org.apache.commons.jexl2.JexlInfo
    public DebugInfo debugInfo() {
        return this;
    }

    public DebugInfo(String str, int i, int i2) {
        this.name = str;
        this.line = i;
        this.column = i2;
    }

    public String toString() {
        String str = this.name;
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        if (this.line > 0) {
            sb.append("@");
            sb.append(this.line);
            if (this.column > 0) {
                sb.append(CertificateUtil.DELIMITER);
                sb.append(this.column);
            }
        }
        return sb.toString();
    }

    @Override // org.apache.commons.jexl2.JexlInfo
    public String debugString() {
        return toString();
    }

    public String getName() {
        return this.name;
    }

    public int getLine() {
        return this.line;
    }

    public int getColumn() {
        return this.column;
    }
}
