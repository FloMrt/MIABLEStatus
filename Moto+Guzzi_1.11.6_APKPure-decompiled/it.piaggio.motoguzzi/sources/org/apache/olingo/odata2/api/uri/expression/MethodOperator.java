package org.apache.olingo.odata2.api.uri.expression;

/* JADX INFO: loaded from: classes5.dex */
public enum MethodOperator {
    ENDSWITH("endswith"),
    INDEXOF("indexof"),
    STARTSWITH("startswith"),
    TOLOWER("tolower"),
    TOUPPER("toupper"),
    TRIM("trim"),
    SUBSTRING("substring"),
    SUBSTRINGOF("substringof"),
    CONCAT("concat"),
    LENGTH("length"),
    YEAR("year"),
    MONTH("month"),
    DAY("day"),
    HOUR("hour"),
    MINUTE("minute"),
    SECOND("second"),
    ROUND("round"),
    FLOOR("floor"),
    CEILING("ceiling");

    private String stringRespresentation;
    private String syntax;

    MethodOperator(String str) {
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
