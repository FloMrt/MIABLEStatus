package org.apache.olingo.odata2.core.exception;

/* JADX INFO: loaded from: classes5.dex */
public final class ODataRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public ODataRuntimeException() {
    }

    public ODataRuntimeException(Throwable th) {
        super(th);
    }

    public ODataRuntimeException(String str) {
        super(str);
    }

    public ODataRuntimeException(String str, Throwable th) {
        super(str, th);
    }
}
