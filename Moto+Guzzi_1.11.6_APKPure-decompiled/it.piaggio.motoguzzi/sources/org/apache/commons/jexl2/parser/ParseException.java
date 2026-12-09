package org.apache.commons.jexl2.parser;

/* JADX INFO: loaded from: classes5.dex */
public class ParseException extends Exception {
    private static final long serialVersionUID = 1;
    private String after;
    private int column;
    private int line;

    public int getLine() {
        return this.line;
    }

    public int getColumn() {
        return this.column;
    }

    public String getAfter() {
        return this.after;
    }

    public ParseException(Token token, int[][] iArr, String[] strArr) {
        super("parse error");
        this.after = "";
        this.line = -1;
        this.column = -1;
        Token token2 = token.next;
        this.after = token2.image;
        this.line = token2.beginLine;
        this.column = token2.beginColumn;
    }

    public ParseException() {
        this.after = "";
        this.line = -1;
        this.column = -1;
    }

    public ParseException(String str) {
        super(str);
        this.after = "";
        this.line = -1;
        this.column = -1;
    }
}
