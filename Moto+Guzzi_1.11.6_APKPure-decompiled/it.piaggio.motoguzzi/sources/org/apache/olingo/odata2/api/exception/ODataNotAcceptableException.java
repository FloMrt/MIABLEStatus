package org.apache.olingo.odata2.api.exception;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataNotAcceptableException extends ODataHttpException {
    private static final long serialVersionUID = 1;
    public static final MessageReference COMMON = createMessageReference(ODataNotAcceptableException.class, CodePackage.COMMON);
    public static final MessageReference NOT_SUPPORTED_CONTENT_TYPE = createMessageReference(ODataNotAcceptableException.class, "NOT_SUPPORTED_CONTENT_TYPE");
    public static final MessageReference NOT_SUPPORTED_ACCEPT_HEADER = createMessageReference(ODataNotAcceptableException.class, "NOT_SUPPORTED_ACCEPT_HEADER");

    public ODataNotAcceptableException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.NOT_ACCEPTABLE);
    }

    public ODataNotAcceptableException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.NOT_ACCEPTABLE);
    }

    public ODataNotAcceptableException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.NOT_ACCEPTABLE, str);
    }

    public ODataNotAcceptableException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.NOT_ACCEPTABLE, str);
    }
}
