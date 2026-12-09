package org.apache.olingo.odata2.api.exception;

import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataInternalServerErrorException extends ODataHttpException {
    public static final MessageReference NOSERVICE = createMessageReference(ODataInternalServerErrorException.class, "NOSERVICE");
    private static final long serialVersionUID = 1;

    public ODataInternalServerErrorException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.INTERNAL_SERVER_ERROR);
    }

    public ODataInternalServerErrorException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.INTERNAL_SERVER_ERROR, str);
    }

    public ODataInternalServerErrorException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.INTERNAL_SERVER_ERROR);
    }

    public ODataInternalServerErrorException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.INTERNAL_SERVER_ERROR, str);
    }
}
