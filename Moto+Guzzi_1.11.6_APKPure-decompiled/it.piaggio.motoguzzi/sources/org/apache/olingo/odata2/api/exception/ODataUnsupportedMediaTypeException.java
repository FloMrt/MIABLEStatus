package org.apache.olingo.odata2.api.exception;

import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataUnsupportedMediaTypeException extends ODataHttpException {
    private static final long serialVersionUID = 1;
    public static final MessageReference NOT_SUPPORTED = createMessageReference(ODataUnsupportedMediaTypeException.class, "NOT_SUPPORTED");
    public static final MessageReference NOT_SUPPORTED_CONTENT_TYPE = createMessageReference(ODataUnsupportedMediaTypeException.class, "NOT_SUPPORTED_CONTENT_TYPE");
    public static final MessageReference NOT_SUPPORTED_ACCEPT_HEADER = createMessageReference(ODataUnsupportedMediaTypeException.class, "NOT_SUPPORTED_ACCEPT_HEADER");

    public ODataUnsupportedMediaTypeException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.UNSUPPORTED_MEDIA_TYPE);
    }

    public ODataUnsupportedMediaTypeException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.UNSUPPORTED_MEDIA_TYPE);
    }

    public ODataUnsupportedMediaTypeException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.UNSUPPORTED_MEDIA_TYPE, str);
    }

    public ODataUnsupportedMediaTypeException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.UNSUPPORTED_MEDIA_TYPE, str);
    }
}
