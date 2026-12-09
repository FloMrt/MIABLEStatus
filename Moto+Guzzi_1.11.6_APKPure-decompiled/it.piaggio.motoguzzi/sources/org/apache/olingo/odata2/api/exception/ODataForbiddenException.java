package org.apache.olingo.odata2.api.exception;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataForbiddenException extends ODataHttpException {
    public static final MessageReference COMMON = createMessageReference(ODataForbiddenException.class, CodePackage.COMMON);
    private static final long serialVersionUID = 1;

    public ODataForbiddenException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.FORBIDDEN);
    }

    public ODataForbiddenException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.FORBIDDEN);
    }

    public ODataForbiddenException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.FORBIDDEN, str);
    }

    public ODataForbiddenException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.FORBIDDEN, str);
    }
}
