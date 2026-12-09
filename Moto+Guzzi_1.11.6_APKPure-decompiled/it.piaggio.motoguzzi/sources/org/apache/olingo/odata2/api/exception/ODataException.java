package org.apache.olingo.odata2.api.exception;

/* JADX INFO: loaded from: classes5.dex */
public class ODataException extends Exception {
    private static final long serialVersionUID = 1;

    public ODataException() {
    }

    public ODataException(String str) {
        super(str);
    }

    public ODataException(String str, Throwable th) {
        super(str, th);
    }

    public ODataException(Throwable th) {
        super(th);
    }

    public boolean isCausedByHttpException() {
        return getHttpExceptionCause() != null;
    }

    public ODataHttpException getHttpExceptionCause() {
        return (ODataHttpException) getSpecificCause(ODataHttpException.class);
    }

    public boolean isCausedByApplicationException() {
        return getApplicationExceptionCause() != null;
    }

    public boolean isCausedByMessageException() {
        return getMessageExceptionCause() != null;
    }

    public ODataMessageException getMessageExceptionCause() {
        return (ODataMessageException) getSpecificCause(ODataMessageException.class);
    }

    public ODataApplicationException getApplicationExceptionCause() {
        return (ODataApplicationException) getSpecificCause(ODataApplicationException.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    private <T extends ODataException> T getSpecificCause(Class<T> cls) {
        for (?? cause = this; cause != 0; cause = cause.getCause()) {
            if (cls.isInstance(cause)) {
                return cls.cast(cause);
            }
        }
        return null;
    }
}
