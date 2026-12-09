package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmLiteralException;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataMessageException;

/* JADX INFO: loaded from: classes5.dex */
public class TokenizerException extends ODataMessageException {
    public static final MessageReference TYPEDECTECTION_FAILED_ON_STRING = createMessageReference(TokenizerException.class, "TYPEDECTECTION_FAILED_ON_STRING");
    public static final MessageReference UNKNOWN_CHARACTER = createMessageReference(TokenizerException.class, "UNKNOWN_CHARACTER");
    private static final long serialVersionUID = 77;
    private int position;
    private Token token;

    public Token getToken() {
        return this.token;
    }

    public TokenizerException setToken(Token token) {
        this.token = token;
        return this;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public TokenizerException(MessageReference messageReference) {
        super(messageReference);
    }

    public TokenizerException(MessageReference messageReference, Throwable th) {
        super(messageReference, th);
    }

    public static TokenizerException createTYPEDECTECTION_FAILED_ON_STRING(EdmLiteralException edmLiteralException, int i, String str) {
        MessageReference messageReferenceCreate = TYPEDECTECTION_FAILED_ON_STRING.create();
        messageReferenceCreate.addContent(str);
        messageReferenceCreate.addContent(Integer.valueOf(i));
        return new TokenizerException(messageReferenceCreate, edmLiteralException).setToken(new Token(TokenKind.UNKNOWN, i, str));
    }

    public static TokenizerException createUNKNOWN_CHARACTER(int i, String str, String str2) {
        MessageReference messageReferenceCreate = UNKNOWN_CHARACTER.create();
        messageReferenceCreate.addContent(str);
        messageReferenceCreate.addContent(Integer.valueOf(i));
        messageReferenceCreate.addContent(str2);
        return new TokenizerException(messageReferenceCreate).setToken(new Token(TokenKind.UNKNOWN, i, str));
    }
}
