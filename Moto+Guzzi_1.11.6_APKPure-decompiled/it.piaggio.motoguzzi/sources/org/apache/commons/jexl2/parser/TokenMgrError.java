package org.apache.commons.jexl2.parser;

import kotlin.text.Typography;

/* JADX INFO: loaded from: classes5.dex */
public class TokenMgrError extends Error {
    public static final int INVALID_LEXICAL_STATE = 2;
    public static final int LEXICAL_ERROR = 0;
    public static final int LOOP_DETECTED = 3;
    public static final int STATIC_LEXER_ERROR = 1;
    private static final long serialVersionUID = 1;
    private String after;
    private int column;
    private char current;
    private boolean eof;
    private int errorCode;
    private int line;
    private int state;

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getLine() {
        return this.line;
    }

    public int getColumn() {
        return this.column;
    }

    public String getAfter() {
        return this.after;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder("Lexical error at line ");
        sb.append(this.line);
        sb.append(", column ");
        sb.append(this.column);
        sb.append(".  Encountered: ");
        if (this.eof) {
            str = "<EOF> ";
        } else {
            str = StringParser.escapeString(String.valueOf(this.current), Typography.quote) + " (" + ((int) this.current) + "), ";
        }
        sb.append(str);
        sb.append("after : ");
        sb.append(StringParser.escapeString(this.after, Typography.quote));
        return sb.toString();
    }

    public TokenMgrError(String str, int i) {
        super(str);
        this.errorCode = i;
    }

    public TokenMgrError(boolean z, int i, int i2, int i3, String str, char c, int i4) {
        this.eof = z;
        this.state = i;
        this.line = i2;
        this.column = i3;
        this.after = str;
        this.current = c;
        this.errorCode = i4;
    }
}
