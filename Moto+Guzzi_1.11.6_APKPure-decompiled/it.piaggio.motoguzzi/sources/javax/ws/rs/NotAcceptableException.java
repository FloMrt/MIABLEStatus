package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class NotAcceptableException extends ClientErrorException {
    private static final long serialVersionUID = -1476163816796529078L;

    public NotAcceptableException() {
        super(Response.Status.NOT_ACCEPTABLE);
    }

    public NotAcceptableException(Response response) throws IllegalArgumentException {
        super(validate(response, Response.Status.NOT_ACCEPTABLE));
    }

    public NotAcceptableException(Throwable th) {
        super(Response.Status.NOT_ACCEPTABLE, th);
    }

    public NotAcceptableException(Response response, Throwable th) throws IllegalArgumentException {
        super(validate(response, Response.Status.NOT_ACCEPTABLE), th);
    }
}
