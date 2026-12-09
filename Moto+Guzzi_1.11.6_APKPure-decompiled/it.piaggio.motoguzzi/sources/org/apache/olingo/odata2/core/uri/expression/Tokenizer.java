package org.apache.olingo.odata2.core.uri.expression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmLiteralException;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeFacade;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionParserException;
import org.apache.olingo.odata2.core.edm.EdmSimpleTypeFacadeImpl;

/* JADX INFO: loaded from: classes5.dex */
public class Tokenizer {
    int curPosition;
    final String expression;
    final int expressionLength;
    private boolean flagIncludeWhitespace = false;
    TokenList tokens = new TokenList();
    private EdmSimpleTypeFacade typeDectector;
    private static final Pattern OTHER_LIT = Pattern.compile("(?:\\p{L}|\\p{Digit}|[-._~%!$&*+;:@])+");
    private static final Pattern FUNK = Pattern.compile("^(startswith|endswith|substring|substring|substringof|indexof|replace|tolower|toupper|trim|concat|length|year|mounth|day|hour|minute|second|round|ceiling|floor)( *)\\(");
    private static final Pattern AND_SUB1 = Pattern.compile("^(add|sub|mul|div|mod|not) ");
    private static final Pattern AND_SUB = Pattern.compile("^(and|or|eq|ne|lt|gt|le|ge) ");
    private static final Pattern prefix = Pattern.compile("^(X|binary|guid|datetime|datetimeoffset|time)'");

    public Tokenizer(String str) {
        this.typeDectector = null;
        this.typeDectector = new EdmSimpleTypeFacadeImpl();
        this.expression = str;
        this.expressionLength = str.length();
    }

    public Tokenizer setFlagWhiteSpace(Boolean bool) {
        this.flagIncludeWhitespace = bool.booleanValue();
        return this;
    }

    public TokenList tokenize() throws TokenizerException, ExpressionParserException {
        this.curPosition = 0;
        while (true) {
            int i = this.curPosition;
            if (i < this.expressionLength) {
                char cCharAt = this.expression.charAt(i);
                if (cCharAt == ' ') {
                    eatWhiteSpaces(this.curPosition, cCharAt);
                } else if (cCharAt == ',') {
                    this.tokens.appendToken(i, TokenKind.COMMA, cCharAt);
                    this.curPosition++;
                } else {
                    if (cCharAt != '=' && cCharAt != '?' && cCharAt != '.' && cCharAt != '/') {
                        switch (cCharAt) {
                            case '\'':
                                readLiteral(cCharAt);
                                continue;
                            case '(':
                                this.tokens.appendToken(this.curPosition, TokenKind.OPENPAREN, cCharAt);
                                this.curPosition++;
                                continue;
                            case ')':
                                this.tokens.appendToken(this.curPosition, TokenKind.CLOSEPAREN, cCharAt);
                                this.curPosition++;
                                continue;
                            case '*':
                                break;
                            default:
                                String strSubstring = this.expression.substring(this.curPosition);
                                if (!checkForBinary(i, strSubstring)) {
                                    if (!checkForPrefix(strSubstring) && !checkForMath(i, strSubstring) && !checkForMethod(i, strSubstring) && !checkForBoolean(i, strSubstring) && !checkForLiteral(i, cCharAt, strSubstring)) {
                                        throw TokenizerException.createUNKNOWN_CHARACTER(i, new Character(cCharAt).toString(), this.expression);
                                    }
                                } else {
                                    continue;
                                }
                                break;
                        }
                    }
                    this.curPosition++;
                    this.tokens.appendToken(i, TokenKind.SYMBOL, cCharAt);
                }
            } else {
                return this.tokens;
            }
        }
    }

