package org.apache.olingo.odata2.api.exception;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataConflictException extends ODataHttpException {
    public static final MessageReference COMMON = createMessageReference(ODataConflictException.class, CodePackage.COMMON);
    private static final long serialVersionUID = 1;

    public ODataConflictException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.CONFLICT);
    }

    public ODataConflictException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.CONFLICT);
    }

    public ODataConflictException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.CONFLICT, str);
    }

    public ODataConflictException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.CONFLICT, str);
    }
}
