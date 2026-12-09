package org.apache.olingo.odata2.api.exception;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataServiceUnavailableException extends ODataHttpException {
    public static final MessageReference COMMON = createMessageReference(ODataServiceUnavailableException.class, CodePackage.COMMON);
    private static final long serialVersionUID = 1;

    public ODataServiceUnavailableException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.SERVICE_UNAVAILABLE);
    }

    public ODataServiceUnavailableException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.SERVICE_UNAVAILABLE);
    }

    public ODataServiceUnavailableException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.SERVICE_UNAVAILABLE, str);
    }

    public ODataServiceUnavailableException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.SERVICE_UNAVAILABLE, str);
    }
}
