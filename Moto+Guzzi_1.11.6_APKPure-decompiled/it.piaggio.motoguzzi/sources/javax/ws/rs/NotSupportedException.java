package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class NotSupportedException extends ClientErrorException {
    private static final long serialVersionUID = -8286622745725405656L;

    public NotSupportedException() {
        super(Response.Status.UNSUPPORTED_MEDIA_TYPE);
    }

    public NotSupportedException(Response response) throws IllegalArgumentException {
        super(validate(response, Response.Status.UNSUPPORTED_MEDIA_TYPE));
    }

    public NotSupportedException(Throwable th) {
        super(Response.Status.UNSUPPORTED_MEDIA_TYPE, th);
    }

    public NotSupportedException(Response response, Throwable th) throws IllegalArgumentException {
        super(validate(response, Response.Status.UNSUPPORTED_MEDIA_TYPE), th);
    }
}
