package org.apache.olingo.odata2.api.exception;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataPreconditionFailedException extends ODataHttpException {
    public static final MessageReference COMMON = createMessageReference(ODataPreconditionFailedException.class, CodePackage.COMMON);
    private static final long serialVersionUID = 1;

    public ODataPreconditionFailedException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.PRECONDITION_FAILED);
    }

    public ODataPreconditionFailedException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.PRECONDITION_FAILED);
    }

    public ODataPreconditionFailedException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.PRECONDITION_FAILED, str);
    }

    public ODataPreconditionFailedException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.PRECONDITION_FAILED, str);
    }
}
