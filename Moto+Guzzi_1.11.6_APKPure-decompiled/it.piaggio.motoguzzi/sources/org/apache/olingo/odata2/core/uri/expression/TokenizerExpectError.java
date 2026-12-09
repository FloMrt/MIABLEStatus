package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataMessageException;

/* JADX INFO: loaded from: classes5.dex */
public class TokenizerExpectError extends ODataMessageException {
    public static final int parseStringpoken = 1;
    private static final long serialVersionUID = 1;
    private int position;
    private Exception previous;
    private String token;
    public static final MessageReference NO_TOKEN_AVAILABLE = createMessageReference(TokenizerExpectError.class, "NO_TOKEN_AVAILABLE");
    public static final MessageReference INVALID_TOKEN_AT = createMessageReference(TokenizerExpectError.class, "INVALID_TOKEN_AT");
    public static final MessageReference INVALID_TOKENKIND_AT = createMessageReference(TokenizerExpectError.class, "INVALID_TOKENKIND_AT");

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public Exception getPrevious() {
        return this.previous;
    }

    public void setPrevious(Exception exc) {
        this.previous = exc;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public TokenizerExpectError(MessageReference messageReference) {
        super(messageReference);
    }

    public static TokenizerExpectError createINVALID_TOKEN_AT(String str, Token token) {
        MessageReference messageReferenceCreate = INVALID_TOKEN_AT.create();
        messageReferenceCreate.addContent(str);
        messageReferenceCreate.addContent(token.getUriLiteral());
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition()));
        return new TokenizerExpectError(messageReferenceCreate);
    }

    public static TokenizerExpectError createINVALID_TOKENKIND_AT(TokenKind tokenKind, Token token) {
        MessageReference messageReferenceCreate = INVALID_TOKEN_AT.create();
        messageReferenceCreate.addContent(tokenKind.toString());
        messageReferenceCreate.addContent(token.getKind().toString());
        messageReferenceCreate.addContent(token.getUriLiteral());
        messageReferenceCreate.addContent(Integer.valueOf(token.getPosition()));
        return new TokenizerExpectError(messageReferenceCreate);
    }

    public static TokenizerExpectError createNO_TOKEN_AVAILABLE(String str) {
        MessageReference messageReferenceCreate = INVALID_TOKEN_AT.create();
        messageReferenceCreate.addContent(str);
        return new TokenizerExpectError(messageReferenceCreate);
    }
}
