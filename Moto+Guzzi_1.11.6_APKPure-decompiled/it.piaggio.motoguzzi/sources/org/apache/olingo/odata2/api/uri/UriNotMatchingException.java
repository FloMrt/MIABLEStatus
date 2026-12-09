package org.apache.olingo.odata2.api.uri;

import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataNotFoundException;

/* JADX INFO: loaded from: classes5.dex */
public class UriNotMatchingException extends ODataNotFoundException {
    private static final long serialVersionUID = 1;
    public static final MessageReference MATCHPROBLEM = createMessageReference(UriNotMatchingException.class, "MATCHPROBLEM");
    public static final MessageReference NOTFOUND = createMessageReference(UriNotMatchingException.class, "NOTFOUND");
    public static final MessageReference CONTAINERNOTFOUND = createMessageReference(UriNotMatchingException.class, "CONTAINERNOTFOUND");
    public static final MessageReference ENTITYNOTFOUND = createMessageReference(UriNotMatchingException.class, "ENTITYNOTFOUND");
    public static final MessageReference PROPERTYNOTFOUND = createMessageReference(UriNotMatchingException.class, "PROPERTYNOTFOUND");

    public UriNotMatchingException(MessageReference messageReference) {
        super(messageReference);
    }

    public UriNotMatchingException(MessageReference messageReference, Throwable th) {
        super(messageReference, th);
    }

    public UriNotMatchingException(MessageReference messageReference, String str) {
        super(messageReference, str);
    }

    public UriNotMatchingException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, str);
    }
}