    private boolean checkForLiteral(int i, char c, String str) {
        Matcher matcher = OTHER_LIT.matcher(str);
        if (!matcher.lookingAt()) {
            return false;
        }
        String strGroup = matcher.group();
        try {
            EdmLiteral uriLiteral = this.typeDectector.parseUriLiteral(strGroup);
            this.curPosition += strGroup.length();
            this.tokens.appendEdmTypedToken(i, TokenKind.SIMPLE_TYPE, strGroup, uriLiteral);
            return true;
        } catch (EdmLiteralException unused) {
            if (c == '-') {
                this.curPosition++;
                this.tokens.appendToken(i, TokenKind.SYMBOL, c);
            } else {
                this.curPosition += strGroup.length();
                this.tokens.appendToken(i, TokenKind.LITERAL, strGroup);
            }
            return true;
        }
    }

    private boolean checkForBoolean(int i, String str) {
        if (!"true".equals(str) && !"false".equals(str)) {
            return false;
        }
        this.curPosition += str.length();
        this.tokens.appendEdmTypedToken(i, TokenKind.SIMPLE_TYPE, str, new EdmLiteral(EdmSimpleTypeFacadeImpl.getEdmSimpleType(EdmSimpleTypeKind.Boolean), str));
        return true;
    }

    private void eatWhiteSpaces(int i, char c) {
        int i2;
        int i3;
        while (c == ' ' && (i2 = this.curPosition) < (i3 = this.expressionLength)) {
            int i4 = i2 + 1;
            this.curPosition = i4;
            if (i4 < i3) {
                c = this.expression.charAt(i4);
            }
        }
        int i5 = this.curPosition - i;
        if (this.flagIncludeWhitespace) {
            this.tokens.appendEdmTypedToken(i, TokenKind.WHITESPACE, this.expression.substring(i, i5 + i), null);
        }
    }

    private boolean checkForMethod(int i, String str) {
        Matcher matcher = FUNK.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        String strGroup = matcher.group(1);
        this.curPosition += strGroup.length();
        this.tokens.appendToken(i, TokenKind.LITERAL, strGroup);
        return true;
    }

    private boolean checkForMath(int i, String str) {
        Matcher matcher = AND_SUB1.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        String strGroup = matcher.group(1);
        this.curPosition += strGroup.length();
        this.tokens.appendToken(i, TokenKind.LITERAL, strGroup);
        return true;
    }

    private boolean checkForBinary(int i, String str) {
        Matcher matcher = AND_SUB.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        String strGroup = matcher.group(1);
        this.curPosition += strGroup.length();
        this.tokens.appendToken(i, TokenKind.LITERAL, strGroup);
        return true;
    }

    private boolean checkForPrefix(String str) throws TokenizerException, ExpressionParserException {
        Matcher matcher = prefix.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        String strGroup = matcher.group(1);
        int length = this.curPosition + strGroup.length();
        this.curPosition = length;
        readLiteral(this.expression.charAt(length), strGroup);
        return true;
    }

    private void readLiteral(char c) throws TokenizerException, ExpressionParserException {
        readLiteral(c, "");
    }

    private void readLiteral(char c, String str) throws TokenizerException, ExpressionParserException {
        int i = -str.length();
        int i2 = this.curPosition;
        String str2 = str + Character.toString(c);
        this.curPosition++;
        boolean z = false;
        while (true) {
            int i3 = this.curPosition;
            if (i3 >= this.expressionLength) {
                break;
            }
            char cCharAt = this.expression.charAt(i3);
            if (cCharAt == '\'') {
                z = !z;
                str2 = str2 + cCharAt;
            } else {
                if (z) {
                    break;
                }
                str2 = str2 + cCharAt;
                z = false;
            }
            this.curPosition++;
        }
        if (!z) {
            throw FilterParserExceptionImpl.createTOKEN_UNDETERMINATED_STRING(i2, this.expression);
        }
        try {
            this.tokens.appendEdmTypedToken(i + i2, TokenKind.SIMPLE_TYPE, str2, this.typeDectector.parseUriLiteral(str2));
        } catch (EdmLiteralException e) {
            throw TokenizerException.createTYPEDECTECTION_FAILED_ON_STRING(e, i2, str2);
        }
    }
}
