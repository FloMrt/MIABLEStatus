package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class InternalServerErrorException extends ServerErrorException {
    private static final long serialVersionUID = -6515710697540553309L;

    public InternalServerErrorException() {
        super(Response.Status.INTERNAL_SERVER_ERROR);
    }

    public InternalServerErrorException(Response response) throws IllegalArgumentException {
        super(validate(response, Response.Status.INTERNAL_SERVER_ERROR));
    }

    public InternalServerErrorException(Throwable th) {
        super(Response.Status.INTERNAL_SERVER_ERROR, th);
    }

    public InternalServerErrorException(Response response, Throwable th) throws IllegalArgumentException {
        super(validate(response, Response.Status.INTERNAL_SERVER_ERROR), th);
    }
}
