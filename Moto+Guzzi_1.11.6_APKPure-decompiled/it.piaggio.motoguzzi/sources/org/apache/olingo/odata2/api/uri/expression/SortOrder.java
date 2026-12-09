package org.apache.olingo.odata2.api.uri.expression;

/* JADX INFO: loaded from: classes5.dex */
public enum SortOrder {
    asc("asc"),
    desc("desc");

    private String stringRespresentation;
    private String syntax;

    SortOrder(String str) {
        this.syntax = str;
        this.stringRespresentation = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.stringRespresentation;
    }

    public String toUriLiteral() {
        return this.syntax;
    }
}
