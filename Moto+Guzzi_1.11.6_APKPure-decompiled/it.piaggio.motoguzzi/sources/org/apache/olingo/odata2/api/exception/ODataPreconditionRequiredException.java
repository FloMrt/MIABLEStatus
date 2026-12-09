package org.apache.olingo.odata2.api.exception;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataPreconditionRequiredException extends ODataHttpException {
    public static final MessageReference COMMON = createMessageReference(ODataPreconditionRequiredException.class, CodePackage.COMMON);
    private static final long serialVersionUID = 1;

    public ODataPreconditionRequiredException(MessageReference messageReference) {
        super(messageReference, HttpStatusCodes.PRECONDITION_REQUIRED);
    }

    public ODataPreconditionRequiredException(MessageReference messageReference, Throwable th) {
        super(messageReference, th, HttpStatusCodes.PRECONDITION_REQUIRED);
    }

    public ODataPreconditionRequiredException(MessageReference messageReference, String str) {
        super(messageReference, HttpStatusCodes.PRECONDITION_REQUIRED, str);
    }

    public ODataPreconditionRequiredException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, HttpStatusCodes.PRECONDITION_REQUIRED, str);
    }
}
