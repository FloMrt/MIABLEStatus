package org.apache.olingo.odata2.api.exception;

import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataNotFoundException extends ODataHttpException {
    public static final MessageReference ENTITY = createMessageReference(ODataNotFoundException.class, "ENTITY");
    public static final MessageReference MATRIX = createMessageReference(ODataNotFoundException.class, "MATRIX");
    private static final long serialVersionUID = 1;

    public ODataNotFoundException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.NOT_FOUND);
    }

    public ODataNotFoundException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.NOT_FOUND, str);
    }

    public ODataNotFoundException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.NOT_FOUND);
    }

    public ODataNotFoundException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.NOT_FOUND, str);
    }
}
